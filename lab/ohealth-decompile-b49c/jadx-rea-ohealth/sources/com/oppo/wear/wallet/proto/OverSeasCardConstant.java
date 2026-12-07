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
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class OverSeasCardConstant {

    public enum OperateCardType implements Internal.EnumLite {
        ISSUE_CARD(0),
        DELETE_CARD(1),
        UNRECOGNIZED(-1);

        public static final int DELETE_CARD_VALUE = 1;
        public static final int ISSUE_CARD_VALUE = 0;
        private static final Internal.EnumLiteMap<OperateCardType> internalValueMap = new a();
        private final int value;

        public class a implements Internal.EnumLiteMap<OperateCardType> {
            @Override // com.google.protobuf.Internal.EnumLiteMap
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public OperateCardType findValueByNumber(int i) {
                return OperateCardType.forNumber(i);
            }
        }

        public static final class b implements Internal.EnumVerifier {
            public static final Internal.EnumVerifier a = new b();

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return OperateCardType.forNumber(i) != null;
            }
        }

        OperateCardType(int i) {
            this.value = i;
        }

        public static OperateCardType forNumber(int i) {
            if (i == 0) {
                return ISSUE_CARD;
            }
            if (i != 1) {
                return null;
            }
            return DELETE_CARD;
        }

        public static Internal.EnumLiteMap<OperateCardType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return b.a;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static OperateCardType valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum OperateErrorCode implements Internal.EnumLite {
        OPERATE_ERROR_CODE_SUCCESS(0),
        OPERATE_ERROR_CODE_UNKNOWN_ERROR(-1),
        OPERATE_ERROR_IDENTIFY_NOT_SUPPORTED(10001),
        UNRECOGNIZED(-1);

        public static final int OPERATE_ERROR_CODE_SUCCESS_VALUE = 0;
        public static final int OPERATE_ERROR_CODE_UNKNOWN_ERROR_VALUE = -1;
        public static final int OPERATE_ERROR_IDENTIFY_NOT_SUPPORTED_VALUE = 10001;
        private static final Internal.EnumLiteMap<OperateErrorCode> internalValueMap = new a();
        private final int value;

        public class a implements Internal.EnumLiteMap<OperateErrorCode> {
            @Override // com.google.protobuf.Internal.EnumLiteMap
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public OperateErrorCode findValueByNumber(int i) {
                return OperateErrorCode.forNumber(i);
            }
        }

        public static final class b implements Internal.EnumVerifier {
            public static final Internal.EnumVerifier a = new b();

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return OperateErrorCode.forNumber(i) != null;
            }
        }

        OperateErrorCode(int i) {
            this.value = i;
        }

        public static OperateErrorCode forNumber(int i) {
            if (i == -1) {
                return OPERATE_ERROR_CODE_UNKNOWN_ERROR;
            }
            if (i == 0) {
                return OPERATE_ERROR_CODE_SUCCESS;
            }
            if (i != 10001) {
                return null;
            }
            return OPERATE_ERROR_IDENTIFY_NOT_SUPPORTED;
        }

        public static Internal.EnumLiteMap<OperateErrorCode> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return b.a;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static OperateErrorCode valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class PayCardInfo extends GeneratedMessageLite<PayCardInfo, Builder> implements PayCardInfoOrBuilder {
        public static final int ATQA_FIELD_NUMBER = 3;
        public static final int CARDIMG_FIELD_NUMBER = 6;
        public static final int CARDNAME_FIELD_NUMBER = 4;
        public static final int CARDSTATUS_FIELD_NUMBER = 5;
        private static final PayCardInfo DEFAULT_INSTANCE;
        private static volatile Parser<PayCardInfo> PARSER = null;
        public static final int SAK_FIELD_NUMBER = 2;
        public static final int UID_FIELD_NUMBER = 1;
        private String uid_ = "";
        private String sak_ = "";
        private String atqa_ = "";
        private String cardName_ = "";
        private String cardStatus_ = "";
        private String cardImg_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<PayCardInfo, Builder> implements PayCardInfoOrBuilder {
            public Builder clearAtqa() {
                copyOnWrite();
                ((PayCardInfo) this.instance).clearAtqa();
                return this;
            }

            public Builder clearCardImg() {
                copyOnWrite();
                ((PayCardInfo) this.instance).clearCardImg();
                return this;
            }

            public Builder clearCardName() {
                copyOnWrite();
                ((PayCardInfo) this.instance).clearCardName();
                return this;
            }

            public Builder clearCardStatus() {
                copyOnWrite();
                ((PayCardInfo) this.instance).clearCardStatus();
                return this;
            }

            public Builder clearSak() {
                copyOnWrite();
                ((PayCardInfo) this.instance).clearSak();
                return this;
            }

            public Builder clearUid() {
                copyOnWrite();
                ((PayCardInfo) this.instance).clearUid();
                return this;
            }

            @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
            public String getAtqa() {
                return ((PayCardInfo) this.instance).getAtqa();
            }

            @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
            public ByteString getAtqaBytes() {
                return ((PayCardInfo) this.instance).getAtqaBytes();
            }

            @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
            public String getCardImg() {
                return ((PayCardInfo) this.instance).getCardImg();
            }

            @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
            public ByteString getCardImgBytes() {
                return ((PayCardInfo) this.instance).getCardImgBytes();
            }

            @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
            public String getCardName() {
                return ((PayCardInfo) this.instance).getCardName();
            }

            @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
            public ByteString getCardNameBytes() {
                return ((PayCardInfo) this.instance).getCardNameBytes();
            }

            @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
            public String getCardStatus() {
                return ((PayCardInfo) this.instance).getCardStatus();
            }

            @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
            public ByteString getCardStatusBytes() {
                return ((PayCardInfo) this.instance).getCardStatusBytes();
            }

            @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
            public String getSak() {
                return ((PayCardInfo) this.instance).getSak();
            }

            @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
            public ByteString getSakBytes() {
                return ((PayCardInfo) this.instance).getSakBytes();
            }

            @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
            public String getUid() {
                return ((PayCardInfo) this.instance).getUid();
            }

            @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
            public ByteString getUidBytes() {
                return ((PayCardInfo) this.instance).getUidBytes();
            }

            public Builder setAtqa(String str) {
                copyOnWrite();
                ((PayCardInfo) this.instance).setAtqa(str);
                return this;
            }

            public Builder setAtqaBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PayCardInfo) this.instance).setAtqaBytes(byteString);
                return this;
            }

            public Builder setCardImg(String str) {
                copyOnWrite();
                ((PayCardInfo) this.instance).setCardImg(str);
                return this;
            }

            public Builder setCardImgBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PayCardInfo) this.instance).setCardImgBytes(byteString);
                return this;
            }

            public Builder setCardName(String str) {
                copyOnWrite();
                ((PayCardInfo) this.instance).setCardName(str);
                return this;
            }

            public Builder setCardNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PayCardInfo) this.instance).setCardNameBytes(byteString);
                return this;
            }

            public Builder setCardStatus(String str) {
                copyOnWrite();
                ((PayCardInfo) this.instance).setCardStatus(str);
                return this;
            }

            public Builder setCardStatusBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PayCardInfo) this.instance).setCardStatusBytes(byteString);
                return this;
            }

            public Builder setSak(String str) {
                copyOnWrite();
                ((PayCardInfo) this.instance).setSak(str);
                return this;
            }

            public Builder setSakBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PayCardInfo) this.instance).setSakBytes(byteString);
                return this;
            }

            public Builder setUid(String str) {
                copyOnWrite();
                ((PayCardInfo) this.instance).setUid(str);
                return this;
            }

            public Builder setUidBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PayCardInfo) this.instance).setUidBytes(byteString);
                return this;
            }

            private Builder() {
                super(PayCardInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            PayCardInfo payCardInfo = new PayCardInfo();
            DEFAULT_INSTANCE = payCardInfo;
            GeneratedMessageLite.registerDefaultInstance(PayCardInfo.class, payCardInfo);
        }

        private PayCardInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAtqa() {
            this.atqa_ = getDefaultInstance().getAtqa();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCardImg() {
            this.cardImg_ = getDefaultInstance().getCardImg();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCardName() {
            this.cardName_ = getDefaultInstance().getCardName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCardStatus() {
            this.cardStatus_ = getDefaultInstance().getCardStatus();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSak() {
            this.sak_ = getDefaultInstance().getSak();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUid() {
            this.uid_ = getDefaultInstance().getUid();
        }

        public static PayCardInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static PayCardInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PayCardInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PayCardInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PayCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<PayCardInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAtqa(String str) {
            str.getClass();
            this.atqa_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAtqaBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.atqa_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCardImg(String str) {
            str.getClass();
            this.cardImg_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCardImgBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.cardImg_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCardName(String str) {
            str.getClass();
            this.cardName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCardNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.cardName_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCardStatus(String str) {
            str.getClass();
            this.cardStatus_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCardStatusBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.cardStatus_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSak(String str) {
            str.getClass();
            this.sak_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSakBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.sak_ = byteString.toStringUtf8();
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
                    return new PayCardInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ", new Object[]{"uid_", "sak_", "atqa_", "cardName_", "cardStatus_", "cardImg_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PayCardInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (PayCardInfo.class) {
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

        @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
        public String getAtqa() {
            return this.atqa_;
        }

        @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
        public ByteString getAtqaBytes() {
            return ByteString.copyFromUtf8(this.atqa_);
        }

        @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
        public String getCardImg() {
            return this.cardImg_;
        }

        @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
        public ByteString getCardImgBytes() {
            return ByteString.copyFromUtf8(this.cardImg_);
        }

        @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
        public String getCardName() {
            return this.cardName_;
        }

        @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
        public ByteString getCardNameBytes() {
            return ByteString.copyFromUtf8(this.cardName_);
        }

        @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
        public String getCardStatus() {
            return this.cardStatus_;
        }

        @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
        public ByteString getCardStatusBytes() {
            return ByteString.copyFromUtf8(this.cardStatus_);
        }

        @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
        public String getSak() {
            return this.sak_;
        }

        @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
        public ByteString getSakBytes() {
            return ByteString.copyFromUtf8(this.sak_);
        }

        @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
        public String getUid() {
            return this.uid_;
        }

        @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.PayCardInfoOrBuilder
        public ByteString getUidBytes() {
            return ByteString.copyFromUtf8(this.uid_);
        }

        public static Builder newBuilder(PayCardInfo payCardInfo) {
            return DEFAULT_INSTANCE.createBuilder(payCardInfo);
        }

        public static PayCardInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PayCardInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PayCardInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PayCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PayCardInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PayCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PayCardInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PayCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PayCardInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PayCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PayCardInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PayCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PayCardInfo parseFrom(InputStream inputStream) throws IOException {
            return (PayCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PayCardInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PayCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PayCardInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PayCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PayCardInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PayCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface PayCardInfoOrBuilder extends MessageLiteOrBuilder {
        String getAtqa();

        ByteString getAtqaBytes();

        String getCardImg();

        ByteString getCardImgBytes();

        String getCardName();

        ByteString getCardNameBytes();

        String getCardStatus();

        ByteString getCardStatusBytes();

        String getSak();

        ByteString getSakBytes();

        String getUid();

        ByteString getUidBytes();
    }

    public static final class State extends GeneratedMessageLite<State, Builder> implements StateOrBuilder {
        public static final int ADDITIONALINFO_FIELD_NUMBER = 3;
        public static final int CODE_FIELD_NUMBER = 1;
        private static final State DEFAULT_INSTANCE;
        public static final int ERROR_MESSAGE_FIELD_NUMBER = 2;
        private static volatile Parser<State> PARSER;
        private int code_;
        private String errorMessage_ = "";
        private String additionalInfo_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<State, Builder> implements StateOrBuilder {
            public Builder clearAdditionalInfo() {
                copyOnWrite();
                ((State) this.instance).clearAdditionalInfo();
                return this;
            }

            public Builder clearCode() {
                copyOnWrite();
                ((State) this.instance).clearCode();
                return this;
            }

            public Builder clearErrorMessage() {
                copyOnWrite();
                ((State) this.instance).clearErrorMessage();
                return this;
            }

            @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.StateOrBuilder
            public String getAdditionalInfo() {
                return ((State) this.instance).getAdditionalInfo();
            }

            @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.StateOrBuilder
            public ByteString getAdditionalInfoBytes() {
                return ((State) this.instance).getAdditionalInfoBytes();
            }

            @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.StateOrBuilder
            public OperateErrorCode getCode() {
                return ((State) this.instance).getCode();
            }

            @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.StateOrBuilder
            public int getCodeValue() {
                return ((State) this.instance).getCodeValue();
            }

            @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.StateOrBuilder
            public String getErrorMessage() {
                return ((State) this.instance).getErrorMessage();
            }

            @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.StateOrBuilder
            public ByteString getErrorMessageBytes() {
                return ((State) this.instance).getErrorMessageBytes();
            }

            public Builder setAdditionalInfo(String str) {
                copyOnWrite();
                ((State) this.instance).setAdditionalInfo(str);
                return this;
            }

            public Builder setAdditionalInfoBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((State) this.instance).setAdditionalInfoBytes(byteString);
                return this;
            }

            public Builder setCode(OperateErrorCode operateErrorCode) {
                copyOnWrite();
                ((State) this.instance).setCode(operateErrorCode);
                return this;
            }

            public Builder setCodeValue(int i) {
                copyOnWrite();
                ((State) this.instance).setCodeValue(i);
                return this;
            }

            public Builder setErrorMessage(String str) {
                copyOnWrite();
                ((State) this.instance).setErrorMessage(str);
                return this;
            }

            public Builder setErrorMessageBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((State) this.instance).setErrorMessageBytes(byteString);
                return this;
            }

            private Builder() {
                super(State.DEFAULT_INSTANCE);
            }
        }

        static {
            State state = new State();
            DEFAULT_INSTANCE = state;
            GeneratedMessageLite.registerDefaultInstance(State.class, state);
        }

        private State() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdditionalInfo() {
            this.additionalInfo_ = getDefaultInstance().getAdditionalInfo();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCode() {
            this.code_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearErrorMessage() {
            this.errorMessage_ = getDefaultInstance().getErrorMessage();
        }

        public static State getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static State parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (State) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static State parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<State> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdditionalInfo(String str) {
            str.getClass();
            this.additionalInfo_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdditionalInfoBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.additionalInfo_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCode(OperateErrorCode operateErrorCode) {
            this.code_ = operateErrorCode.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCodeValue(int i) {
            this.code_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setErrorMessage(String str) {
            str.getClass();
            this.errorMessage_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setErrorMessageBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.errorMessage_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = a.a[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new State();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003Ȉ", new Object[]{"code_", "errorMessage_", "additionalInfo_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<State> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (State.class) {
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

        @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.StateOrBuilder
        public String getAdditionalInfo() {
            return this.additionalInfo_;
        }

        @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.StateOrBuilder
        public ByteString getAdditionalInfoBytes() {
            return ByteString.copyFromUtf8(this.additionalInfo_);
        }

        @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.StateOrBuilder
        public OperateErrorCode getCode() {
            OperateErrorCode operateErrorCodeForNumber = OperateErrorCode.forNumber(this.code_);
            return operateErrorCodeForNumber == null ? OperateErrorCode.UNRECOGNIZED : operateErrorCodeForNumber;
        }

        @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.StateOrBuilder
        public int getCodeValue() {
            return this.code_;
        }

        @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.StateOrBuilder
        public String getErrorMessage() {
            return this.errorMessage_;
        }

        @Override // com.oppo.wear.wallet.proto.OverSeasCardConstant.StateOrBuilder
        public ByteString getErrorMessageBytes() {
            return ByteString.copyFromUtf8(this.errorMessage_);
        }

        public static Builder newBuilder(State state) {
            return DEFAULT_INSTANCE.createBuilder(state);
        }

        public static State parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (State) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static State parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static State parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static State parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static State parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static State parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static State parseFrom(InputStream inputStream) throws IOException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static State parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static State parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static State parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface StateOrBuilder extends MessageLiteOrBuilder {
        String getAdditionalInfo();

        ByteString getAdditionalInfoBytes();

        OperateErrorCode getCode();

        int getCodeValue();

        String getErrorMessage();

        ByteString getErrorMessageBytes();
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

    private OverSeasCardConstant() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
