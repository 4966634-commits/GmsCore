package com.heytap.wearable.watchnetnumber.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.google.protobuf.StringValue;
import com.oplus.aiunit.vision.xqo;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class WNNProto$MarkerData extends GeneratedMessageLite<WNNProto$MarkerData, Builder> implements WNNProto$MarkerDataOrBuilder {
    public static final int CLASSIFY_FIELD_NUMBER = 3;
    public static final int COUNTER_FIELD_NUMBER = 1;
    private static final WNNProto$MarkerData DEFAULT_INSTANCE;
    public static final int ISCUSTOMMARK_FIELD_NUMBER = 7;
    public static final int ISNOMARK_FIELD_NUMBER = 5;
    public static final int ISUPLOADED_FIELD_NUMBER = 6;
    private static volatile Parser<WNNProto$MarkerData> PARSER = null;
    public static final int RISKLEVEL_FIELD_NUMBER = 4;
    public static final int TAGTYPE_FIELD_NUMBER = 2;
    private int bitField0_;
    private StringValue classify_;
    private int counter_;
    private boolean isCustomMark_;
    private boolean isNoMark_;
    private boolean isUploaded_;
    private int riskLevel_;
    private int tagType_;

    public static final class Builder extends GeneratedMessageLite.Builder<WNNProto$MarkerData, Builder> implements WNNProto$MarkerDataOrBuilder {
        public Builder clearClassify() {
            copyOnWrite();
            ((WNNProto$MarkerData) this.instance).clearClassify();
            return this;
        }

        public Builder clearCounter() {
            copyOnWrite();
            ((WNNProto$MarkerData) this.instance).clearCounter();
            return this;
        }

        public Builder clearIsCustomMark() {
            copyOnWrite();
            ((WNNProto$MarkerData) this.instance).clearIsCustomMark();
            return this;
        }

        public Builder clearIsNoMark() {
            copyOnWrite();
            ((WNNProto$MarkerData) this.instance).clearIsNoMark();
            return this;
        }

        public Builder clearIsUploaded() {
            copyOnWrite();
            ((WNNProto$MarkerData) this.instance).clearIsUploaded();
            return this;
        }

        public Builder clearRiskLevel() {
            copyOnWrite();
            ((WNNProto$MarkerData) this.instance).clearRiskLevel();
            return this;
        }

        public Builder clearTagType() {
            copyOnWrite();
            ((WNNProto$MarkerData) this.instance).clearTagType();
            return this;
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$MarkerDataOrBuilder
        public StringValue getClassify() {
            return ((WNNProto$MarkerData) this.instance).getClassify();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$MarkerDataOrBuilder
        public int getCounter() {
            return ((WNNProto$MarkerData) this.instance).getCounter();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$MarkerDataOrBuilder
        public boolean getIsCustomMark() {
            return ((WNNProto$MarkerData) this.instance).getIsCustomMark();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$MarkerDataOrBuilder
        public boolean getIsNoMark() {
            return ((WNNProto$MarkerData) this.instance).getIsNoMark();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$MarkerDataOrBuilder
        public boolean getIsUploaded() {
            return ((WNNProto$MarkerData) this.instance).getIsUploaded();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$MarkerDataOrBuilder
        public int getRiskLevel() {
            return ((WNNProto$MarkerData) this.instance).getRiskLevel();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$MarkerDataOrBuilder
        public int getTagType() {
            return ((WNNProto$MarkerData) this.instance).getTagType();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$MarkerDataOrBuilder
        public boolean hasClassify() {
            return ((WNNProto$MarkerData) this.instance).hasClassify();
        }

        public Builder mergeClassify(StringValue stringValue) {
            copyOnWrite();
            ((WNNProto$MarkerData) this.instance).mergeClassify(stringValue);
            return this;
        }

        public Builder setClassify(StringValue stringValue) {
            copyOnWrite();
            ((WNNProto$MarkerData) this.instance).setClassify(stringValue);
            return this;
        }

        public Builder setCounter(int i) {
            copyOnWrite();
            ((WNNProto$MarkerData) this.instance).setCounter(i);
            return this;
        }

        public Builder setIsCustomMark(boolean z) {
            copyOnWrite();
            ((WNNProto$MarkerData) this.instance).setIsCustomMark(z);
            return this;
        }

        public Builder setIsNoMark(boolean z) {
            copyOnWrite();
            ((WNNProto$MarkerData) this.instance).setIsNoMark(z);
            return this;
        }

        public Builder setIsUploaded(boolean z) {
            copyOnWrite();
            ((WNNProto$MarkerData) this.instance).setIsUploaded(z);
            return this;
        }

        public Builder setRiskLevel(int i) {
            copyOnWrite();
            ((WNNProto$MarkerData) this.instance).setRiskLevel(i);
            return this;
        }

        public Builder setTagType(int i) {
            copyOnWrite();
            ((WNNProto$MarkerData) this.instance).setTagType(i);
            return this;
        }

        private Builder() {
            super(WNNProto$MarkerData.DEFAULT_INSTANCE);
        }

        public Builder setClassify(StringValue.Builder builder) {
            copyOnWrite();
            ((WNNProto$MarkerData) this.instance).setClassify(builder.build());
            return this;
        }
    }

    static {
        WNNProto$MarkerData wNNProto$MarkerData = new WNNProto$MarkerData();
        DEFAULT_INSTANCE = wNNProto$MarkerData;
        GeneratedMessageLite.registerDefaultInstance(WNNProto$MarkerData.class, wNNProto$MarkerData);
    }

    private WNNProto$MarkerData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearClassify() {
        this.classify_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCounter() {
        this.counter_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIsCustomMark() {
        this.isCustomMark_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIsNoMark() {
        this.isNoMark_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIsUploaded() {
        this.isUploaded_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRiskLevel() {
        this.riskLevel_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTagType() {
        this.tagType_ = 0;
    }

    public static WNNProto$MarkerData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeClassify(StringValue stringValue) {
        stringValue.getClass();
        StringValue stringValue2 = this.classify_;
        if (stringValue2 == null || stringValue2 == StringValue.getDefaultInstance()) {
            this.classify_ = stringValue;
        } else {
            this.classify_ = StringValue.newBuilder(this.classify_).mergeFrom(stringValue).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WNNProto$MarkerData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WNNProto$MarkerData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WNNProto$MarkerData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WNNProto$MarkerData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WNNProto$MarkerData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClassify(StringValue stringValue) {
        stringValue.getClass();
        this.classify_ = stringValue;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCounter(int i) {
        this.counter_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsCustomMark(boolean z) {
        this.isCustomMark_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsNoMark(boolean z) {
        this.isNoMark_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsUploaded(boolean z) {
        this.isUploaded_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRiskLevel(int i) {
        this.riskLevel_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTagType(int i) {
        this.tagType_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = xqo.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WNNProto$MarkerData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003ဉ\u0000\u0004\u0004\u0005\u0007\u0006\u0007\u0007\u0007", new Object[]{"bitField0_", "counter_", "tagType_", "classify_", "riskLevel_", "isNoMark_", "isUploaded_", "isCustomMark_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WNNProto$MarkerData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WNNProto$MarkerData.class) {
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

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$MarkerDataOrBuilder
    public StringValue getClassify() {
        StringValue stringValue = this.classify_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$MarkerDataOrBuilder
    public int getCounter() {
        return this.counter_;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$MarkerDataOrBuilder
    public boolean getIsCustomMark() {
        return this.isCustomMark_;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$MarkerDataOrBuilder
    public boolean getIsNoMark() {
        return this.isNoMark_;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$MarkerDataOrBuilder
    public boolean getIsUploaded() {
        return this.isUploaded_;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$MarkerDataOrBuilder
    public int getRiskLevel() {
        return this.riskLevel_;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$MarkerDataOrBuilder
    public int getTagType() {
        return this.tagType_;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$MarkerDataOrBuilder
    public boolean hasClassify() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(WNNProto$MarkerData wNNProto$MarkerData) {
        return DEFAULT_INSTANCE.createBuilder(wNNProto$MarkerData);
    }

    public static WNNProto$MarkerData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WNNProto$MarkerData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WNNProto$MarkerData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WNNProto$MarkerData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WNNProto$MarkerData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WNNProto$MarkerData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WNNProto$MarkerData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WNNProto$MarkerData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WNNProto$MarkerData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WNNProto$MarkerData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WNNProto$MarkerData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WNNProto$MarkerData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WNNProto$MarkerData parseFrom(InputStream inputStream) throws IOException {
        return (WNNProto$MarkerData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WNNProto$MarkerData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WNNProto$MarkerData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WNNProto$MarkerData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WNNProto$MarkerData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WNNProto$MarkerData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WNNProto$MarkerData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
