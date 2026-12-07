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
public final class BandFace$sortWatchface extends GeneratedMessageLite<BandFace$sortWatchface, Builder> implements BandFace$sortWatchfaceOrBuilder {
    public static final int CHOOSED_FIELD_NUMBER = 2;
    private static final BandFace$sortWatchface DEFAULT_INSTANCE;
    private static volatile Parser<BandFace$sortWatchface> PARSER = null;
    public static final int WATCHDIALIDS_FIELD_NUMBER = 1;
    private Internal.ProtobufList<String> watchDialIds_ = GeneratedMessageLite.emptyProtobufList();
    private String choosed_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<BandFace$sortWatchface, Builder> implements BandFace$sortWatchfaceOrBuilder {
        public Builder addAllWatchDialIds(Iterable<String> iterable) {
            copyOnWrite();
            ((BandFace$sortWatchface) this.instance).addAllWatchDialIds(iterable);
            return this;
        }

        public Builder addWatchDialIds(String str) {
            copyOnWrite();
            ((BandFace$sortWatchface) this.instance).addWatchDialIds(str);
            return this;
        }

        public Builder addWatchDialIdsBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BandFace$sortWatchface) this.instance).addWatchDialIdsBytes(byteString);
            return this;
        }

        public Builder clearChoosed() {
            copyOnWrite();
            ((BandFace$sortWatchface) this.instance).clearChoosed();
            return this;
        }

        public Builder clearWatchDialIds() {
            copyOnWrite();
            ((BandFace$sortWatchface) this.instance).clearWatchDialIds();
            return this;
        }

        @Override // com.heytap.health.bandface.data.BandFace$sortWatchfaceOrBuilder
        public String getChoosed() {
            return ((BandFace$sortWatchface) this.instance).getChoosed();
        }

        @Override // com.heytap.health.bandface.data.BandFace$sortWatchfaceOrBuilder
        public ByteString getChoosedBytes() {
            return ((BandFace$sortWatchface) this.instance).getChoosedBytes();
        }

        @Override // com.heytap.health.bandface.data.BandFace$sortWatchfaceOrBuilder
        public String getWatchDialIds(int i) {
            return ((BandFace$sortWatchface) this.instance).getWatchDialIds(i);
        }

        @Override // com.heytap.health.bandface.data.BandFace$sortWatchfaceOrBuilder
        public ByteString getWatchDialIdsBytes(int i) {
            return ((BandFace$sortWatchface) this.instance).getWatchDialIdsBytes(i);
        }

        @Override // com.heytap.health.bandface.data.BandFace$sortWatchfaceOrBuilder
        public int getWatchDialIdsCount() {
            return ((BandFace$sortWatchface) this.instance).getWatchDialIdsCount();
        }

        @Override // com.heytap.health.bandface.data.BandFace$sortWatchfaceOrBuilder
        public List<String> getWatchDialIdsList() {
            return Collections.unmodifiableList(((BandFace$sortWatchface) this.instance).getWatchDialIdsList());
        }

        public Builder setChoosed(String str) {
            copyOnWrite();
            ((BandFace$sortWatchface) this.instance).setChoosed(str);
            return this;
        }

        public Builder setChoosedBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BandFace$sortWatchface) this.instance).setChoosedBytes(byteString);
            return this;
        }

        public Builder setWatchDialIds(int i, String str) {
            copyOnWrite();
            ((BandFace$sortWatchface) this.instance).setWatchDialIds(i, str);
            return this;
        }

        private Builder() {
            super(BandFace$sortWatchface.DEFAULT_INSTANCE);
        }
    }

    static {
        BandFace$sortWatchface bandFace$sortWatchface = new BandFace$sortWatchface();
        DEFAULT_INSTANCE = bandFace$sortWatchface;
        GeneratedMessageLite.registerDefaultInstance(BandFace$sortWatchface.class, bandFace$sortWatchface);
    }

    private BandFace$sortWatchface() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllWatchDialIds(Iterable<String> iterable) {
        ensureWatchDialIdsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.watchDialIds_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWatchDialIds(String str) {
        str.getClass();
        ensureWatchDialIdsIsMutable();
        this.watchDialIds_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWatchDialIdsBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        ensureWatchDialIdsIsMutable();
        this.watchDialIds_.add(byteString.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearChoosed() {
        this.choosed_ = getDefaultInstance().getChoosed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWatchDialIds() {
        this.watchDialIds_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureWatchDialIdsIsMutable() {
        Internal.ProtobufList<String> protobufList = this.watchDialIds_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.watchDialIds_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static BandFace$sortWatchface getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static BandFace$sortWatchface parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BandFace$sortWatchface) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BandFace$sortWatchface parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BandFace$sortWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BandFace$sortWatchface> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChoosed(String str) {
        str.getClass();
        this.choosed_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChoosedBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.choosed_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWatchDialIds(int i, String str) {
        str.getClass();
        ensureWatchDialIdsIsMutable();
        this.watchDialIds_.set(i, str);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = p11.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new BandFace$sortWatchface();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ț\u0002Ȉ", new Object[]{"watchDialIds_", "choosed_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BandFace$sortWatchface> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BandFace$sortWatchface.class) {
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

    @Override // com.heytap.health.bandface.data.BandFace$sortWatchfaceOrBuilder
    public String getChoosed() {
        return this.choosed_;
    }

    @Override // com.heytap.health.bandface.data.BandFace$sortWatchfaceOrBuilder
    public ByteString getChoosedBytes() {
        return ByteString.copyFromUtf8(this.choosed_);
    }

    @Override // com.heytap.health.bandface.data.BandFace$sortWatchfaceOrBuilder
    public String getWatchDialIds(int i) {
        return this.watchDialIds_.get(i);
    }

    @Override // com.heytap.health.bandface.data.BandFace$sortWatchfaceOrBuilder
    public ByteString getWatchDialIdsBytes(int i) {
        return ByteString.copyFromUtf8(this.watchDialIds_.get(i));
    }

    @Override // com.heytap.health.bandface.data.BandFace$sortWatchfaceOrBuilder
    public int getWatchDialIdsCount() {
        return this.watchDialIds_.size();
    }

    @Override // com.heytap.health.bandface.data.BandFace$sortWatchfaceOrBuilder
    public List<String> getWatchDialIdsList() {
        return this.watchDialIds_;
    }

    public static Builder newBuilder(BandFace$sortWatchface bandFace$sortWatchface) {
        return DEFAULT_INSTANCE.createBuilder(bandFace$sortWatchface);
    }

    public static BandFace$sortWatchface parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$sortWatchface) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BandFace$sortWatchface parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$sortWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BandFace$sortWatchface parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BandFace$sortWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BandFace$sortWatchface parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$sortWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BandFace$sortWatchface parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BandFace$sortWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BandFace$sortWatchface parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$sortWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BandFace$sortWatchface parseFrom(InputStream inputStream) throws IOException {
        return (BandFace$sortWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BandFace$sortWatchface parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$sortWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BandFace$sortWatchface parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BandFace$sortWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BandFace$sortWatchface parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$sortWatchface) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
