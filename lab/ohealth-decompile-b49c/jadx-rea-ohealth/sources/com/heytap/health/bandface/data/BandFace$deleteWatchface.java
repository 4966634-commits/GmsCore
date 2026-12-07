package com.heytap.health.bandface.data;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.p11;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public final class BandFace$deleteWatchface extends GeneratedMessageLite<BandFace$deleteWatchface, Builder> implements BandFace$deleteWatchfaceOrBuilder {
    private static final BandFace$deleteWatchface DEFAULT_INSTANCE;
    private static volatile Parser<BandFace$deleteWatchface> PARSER = null;
    public static final int WATCHDIALID_FIELD_NUMBER = 1;
    private Internal.ProtobufList<String> watchDialId_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<BandFace$deleteWatchface, Builder> implements BandFace$deleteWatchfaceOrBuilder {
        public Builder addAllWatchDialId(Iterable<String> iterable) {
            copyOnWrite();
            ((BandFace$deleteWatchface) this.instance).addAllWatchDialId(iterable);
            return this;
        }

        public Builder addWatchDialId(String str) {
            copyOnWrite();
            ((BandFace$deleteWatchface) this.instance).addWatchDialId(str);
            return this;
        }

        public Builder addWatchDialIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BandFace$deleteWatchface) this.instance).addWatchDialIdBytes(byteString);
            return this;
        }

        public Builder clearWatchDialId() {
            copyOnWrite();
            ((BandFace$deleteWatchface) this.instance).clearWatchDialId();
            return this;
        }

        @Override // com.heytap.health.bandface.data.BandFace$deleteWatchfaceOrBuilder
        public String getWatchDialId(int i) {
            return ((BandFace$deleteWatchface) this.instance).getWatchDialId(i);
        }

        @Override // com.heytap.health.bandface.data.BandFace$deleteWatchfaceOrBuilder
        public ByteString getWatchDialIdBytes(int i) {
            return ((BandFace$deleteWatchface) this.instance).getWatchDialIdBytes(i);
        }

        @Override // com.heytap.health.bandface.data.BandFace$deleteWatchfaceOrBuilder
        public int getWatchDialIdCount() {
            return ((BandFace$deleteWatchface) this.instance).getWatchDialIdCount();
        }

        @Override // com.heytap.health.bandface.data.BandFace$deleteWatchfaceOrBuilder
        public List<String> getWatchDialIdList() {
            return Collections.unmodifiableList(((BandFace$deleteWatchface) this.instance).getWatchDialIdList());
        }

        public Builder setWatchDialId(int i, String str) {
            copyOnWrite();
            ((BandFace$deleteWatchface) this.instance).setWatchDialId(i, str);
            return this;
        }

        private Builder() {
            super(BandFace$deleteWatchface.DEFAULT_INSTANCE);
        }
    }

    static {
        BandFace$deleteWatchface bandFace$deleteWatchface = new BandFace$deleteWatchface();
        DEFAULT_INSTANCE = bandFace$deleteWatchface;
        GeneratedMessageLite.registerDefaultInstance(BandFace$deleteWatchface.class, bandFace$deleteWatchface);
    }

    private BandFace$deleteWatchface() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllWatchDialId(Iterable<String> iterable) {
        ensureWatchDialIdIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.watchDialId_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWatchDialId(String str) {
        str.getClass();
        ensureWatchDialIdIsMutable();
        this.watchDialId_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWatchDialIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        ensureWatchDialIdIsMutable();
        this.watchDialId_.add(byteString.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWatchDialId() {
        this.watchDialId_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureWatchDialIdIsMutable() {
        Internal.ProtobufList<String> protobufList = this.watchDialId_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.watchDialId_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static BandFace$deleteWatchface getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static BandFace$deleteWatchface parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BandFace$deleteWatchface) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BandFace$deleteWatchface parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BandFace$deleteWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BandFace$deleteWatchface> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWatchDialId(int i, String str) {
        str.getClass();
        ensureWatchDialIdIsMutable();
        this.watchDialId_.set(i, str);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = p11.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new BandFace$deleteWatchface();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"watchDialId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BandFace$deleteWatchface> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BandFace$deleteWatchface.class) {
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

    @Override // com.heytap.health.bandface.data.BandFace$deleteWatchfaceOrBuilder
    public String getWatchDialId(int i) {
        return this.watchDialId_.get(i);
    }

    @Override // com.heytap.health.bandface.data.BandFace$deleteWatchfaceOrBuilder
    public ByteString getWatchDialIdBytes(int i) {
        return ByteString.copyFromUtf8(this.watchDialId_.get(i));
    }

    @Override // com.heytap.health.bandface.data.BandFace$deleteWatchfaceOrBuilder
    public int getWatchDialIdCount() {
        return this.watchDialId_.size();
    }

    @Override // com.heytap.health.bandface.data.BandFace$deleteWatchfaceOrBuilder
    public List<String> getWatchDialIdList() {
        return this.watchDialId_;
    }

    public static Builder newBuilder(BandFace$deleteWatchface bandFace$deleteWatchface) {
        return DEFAULT_INSTANCE.createBuilder(bandFace$deleteWatchface);
    }

    public static BandFace$deleteWatchface parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$deleteWatchface) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BandFace$deleteWatchface parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$deleteWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BandFace$deleteWatchface parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BandFace$deleteWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BandFace$deleteWatchface parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$deleteWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BandFace$deleteWatchface parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BandFace$deleteWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BandFace$deleteWatchface parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$deleteWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BandFace$deleteWatchface parseFrom(InputStream inputStream) throws IOException {
        return (BandFace$deleteWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BandFace$deleteWatchface parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$deleteWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BandFace$deleteWatchface parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BandFace$deleteWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BandFace$deleteWatchface parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$deleteWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
