package com.heytap.health.bandface.data;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.p11;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public final class BandFace$syncChoosedWatchface extends GeneratedMessageLite<BandFace$syncChoosedWatchface, Builder> implements BandFace$syncChoosedWatchfaceOrBuilder {
    public static final int CHOOSEDIDX_FIELD_NUMBER = 1;
    public static final int CHOOSEDID_FIELD_NUMBER = 2;
    private static final BandFace$syncChoosedWatchface DEFAULT_INSTANCE;
    private static volatile Parser<BandFace$syncChoosedWatchface> PARSER;
    private String choosedID_ = "";
    private int choosedIdx_;

    public static final class Builder extends GeneratedMessageLite.Builder<BandFace$syncChoosedWatchface, Builder> implements BandFace$syncChoosedWatchfaceOrBuilder {
        public Builder clearChoosedID() {
            copyOnWrite();
            ((BandFace$syncChoosedWatchface) this.instance).clearChoosedID();
            return this;
        }

        public Builder clearChoosedIdx() {
            copyOnWrite();
            ((BandFace$syncChoosedWatchface) this.instance).clearChoosedIdx();
            return this;
        }

        @Override // com.heytap.health.bandface.data.BandFace$syncChoosedWatchfaceOrBuilder
        public String getChoosedID() {
            return ((BandFace$syncChoosedWatchface) this.instance).getChoosedID();
        }

        @Override // com.heytap.health.bandface.data.BandFace$syncChoosedWatchfaceOrBuilder
        public ByteString getChoosedIDBytes() {
            return ((BandFace$syncChoosedWatchface) this.instance).getChoosedIDBytes();
        }

        @Override // com.heytap.health.bandface.data.BandFace$syncChoosedWatchfaceOrBuilder
        public int getChoosedIdx() {
            return ((BandFace$syncChoosedWatchface) this.instance).getChoosedIdx();
        }

        public Builder setChoosedID(String str) {
            copyOnWrite();
            ((BandFace$syncChoosedWatchface) this.instance).setChoosedID(str);
            return this;
        }

        public Builder setChoosedIDBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BandFace$syncChoosedWatchface) this.instance).setChoosedIDBytes(byteString);
            return this;
        }

        public Builder setChoosedIdx(int i) {
            copyOnWrite();
            ((BandFace$syncChoosedWatchface) this.instance).setChoosedIdx(i);
            return this;
        }

        private Builder() {
            super(BandFace$syncChoosedWatchface.DEFAULT_INSTANCE);
        }
    }

    static {
        BandFace$syncChoosedWatchface bandFace$syncChoosedWatchface = new BandFace$syncChoosedWatchface();
        DEFAULT_INSTANCE = bandFace$syncChoosedWatchface;
        GeneratedMessageLite.registerDefaultInstance(BandFace$syncChoosedWatchface.class, bandFace$syncChoosedWatchface);
    }

    private BandFace$syncChoosedWatchface() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearChoosedID() {
        this.choosedID_ = getDefaultInstance().getChoosedID();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearChoosedIdx() {
        this.choosedIdx_ = 0;
    }

    public static BandFace$syncChoosedWatchface getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static BandFace$syncChoosedWatchface parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BandFace$syncChoosedWatchface) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BandFace$syncChoosedWatchface parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BandFace$syncChoosedWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BandFace$syncChoosedWatchface> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChoosedID(String str) {
        str.getClass();
        this.choosedID_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChoosedIDBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.choosedID_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChoosedIdx(int i) {
        this.choosedIdx_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = p11.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new BandFace$syncChoosedWatchface();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002Ȉ", new Object[]{"choosedIdx_", "choosedID_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BandFace$syncChoosedWatchface> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BandFace$syncChoosedWatchface.class) {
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

    @Override // com.heytap.health.bandface.data.BandFace$syncChoosedWatchfaceOrBuilder
    public String getChoosedID() {
        return this.choosedID_;
    }

    @Override // com.heytap.health.bandface.data.BandFace$syncChoosedWatchfaceOrBuilder
    public ByteString getChoosedIDBytes() {
        return ByteString.copyFromUtf8(this.choosedID_);
    }

    @Override // com.heytap.health.bandface.data.BandFace$syncChoosedWatchfaceOrBuilder
    public int getChoosedIdx() {
        return this.choosedIdx_;
    }

    public static Builder newBuilder(BandFace$syncChoosedWatchface bandFace$syncChoosedWatchface) {
        return DEFAULT_INSTANCE.createBuilder(bandFace$syncChoosedWatchface);
    }

    public static BandFace$syncChoosedWatchface parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$syncChoosedWatchface) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BandFace$syncChoosedWatchface parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$syncChoosedWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BandFace$syncChoosedWatchface parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BandFace$syncChoosedWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BandFace$syncChoosedWatchface parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$syncChoosedWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BandFace$syncChoosedWatchface parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BandFace$syncChoosedWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BandFace$syncChoosedWatchface parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$syncChoosedWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BandFace$syncChoosedWatchface parseFrom(InputStream inputStream) throws IOException {
        return (BandFace$syncChoosedWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BandFace$syncChoosedWatchface parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$syncChoosedWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BandFace$syncChoosedWatchface parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BandFace$syncChoosedWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BandFace$syncChoosedWatchface parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$syncChoosedWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
