package com.heytap.health.bandface.data;

import androidx.room.util.TableInfo;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.bandface.data.BandFace$watchface;
import com.oplus.aiunit.vision.p11;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public final class BandFace$pushWatchface extends GeneratedMessageLite<BandFace$pushWatchface, Builder> implements BandFace$pushWatchfaceOrBuilder {
    private static final BandFace$pushWatchface DEFAULT_INSTANCE;
    public static final int FILESIZE_FIELD_NUMBER = 3;
    public static final int INDEX_FIELD_NUMBER = 2;
    private static volatile Parser<BandFace$pushWatchface> PARSER = null;
    public static final int WATCHFACE_FIELD_NUMBER = 1;
    private int bitField0_;
    private int fileSize_;
    private int index_;
    private BandFace$watchface watchface_;

    public static final class Builder extends GeneratedMessageLite.Builder<BandFace$pushWatchface, Builder> implements BandFace$pushWatchfaceOrBuilder {
        public Builder clearFileSize() {
            copyOnWrite();
            ((BandFace$pushWatchface) this.instance).clearFileSize();
            return this;
        }

        public Builder clearIndex() {
            copyOnWrite();
            ((BandFace$pushWatchface) this.instance).clearIndex();
            return this;
        }

        public Builder clearWatchface() {
            copyOnWrite();
            ((BandFace$pushWatchface) this.instance).clearWatchface();
            return this;
        }

        @Override // com.heytap.health.bandface.data.BandFace$pushWatchfaceOrBuilder
        public int getFileSize() {
            return ((BandFace$pushWatchface) this.instance).getFileSize();
        }

        @Override // com.heytap.health.bandface.data.BandFace$pushWatchfaceOrBuilder
        public int getIndex() {
            return ((BandFace$pushWatchface) this.instance).getIndex();
        }

        @Override // com.heytap.health.bandface.data.BandFace$pushWatchfaceOrBuilder
        public BandFace$watchface getWatchface() {
            return ((BandFace$pushWatchface) this.instance).getWatchface();
        }

        @Override // com.heytap.health.bandface.data.BandFace$pushWatchfaceOrBuilder
        public boolean hasWatchface() {
            return ((BandFace$pushWatchface) this.instance).hasWatchface();
        }

        public Builder mergeWatchface(BandFace$watchface bandFace$watchface) {
            copyOnWrite();
            ((BandFace$pushWatchface) this.instance).mergeWatchface(bandFace$watchface);
            return this;
        }

        public Builder setFileSize(int i) {
            copyOnWrite();
            ((BandFace$pushWatchface) this.instance).setFileSize(i);
            return this;
        }

        public Builder setIndex(int i) {
            copyOnWrite();
            ((BandFace$pushWatchface) this.instance).setIndex(i);
            return this;
        }

        public Builder setWatchface(BandFace$watchface bandFace$watchface) {
            copyOnWrite();
            ((BandFace$pushWatchface) this.instance).setWatchface(bandFace$watchface);
            return this;
        }

        private Builder() {
            super(BandFace$pushWatchface.DEFAULT_INSTANCE);
        }

        public Builder setWatchface(BandFace$watchface.Builder builder) {
            copyOnWrite();
            ((BandFace$pushWatchface) this.instance).setWatchface(builder.build());
            return this;
        }
    }

    static {
        BandFace$pushWatchface bandFace$pushWatchface = new BandFace$pushWatchface();
        DEFAULT_INSTANCE = bandFace$pushWatchface;
        GeneratedMessageLite.registerDefaultInstance(BandFace$pushWatchface.class, bandFace$pushWatchface);
    }

    private BandFace$pushWatchface() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFileSize() {
        this.fileSize_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIndex() {
        this.index_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWatchface() {
        this.watchface_ = null;
        this.bitField0_ &= -2;
    }

    public static BandFace$pushWatchface getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeWatchface(BandFace$watchface bandFace$watchface) {
        bandFace$watchface.getClass();
        BandFace$watchface bandFace$watchface2 = this.watchface_;
        if (bandFace$watchface2 == null || bandFace$watchface2 == BandFace$watchface.getDefaultInstance()) {
            this.watchface_ = bandFace$watchface;
        } else {
            this.watchface_ = BandFace$watchface.newBuilder(this.watchface_).mergeFrom((BandFace$watchface.Builder) bandFace$watchface).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static BandFace$pushWatchface parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BandFace$pushWatchface) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BandFace$pushWatchface parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BandFace$pushWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BandFace$pushWatchface> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileSize(int i) {
        this.fileSize_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndex(int i) {
        this.index_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWatchface(BandFace$watchface bandFace$watchface) {
        bandFace$watchface.getClass();
        this.watchface_ = bandFace$watchface;
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = p11.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new BandFace$pushWatchface();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b", new Object[]{"bitField0_", "watchface_", TableInfo.Index.DEFAULT_PREFIX, "fileSize_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BandFace$pushWatchface> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BandFace$pushWatchface.class) {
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

    @Override // com.heytap.health.bandface.data.BandFace$pushWatchfaceOrBuilder
    public int getFileSize() {
        return this.fileSize_;
    }

    @Override // com.heytap.health.bandface.data.BandFace$pushWatchfaceOrBuilder
    public int getIndex() {
        return this.index_;
    }

    @Override // com.heytap.health.bandface.data.BandFace$pushWatchfaceOrBuilder
    public BandFace$watchface getWatchface() {
        BandFace$watchface bandFace$watchface = this.watchface_;
        return bandFace$watchface == null ? BandFace$watchface.getDefaultInstance() : bandFace$watchface;
    }

    @Override // com.heytap.health.bandface.data.BandFace$pushWatchfaceOrBuilder
    public boolean hasWatchface() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(BandFace$pushWatchface bandFace$pushWatchface) {
        return DEFAULT_INSTANCE.createBuilder(bandFace$pushWatchface);
    }

    public static BandFace$pushWatchface parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$pushWatchface) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BandFace$pushWatchface parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$pushWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BandFace$pushWatchface parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BandFace$pushWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BandFace$pushWatchface parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$pushWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BandFace$pushWatchface parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BandFace$pushWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BandFace$pushWatchface parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$pushWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BandFace$pushWatchface parseFrom(InputStream inputStream) throws IOException {
        return (BandFace$pushWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BandFace$pushWatchface parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$pushWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BandFace$pushWatchface parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BandFace$pushWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BandFace$pushWatchface parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$pushWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
