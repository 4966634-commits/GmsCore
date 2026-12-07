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
public final class BandFace$pushStatus extends GeneratedMessageLite<BandFace$pushStatus, Builder> implements BandFace$pushStatusOrBuilder {
    private static final BandFace$pushStatus DEFAULT_INSTANCE;
    public static final int ERRORCODE_FIELD_NUMBER = 3;
    private static volatile Parser<BandFace$pushStatus> PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 2;
    public static final int WATCHDIALID_FIELD_NUMBER = 1;
    private int errorCode_;
    private int status_;
    private String watchDialId_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<BandFace$pushStatus, Builder> implements BandFace$pushStatusOrBuilder {
        public Builder clearErrorCode() {
            copyOnWrite();
            ((BandFace$pushStatus) this.instance).clearErrorCode();
            return this;
        }

        public Builder clearStatus() {
            copyOnWrite();
            ((BandFace$pushStatus) this.instance).clearStatus();
            return this;
        }

        public Builder clearWatchDialId() {
            copyOnWrite();
            ((BandFace$pushStatus) this.instance).clearWatchDialId();
            return this;
        }

        @Override // com.heytap.health.bandface.data.BandFace$pushStatusOrBuilder
        public int getErrorCode() {
            return ((BandFace$pushStatus) this.instance).getErrorCode();
        }

        @Override // com.heytap.health.bandface.data.BandFace$pushStatusOrBuilder
        public int getStatus() {
            return ((BandFace$pushStatus) this.instance).getStatus();
        }

        @Override // com.heytap.health.bandface.data.BandFace$pushStatusOrBuilder
        public String getWatchDialId() {
            return ((BandFace$pushStatus) this.instance).getWatchDialId();
        }

        @Override // com.heytap.health.bandface.data.BandFace$pushStatusOrBuilder
        public ByteString getWatchDialIdBytes() {
            return ((BandFace$pushStatus) this.instance).getWatchDialIdBytes();
        }

        public Builder setErrorCode(int i) {
            copyOnWrite();
            ((BandFace$pushStatus) this.instance).setErrorCode(i);
            return this;
        }

        public Builder setStatus(int i) {
            copyOnWrite();
            ((BandFace$pushStatus) this.instance).setStatus(i);
            return this;
        }

        public Builder setWatchDialId(String str) {
            copyOnWrite();
            ((BandFace$pushStatus) this.instance).setWatchDialId(str);
            return this;
        }

        public Builder setWatchDialIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BandFace$pushStatus) this.instance).setWatchDialIdBytes(byteString);
            return this;
        }

        private Builder() {
            super(BandFace$pushStatus.DEFAULT_INSTANCE);
        }
    }

    static {
        BandFace$pushStatus bandFace$pushStatus = new BandFace$pushStatus();
        DEFAULT_INSTANCE = bandFace$pushStatus;
        GeneratedMessageLite.registerDefaultInstance(BandFace$pushStatus.class, bandFace$pushStatus);
    }

    private BandFace$pushStatus() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearErrorCode() {
        this.errorCode_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStatus() {
        this.status_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWatchDialId() {
        this.watchDialId_ = getDefaultInstance().getWatchDialId();
    }

    public static BandFace$pushStatus getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static BandFace$pushStatus parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BandFace$pushStatus) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BandFace$pushStatus parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BandFace$pushStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BandFace$pushStatus> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorCode(int i) {
        this.errorCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStatus(int i) {
        this.status_ = i;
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
                return new BandFace$pushStatus();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u000b\u0003\u000b", new Object[]{"watchDialId_", "status_", "errorCode_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BandFace$pushStatus> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BandFace$pushStatus.class) {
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

    @Override // com.heytap.health.bandface.data.BandFace$pushStatusOrBuilder
    public int getErrorCode() {
        return this.errorCode_;
    }

    @Override // com.heytap.health.bandface.data.BandFace$pushStatusOrBuilder
    public int getStatus() {
        return this.status_;
    }

    @Override // com.heytap.health.bandface.data.BandFace$pushStatusOrBuilder
    public String getWatchDialId() {
        return this.watchDialId_;
    }

    @Override // com.heytap.health.bandface.data.BandFace$pushStatusOrBuilder
    public ByteString getWatchDialIdBytes() {
        return ByteString.copyFromUtf8(this.watchDialId_);
    }

    public static Builder newBuilder(BandFace$pushStatus bandFace$pushStatus) {
        return DEFAULT_INSTANCE.createBuilder(bandFace$pushStatus);
    }

    public static BandFace$pushStatus parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$pushStatus) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BandFace$pushStatus parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$pushStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BandFace$pushStatus parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BandFace$pushStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BandFace$pushStatus parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$pushStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BandFace$pushStatus parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BandFace$pushStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BandFace$pushStatus parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$pushStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BandFace$pushStatus parseFrom(InputStream inputStream) throws IOException {
        return (BandFace$pushStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BandFace$pushStatus parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$pushStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BandFace$pushStatus parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BandFace$pushStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BandFace$pushStatus parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$pushStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
