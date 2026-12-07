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
public final class BandFace$watchface_req extends GeneratedMessageLite<BandFace$watchface_req, Builder> implements BandFace$watchface_reqOrBuilder {
    private static final BandFace$watchface_req DEFAULT_INSTANCE;
    private static volatile Parser<BandFace$watchface_req> PARSER = null;
    public static final int WATCHDIALID_FIELD_NUMBER = 1;
    private String watchDialId_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<BandFace$watchface_req, Builder> implements BandFace$watchface_reqOrBuilder {
        public Builder clearWatchDialId() {
            copyOnWrite();
            ((BandFace$watchface_req) this.instance).clearWatchDialId();
            return this;
        }

        @Override // com.heytap.health.bandface.data.BandFace$watchface_reqOrBuilder
        public String getWatchDialId() {
            return ((BandFace$watchface_req) this.instance).getWatchDialId();
        }

        @Override // com.heytap.health.bandface.data.BandFace$watchface_reqOrBuilder
        public ByteString getWatchDialIdBytes() {
            return ((BandFace$watchface_req) this.instance).getWatchDialIdBytes();
        }

        public Builder setWatchDialId(String str) {
            copyOnWrite();
            ((BandFace$watchface_req) this.instance).setWatchDialId(str);
            return this;
        }

        public Builder setWatchDialIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BandFace$watchface_req) this.instance).setWatchDialIdBytes(byteString);
            return this;
        }

        private Builder() {
            super(BandFace$watchface_req.DEFAULT_INSTANCE);
        }
    }

    static {
        BandFace$watchface_req bandFace$watchface_req = new BandFace$watchface_req();
        DEFAULT_INSTANCE = bandFace$watchface_req;
        GeneratedMessageLite.registerDefaultInstance(BandFace$watchface_req.class, bandFace$watchface_req);
    }

    private BandFace$watchface_req() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWatchDialId() {
        this.watchDialId_ = getDefaultInstance().getWatchDialId();
    }

    public static BandFace$watchface_req getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static BandFace$watchface_req parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BandFace$watchface_req) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BandFace$watchface_req parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BandFace$watchface_req) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BandFace$watchface_req> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWatchDialId(String str) {
        str.getClass();
        this.watchDialId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWatchDialIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.watchDialId_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = p11.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new BandFace$watchface_req();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"watchDialId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BandFace$watchface_req> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BandFace$watchface_req.class) {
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

    @Override // com.heytap.health.bandface.data.BandFace$watchface_reqOrBuilder
    public String getWatchDialId() {
        return this.watchDialId_;
    }

    @Override // com.heytap.health.bandface.data.BandFace$watchface_reqOrBuilder
    public ByteString getWatchDialIdBytes() {
        return ByteString.copyFromUtf8(this.watchDialId_);
    }

    public static Builder newBuilder(BandFace$watchface_req bandFace$watchface_req) {
        return DEFAULT_INSTANCE.createBuilder(bandFace$watchface_req);
    }

    public static BandFace$watchface_req parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$watchface_req) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BandFace$watchface_req parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$watchface_req) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BandFace$watchface_req parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BandFace$watchface_req) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BandFace$watchface_req parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$watchface_req) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BandFace$watchface_req parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BandFace$watchface_req) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BandFace$watchface_req parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$watchface_req) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BandFace$watchface_req parseFrom(InputStream inputStream) throws IOException {
        return (BandFace$watchface_req) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BandFace$watchface_req parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$watchface_req) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BandFace$watchface_req parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BandFace$watchface_req) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BandFace$watchface_req parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$watchface_req) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
