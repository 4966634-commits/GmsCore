package com.heytap.wearable.watchnetnumber.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.xqo;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class WNNProto$WNNNumberQueryData extends GeneratedMessageLite<WNNProto$WNNNumberQueryData, Builder> implements WNNProto$WNNNumberQueryDataOrBuilder {
    private static final WNNProto$WNNNumberQueryData DEFAULT_INSTANCE;
    public static final int FROM_FIELD_NUMBER = 2;
    public static final int NUMBER_FIELD_NUMBER = 1;
    private static volatile Parser<WNNProto$WNNNumberQueryData> PARSER;
    private int from_;
    private String number_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<WNNProto$WNNNumberQueryData, Builder> implements WNNProto$WNNNumberQueryDataOrBuilder {
        public Builder clearFrom() {
            copyOnWrite();
            ((WNNProto$WNNNumberQueryData) this.instance).clearFrom();
            return this;
        }

        public Builder clearNumber() {
            copyOnWrite();
            ((WNNProto$WNNNumberQueryData) this.instance).clearNumber();
            return this;
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryDataOrBuilder
        public int getFrom() {
            return ((WNNProto$WNNNumberQueryData) this.instance).getFrom();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryDataOrBuilder
        public String getNumber() {
            return ((WNNProto$WNNNumberQueryData) this.instance).getNumber();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryDataOrBuilder
        public ByteString getNumberBytes() {
            return ((WNNProto$WNNNumberQueryData) this.instance).getNumberBytes();
        }

        public Builder setFrom(int i) {
            copyOnWrite();
            ((WNNProto$WNNNumberQueryData) this.instance).setFrom(i);
            return this;
        }

        public Builder setNumber(String str) {
            copyOnWrite();
            ((WNNProto$WNNNumberQueryData) this.instance).setNumber(str);
            return this;
        }

        public Builder setNumberBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WNNProto$WNNNumberQueryData) this.instance).setNumberBytes(byteString);
            return this;
        }

        private Builder() {
            super(WNNProto$WNNNumberQueryData.DEFAULT_INSTANCE);
        }
    }

    static {
        WNNProto$WNNNumberQueryData wNNProto$WNNNumberQueryData = new WNNProto$WNNNumberQueryData();
        DEFAULT_INSTANCE = wNNProto$WNNNumberQueryData;
        GeneratedMessageLite.registerDefaultInstance(WNNProto$WNNNumberQueryData.class, wNNProto$WNNNumberQueryData);
    }

    private WNNProto$WNNNumberQueryData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFrom() {
        this.from_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNumber() {
        this.number_ = getDefaultInstance().getNumber();
    }

    public static WNNProto$WNNNumberQueryData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WNNProto$WNNNumberQueryData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WNNProto$WNNNumberQueryData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WNNProto$WNNNumberQueryData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WNNProto$WNNNumberQueryData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WNNProto$WNNNumberQueryData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFrom(int i) {
        this.from_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNumber(String str) {
        str.getClass();
        this.number_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNumberBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.number_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = xqo.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WNNProto$WNNNumberQueryData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0004", new Object[]{"number_", "from_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WNNProto$WNNNumberQueryData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WNNProto$WNNNumberQueryData.class) {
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

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryDataOrBuilder
    public int getFrom() {
        return this.from_;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryDataOrBuilder
    public String getNumber() {
        return this.number_;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryDataOrBuilder
    public ByteString getNumberBytes() {
        return ByteString.copyFromUtf8(this.number_);
    }

    public static Builder newBuilder(WNNProto$WNNNumberQueryData wNNProto$WNNNumberQueryData) {
        return DEFAULT_INSTANCE.createBuilder(wNNProto$WNNNumberQueryData);
    }

    public static WNNProto$WNNNumberQueryData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WNNProto$WNNNumberQueryData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WNNProto$WNNNumberQueryData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WNNProto$WNNNumberQueryData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WNNProto$WNNNumberQueryData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WNNProto$WNNNumberQueryData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WNNProto$WNNNumberQueryData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WNNProto$WNNNumberQueryData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WNNProto$WNNNumberQueryData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WNNProto$WNNNumberQueryData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WNNProto$WNNNumberQueryData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WNNProto$WNNNumberQueryData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WNNProto$WNNNumberQueryData parseFrom(InputStream inputStream) throws IOException {
        return (WNNProto$WNNNumberQueryData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WNNProto$WNNNumberQueryData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WNNProto$WNNNumberQueryData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WNNProto$WNNNumberQueryData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WNNProto$WNNNumberQueryData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WNNProto$WNNNumberQueryData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WNNProto$WNNNumberQueryData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
