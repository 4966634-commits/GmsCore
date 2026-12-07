package com.heytap.wearable.watchnetnumber.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.google.protobuf.StringValue;
import com.heytap.wearable.watchnetnumber.proto.WNNProto$RecognitionNumber;
import com.oplus.aiunit.vision.xqo;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class WNNProto$WNNNumberQueryResult extends GeneratedMessageLite<WNNProto$WNNNumberQueryResult, Builder> implements WNNProto$WNNNumberQueryResultOrBuilder {
    public static final int CODE_FIELD_NUMBER = 1;
    private static final WNNProto$WNNNumberQueryResult DEFAULT_INSTANCE;
    public static final int NUMBER_FIELD_NUMBER = 2;
    private static volatile Parser<WNNProto$WNNNumberQueryResult> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 3;
    private int bitField0_;
    private int code_;
    private StringValue number_;
    private WNNProto$RecognitionNumber value_;

    public static final class Builder extends GeneratedMessageLite.Builder<WNNProto$WNNNumberQueryResult, Builder> implements WNNProto$WNNNumberQueryResultOrBuilder {
        public Builder clearCode() {
            copyOnWrite();
            ((WNNProto$WNNNumberQueryResult) this.instance).clearCode();
            return this;
        }

        public Builder clearNumber() {
            copyOnWrite();
            ((WNNProto$WNNNumberQueryResult) this.instance).clearNumber();
            return this;
        }

        public Builder clearValue() {
            copyOnWrite();
            ((WNNProto$WNNNumberQueryResult) this.instance).clearValue();
            return this;
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryResultOrBuilder
        public WNNProto$WNNNumberQueryResultCode getCode() {
            return ((WNNProto$WNNNumberQueryResult) this.instance).getCode();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryResultOrBuilder
        public int getCodeValue() {
            return ((WNNProto$WNNNumberQueryResult) this.instance).getCodeValue();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryResultOrBuilder
        public StringValue getNumber() {
            return ((WNNProto$WNNNumberQueryResult) this.instance).getNumber();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryResultOrBuilder
        public WNNProto$RecognitionNumber getValue() {
            return ((WNNProto$WNNNumberQueryResult) this.instance).getValue();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryResultOrBuilder
        public boolean hasNumber() {
            return ((WNNProto$WNNNumberQueryResult) this.instance).hasNumber();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryResultOrBuilder
        public boolean hasValue() {
            return ((WNNProto$WNNNumberQueryResult) this.instance).hasValue();
        }

        public Builder mergeNumber(StringValue stringValue) {
            copyOnWrite();
            ((WNNProto$WNNNumberQueryResult) this.instance).mergeNumber(stringValue);
            return this;
        }

        public Builder mergeValue(WNNProto$RecognitionNumber wNNProto$RecognitionNumber) {
            copyOnWrite();
            ((WNNProto$WNNNumberQueryResult) this.instance).mergeValue(wNNProto$RecognitionNumber);
            return this;
        }

        public Builder setCode(WNNProto$WNNNumberQueryResultCode wNNProto$WNNNumberQueryResultCode) {
            copyOnWrite();
            ((WNNProto$WNNNumberQueryResult) this.instance).setCode(wNNProto$WNNNumberQueryResultCode);
            return this;
        }

        public Builder setCodeValue(int i) {
            copyOnWrite();
            ((WNNProto$WNNNumberQueryResult) this.instance).setCodeValue(i);
            return this;
        }

        public Builder setNumber(StringValue stringValue) {
            copyOnWrite();
            ((WNNProto$WNNNumberQueryResult) this.instance).setNumber(stringValue);
            return this;
        }

        public Builder setValue(WNNProto$RecognitionNumber wNNProto$RecognitionNumber) {
            copyOnWrite();
            ((WNNProto$WNNNumberQueryResult) this.instance).setValue(wNNProto$RecognitionNumber);
            return this;
        }

        private Builder() {
            super(WNNProto$WNNNumberQueryResult.DEFAULT_INSTANCE);
        }

        public Builder setNumber(StringValue.Builder builder) {
            copyOnWrite();
            ((WNNProto$WNNNumberQueryResult) this.instance).setNumber(builder.build());
            return this;
        }

        public Builder setValue(WNNProto$RecognitionNumber.Builder builder) {
            copyOnWrite();
            ((WNNProto$WNNNumberQueryResult) this.instance).setValue(builder.build());
            return this;
        }
    }

    static {
        WNNProto$WNNNumberQueryResult wNNProto$WNNNumberQueryResult = new WNNProto$WNNNumberQueryResult();
        DEFAULT_INSTANCE = wNNProto$WNNNumberQueryResult;
        GeneratedMessageLite.registerDefaultInstance(WNNProto$WNNNumberQueryResult.class, wNNProto$WNNNumberQueryResult);
    }

    private WNNProto$WNNNumberQueryResult() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCode() {
        this.code_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNumber() {
        this.number_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = null;
        this.bitField0_ &= -3;
    }

    public static WNNProto$WNNNumberQueryResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeNumber(StringValue stringValue) {
        stringValue.getClass();
        StringValue stringValue2 = this.number_;
        if (stringValue2 == null || stringValue2 == StringValue.getDefaultInstance()) {
            this.number_ = stringValue;
        } else {
            this.number_ = StringValue.newBuilder(this.number_).mergeFrom(stringValue).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeValue(WNNProto$RecognitionNumber wNNProto$RecognitionNumber) {
        wNNProto$RecognitionNumber.getClass();
        WNNProto$RecognitionNumber wNNProto$RecognitionNumber2 = this.value_;
        if (wNNProto$RecognitionNumber2 == null || wNNProto$RecognitionNumber2 == WNNProto$RecognitionNumber.getDefaultInstance()) {
            this.value_ = wNNProto$RecognitionNumber;
        } else {
            this.value_ = WNNProto$RecognitionNumber.newBuilder(this.value_).mergeFrom((WNNProto$RecognitionNumber.Builder) wNNProto$RecognitionNumber).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WNNProto$WNNNumberQueryResult parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WNNProto$WNNNumberQueryResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WNNProto$WNNNumberQueryResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WNNProto$WNNNumberQueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WNNProto$WNNNumberQueryResult> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCode(WNNProto$WNNNumberQueryResultCode wNNProto$WNNNumberQueryResultCode) {
        this.code_ = wNNProto$WNNNumberQueryResultCode.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCodeValue(int i) {
        this.code_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNumber(StringValue stringValue) {
        stringValue.getClass();
        this.number_ = stringValue;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(WNNProto$RecognitionNumber wNNProto$RecognitionNumber) {
        wNNProto$RecognitionNumber.getClass();
        this.value_ = wNNProto$RecognitionNumber;
        this.bitField0_ |= 2;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = xqo.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WNNProto$WNNNumberQueryResult();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"bitField0_", "code_", "number_", "value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WNNProto$WNNNumberQueryResult> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WNNProto$WNNNumberQueryResult.class) {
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

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryResultOrBuilder
    public WNNProto$WNNNumberQueryResultCode getCode() {
        WNNProto$WNNNumberQueryResultCode wNNProto$WNNNumberQueryResultCodeForNumber = WNNProto$WNNNumberQueryResultCode.forNumber(this.code_);
        return wNNProto$WNNNumberQueryResultCodeForNumber == null ? WNNProto$WNNNumberQueryResultCode.UNRECOGNIZED : wNNProto$WNNNumberQueryResultCodeForNumber;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryResultOrBuilder
    public int getCodeValue() {
        return this.code_;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryResultOrBuilder
    public StringValue getNumber() {
        StringValue stringValue = this.number_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryResultOrBuilder
    public WNNProto$RecognitionNumber getValue() {
        WNNProto$RecognitionNumber wNNProto$RecognitionNumber = this.value_;
        return wNNProto$RecognitionNumber == null ? WNNProto$RecognitionNumber.getDefaultInstance() : wNNProto$RecognitionNumber;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryResultOrBuilder
    public boolean hasNumber() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryResultOrBuilder
    public boolean hasValue() {
        return (this.bitField0_ & 2) != 0;
    }

    public static Builder newBuilder(WNNProto$WNNNumberQueryResult wNNProto$WNNNumberQueryResult) {
        return DEFAULT_INSTANCE.createBuilder(wNNProto$WNNNumberQueryResult);
    }

    public static WNNProto$WNNNumberQueryResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WNNProto$WNNNumberQueryResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WNNProto$WNNNumberQueryResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WNNProto$WNNNumberQueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WNNProto$WNNNumberQueryResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WNNProto$WNNNumberQueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WNNProto$WNNNumberQueryResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WNNProto$WNNNumberQueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WNNProto$WNNNumberQueryResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WNNProto$WNNNumberQueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WNNProto$WNNNumberQueryResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WNNProto$WNNNumberQueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WNNProto$WNNNumberQueryResult parseFrom(InputStream inputStream) throws IOException {
        return (WNNProto$WNNNumberQueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WNNProto$WNNNumberQueryResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WNNProto$WNNNumberQueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WNNProto$WNNNumberQueryResult parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WNNProto$WNNNumberQueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WNNProto$WNNNumberQueryResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WNNProto$WNNNumberQueryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
