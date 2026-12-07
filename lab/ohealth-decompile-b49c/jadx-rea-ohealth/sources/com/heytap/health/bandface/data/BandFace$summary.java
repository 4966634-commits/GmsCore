package com.heytap.health.bandface.data;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.bandface.data.BandFace$resolution;
import com.oplus.aiunit.vision.p11;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public final class BandFace$summary extends GeneratedMessageLite<BandFace$summary, Builder> implements BandFace$summaryOrBuilder {
    public static final int CAPACITY_FIELD_NUMBER = 1;
    public static final int CHOOSED_FIELD_NUMBER = 4;
    private static final BandFace$summary DEFAULT_INSTANCE;
    private static volatile Parser<BandFace$summary> PARSER = null;
    public static final int RESOLUTION_FIELD_NUMBER = 2;
    public static final int WATCHDIALIDS_FIELD_NUMBER = 3;
    private int bitField0_;
    private int capacity_;
    private BandFace$resolution resolution_;
    private Internal.ProtobufList<String> watchDialIds_ = GeneratedMessageLite.emptyProtobufList();
    private String choosed_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<BandFace$summary, Builder> implements BandFace$summaryOrBuilder {
        public Builder addAllWatchDialIds(Iterable<String> iterable) {
            copyOnWrite();
            ((BandFace$summary) this.instance).addAllWatchDialIds(iterable);
            return this;
        }

        public Builder addWatchDialIds(String str) {
            copyOnWrite();
            ((BandFace$summary) this.instance).addWatchDialIds(str);
            return this;
        }

        public Builder addWatchDialIdsBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BandFace$summary) this.instance).addWatchDialIdsBytes(byteString);
            return this;
        }

        public Builder clearCapacity() {
            copyOnWrite();
            ((BandFace$summary) this.instance).clearCapacity();
            return this;
        }

        public Builder clearChoosed() {
            copyOnWrite();
            ((BandFace$summary) this.instance).clearChoosed();
            return this;
        }

        public Builder clearResolution() {
            copyOnWrite();
            ((BandFace$summary) this.instance).clearResolution();
            return this;
        }

        public Builder clearWatchDialIds() {
            copyOnWrite();
            ((BandFace$summary) this.instance).clearWatchDialIds();
            return this;
        }

        @Override // com.heytap.health.bandface.data.BandFace$summaryOrBuilder
        public int getCapacity() {
            return ((BandFace$summary) this.instance).getCapacity();
        }

        @Override // com.heytap.health.bandface.data.BandFace$summaryOrBuilder
        public String getChoosed() {
            return ((BandFace$summary) this.instance).getChoosed();
        }

        @Override // com.heytap.health.bandface.data.BandFace$summaryOrBuilder
        public ByteString getChoosedBytes() {
            return ((BandFace$summary) this.instance).getChoosedBytes();
        }

        @Override // com.heytap.health.bandface.data.BandFace$summaryOrBuilder
        public BandFace$resolution getResolution() {
            return ((BandFace$summary) this.instance).getResolution();
        }

        @Override // com.heytap.health.bandface.data.BandFace$summaryOrBuilder
        public String getWatchDialIds(int i) {
            return ((BandFace$summary) this.instance).getWatchDialIds(i);
        }

        @Override // com.heytap.health.bandface.data.BandFace$summaryOrBuilder
        public ByteString getWatchDialIdsBytes(int i) {
            return ((BandFace$summary) this.instance).getWatchDialIdsBytes(i);
        }

        @Override // com.heytap.health.bandface.data.BandFace$summaryOrBuilder
        public int getWatchDialIdsCount() {
            return ((BandFace$summary) this.instance).getWatchDialIdsCount();
        }

        @Override // com.heytap.health.bandface.data.BandFace$summaryOrBuilder
        public List<String> getWatchDialIdsList() {
            return Collections.unmodifiableList(((BandFace$summary) this.instance).getWatchDialIdsList());
        }

        @Override // com.heytap.health.bandface.data.BandFace$summaryOrBuilder
        public boolean hasResolution() {
            return ((BandFace$summary) this.instance).hasResolution();
        }

        public Builder mergeResolution(BandFace$resolution bandFace$resolution) {
            copyOnWrite();
            ((BandFace$summary) this.instance).mergeResolution(bandFace$resolution);
            return this;
        }

        public Builder setCapacity(int i) {
            copyOnWrite();
            ((BandFace$summary) this.instance).setCapacity(i);
            return this;
        }

        public Builder setChoosed(String str) {
            copyOnWrite();
            ((BandFace$summary) this.instance).setChoosed(str);
            return this;
        }

        public Builder setChoosedBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BandFace$summary) this.instance).setChoosedBytes(byteString);
            return this;
        }

        public Builder setResolution(BandFace$resolution bandFace$resolution) {
            copyOnWrite();
            ((BandFace$summary) this.instance).setResolution(bandFace$resolution);
            return this;
        }

        public Builder setWatchDialIds(int i, String str) {
            copyOnWrite();
            ((BandFace$summary) this.instance).setWatchDialIds(i, str);
            return this;
        }

        private Builder() {
            super(BandFace$summary.DEFAULT_INSTANCE);
        }

        public Builder setResolution(BandFace$resolution.Builder builder) {
            copyOnWrite();
            ((BandFace$summary) this.instance).setResolution(builder.build());
            return this;
        }
    }

    static {
        BandFace$summary bandFace$summary = new BandFace$summary();
        DEFAULT_INSTANCE = bandFace$summary;
        GeneratedMessageLite.registerDefaultInstance(BandFace$summary.class, bandFace$summary);
    }

    private BandFace$summary() {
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
    public void clearCapacity() {
        this.capacity_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearChoosed() {
        this.choosed_ = getDefaultInstance().getChoosed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResolution() {
        this.resolution_ = null;
        this.bitField0_ &= -2;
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

    public static BandFace$summary getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeResolution(BandFace$resolution bandFace$resolution) {
        bandFace$resolution.getClass();
        BandFace$resolution bandFace$resolution2 = this.resolution_;
        if (bandFace$resolution2 == null || bandFace$resolution2 == BandFace$resolution.getDefaultInstance()) {
            this.resolution_ = bandFace$resolution;
        } else {
            this.resolution_ = BandFace$resolution.newBuilder(this.resolution_).mergeFrom((BandFace$resolution.Builder) bandFace$resolution).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static BandFace$summary parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BandFace$summary) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BandFace$summary parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BandFace$summary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BandFace$summary> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCapacity(int i) {
        this.capacity_ = i;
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
    public void setResolution(BandFace$resolution bandFace$resolution) {
        bandFace$resolution.getClass();
        this.resolution_ = bandFace$resolution;
        this.bitField0_ |= 1;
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
                return new BandFace$summary();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u000b\u0002ဉ\u0000\u0003Ț\u0004Ȉ", new Object[]{"bitField0_", "capacity_", "resolution_", "watchDialIds_", "choosed_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BandFace$summary> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BandFace$summary.class) {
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

    @Override // com.heytap.health.bandface.data.BandFace$summaryOrBuilder
    public int getCapacity() {
        return this.capacity_;
    }

    @Override // com.heytap.health.bandface.data.BandFace$summaryOrBuilder
    public String getChoosed() {
        return this.choosed_;
    }

    @Override // com.heytap.health.bandface.data.BandFace$summaryOrBuilder
    public ByteString getChoosedBytes() {
        return ByteString.copyFromUtf8(this.choosed_);
    }

    @Override // com.heytap.health.bandface.data.BandFace$summaryOrBuilder
    public BandFace$resolution getResolution() {
        BandFace$resolution bandFace$resolution = this.resolution_;
        return bandFace$resolution == null ? BandFace$resolution.getDefaultInstance() : bandFace$resolution;
    }

    @Override // com.heytap.health.bandface.data.BandFace$summaryOrBuilder
    public String getWatchDialIds(int i) {
        return this.watchDialIds_.get(i);
    }

    @Override // com.heytap.health.bandface.data.BandFace$summaryOrBuilder
    public ByteString getWatchDialIdsBytes(int i) {
        return ByteString.copyFromUtf8(this.watchDialIds_.get(i));
    }

    @Override // com.heytap.health.bandface.data.BandFace$summaryOrBuilder
    public int getWatchDialIdsCount() {
        return this.watchDialIds_.size();
    }

    @Override // com.heytap.health.bandface.data.BandFace$summaryOrBuilder
    public List<String> getWatchDialIdsList() {
        return this.watchDialIds_;
    }

    @Override // com.heytap.health.bandface.data.BandFace$summaryOrBuilder
    public boolean hasResolution() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(BandFace$summary bandFace$summary) {
        return DEFAULT_INSTANCE.createBuilder(bandFace$summary);
    }

    public static BandFace$summary parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$summary) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BandFace$summary parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$summary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BandFace$summary parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BandFace$summary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BandFace$summary parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$summary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BandFace$summary parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BandFace$summary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BandFace$summary parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BandFace$summary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BandFace$summary parseFrom(InputStream inputStream) throws IOException {
        return (BandFace$summary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BandFace$summary parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$summary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BandFace$summary parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BandFace$summary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BandFace$summary parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BandFace$summary) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
