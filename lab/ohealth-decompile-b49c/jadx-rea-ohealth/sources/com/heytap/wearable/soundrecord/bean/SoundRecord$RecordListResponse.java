package com.heytap.wearable.soundrecord.bean;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordInfo;
import com.oplus.aiunit.vision.wtj;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public final class SoundRecord$RecordListResponse extends GeneratedMessageLite<SoundRecord$RecordListResponse, Builder> implements SoundRecord$RecordListResponseOrBuilder {
    public static final int CODE_FIELD_NUMBER = 1;
    private static final SoundRecord$RecordListResponse DEFAULT_INSTANCE;
    private static volatile Parser<SoundRecord$RecordListResponse> PARSER = null;
    public static final int RECORD_INFO_LIST_FIELD_NUMBER = 4;
    public static final int TIME_STAMP_FIELD_NUMBER = 2;
    public static final int TOTAL_SIZE_FIELD_NUMBER = 3;
    private int code_;
    private Internal.ProtobufList<SoundRecord$RecordInfo> recordInfoList_ = GeneratedMessageLite.emptyProtobufList();
    private long timeStamp_;
    private int totalSize_;

    public static final class Builder extends GeneratedMessageLite.Builder<SoundRecord$RecordListResponse, Builder> implements SoundRecord$RecordListResponseOrBuilder {
        public Builder addAllRecordInfoList(Iterable<? extends SoundRecord$RecordInfo> iterable) {
            copyOnWrite();
            ((SoundRecord$RecordListResponse) this.instance).addAllRecordInfoList(iterable);
            return this;
        }

        public Builder addRecordInfoList(SoundRecord$RecordInfo soundRecord$RecordInfo) {
            copyOnWrite();
            ((SoundRecord$RecordListResponse) this.instance).addRecordInfoList(soundRecord$RecordInfo);
            return this;
        }

        public Builder clearCode() {
            copyOnWrite();
            ((SoundRecord$RecordListResponse) this.instance).clearCode();
            return this;
        }

        public Builder clearRecordInfoList() {
            copyOnWrite();
            ((SoundRecord$RecordListResponse) this.instance).clearRecordInfoList();
            return this;
        }

        public Builder clearTimeStamp() {
            copyOnWrite();
            ((SoundRecord$RecordListResponse) this.instance).clearTimeStamp();
            return this;
        }

        public Builder clearTotalSize() {
            copyOnWrite();
            ((SoundRecord$RecordListResponse) this.instance).clearTotalSize();
            return this;
        }

        @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordListResponseOrBuilder
        public int getCode() {
            return ((SoundRecord$RecordListResponse) this.instance).getCode();
        }

        @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordListResponseOrBuilder
        public SoundRecord$RecordInfo getRecordInfoList(int i) {
            return ((SoundRecord$RecordListResponse) this.instance).getRecordInfoList(i);
        }

        @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordListResponseOrBuilder
        public int getRecordInfoListCount() {
            return ((SoundRecord$RecordListResponse) this.instance).getRecordInfoListCount();
        }

        @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordListResponseOrBuilder
        public List<SoundRecord$RecordInfo> getRecordInfoListList() {
            return Collections.unmodifiableList(((SoundRecord$RecordListResponse) this.instance).getRecordInfoListList());
        }

        @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordListResponseOrBuilder
        public long getTimeStamp() {
            return ((SoundRecord$RecordListResponse) this.instance).getTimeStamp();
        }

        @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordListResponseOrBuilder
        public int getTotalSize() {
            return ((SoundRecord$RecordListResponse) this.instance).getTotalSize();
        }

        public Builder removeRecordInfoList(int i) {
            copyOnWrite();
            ((SoundRecord$RecordListResponse) this.instance).removeRecordInfoList(i);
            return this;
        }

        public Builder setCode(int i) {
            copyOnWrite();
            ((SoundRecord$RecordListResponse) this.instance).setCode(i);
            return this;
        }

        public Builder setRecordInfoList(int i, SoundRecord$RecordInfo soundRecord$RecordInfo) {
            copyOnWrite();
            ((SoundRecord$RecordListResponse) this.instance).setRecordInfoList(i, soundRecord$RecordInfo);
            return this;
        }

        public Builder setTimeStamp(long j) {
            copyOnWrite();
            ((SoundRecord$RecordListResponse) this.instance).setTimeStamp(j);
            return this;
        }

        public Builder setTotalSize(int i) {
            copyOnWrite();
            ((SoundRecord$RecordListResponse) this.instance).setTotalSize(i);
            return this;
        }

        private Builder() {
            super(SoundRecord$RecordListResponse.DEFAULT_INSTANCE);
        }

        public Builder addRecordInfoList(int i, SoundRecord$RecordInfo soundRecord$RecordInfo) {
            copyOnWrite();
            ((SoundRecord$RecordListResponse) this.instance).addRecordInfoList(i, soundRecord$RecordInfo);
            return this;
        }

        public Builder setRecordInfoList(int i, SoundRecord$RecordInfo.Builder builder) {
            copyOnWrite();
            ((SoundRecord$RecordListResponse) this.instance).setRecordInfoList(i, builder.build());
            return this;
        }

        public Builder addRecordInfoList(SoundRecord$RecordInfo.Builder builder) {
            copyOnWrite();
            ((SoundRecord$RecordListResponse) this.instance).addRecordInfoList(builder.build());
            return this;
        }

        public Builder addRecordInfoList(int i, SoundRecord$RecordInfo.Builder builder) {
            copyOnWrite();
            ((SoundRecord$RecordListResponse) this.instance).addRecordInfoList(i, builder.build());
            return this;
        }
    }

    static {
        SoundRecord$RecordListResponse soundRecord$RecordListResponse = new SoundRecord$RecordListResponse();
        DEFAULT_INSTANCE = soundRecord$RecordListResponse;
        GeneratedMessageLite.registerDefaultInstance(SoundRecord$RecordListResponse.class, soundRecord$RecordListResponse);
    }

    private SoundRecord$RecordListResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRecordInfoList(Iterable<? extends SoundRecord$RecordInfo> iterable) {
        ensureRecordInfoListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.recordInfoList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRecordInfoList(SoundRecord$RecordInfo soundRecord$RecordInfo) {
        soundRecord$RecordInfo.getClass();
        ensureRecordInfoListIsMutable();
        this.recordInfoList_.add(soundRecord$RecordInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCode() {
        this.code_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRecordInfoList() {
        this.recordInfoList_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimeStamp() {
        this.timeStamp_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTotalSize() {
        this.totalSize_ = 0;
    }

    private void ensureRecordInfoListIsMutable() {
        Internal.ProtobufList<SoundRecord$RecordInfo> protobufList = this.recordInfoList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.recordInfoList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static SoundRecord$RecordListResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static SoundRecord$RecordListResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SoundRecord$RecordListResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SoundRecord$RecordListResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<SoundRecord$RecordListResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRecordInfoList(int i) {
        ensureRecordInfoListIsMutable();
        this.recordInfoList_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCode(int i) {
        this.code_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecordInfoList(int i, SoundRecord$RecordInfo soundRecord$RecordInfo) {
        soundRecord$RecordInfo.getClass();
        ensureRecordInfoListIsMutable();
        this.recordInfoList_.set(i, soundRecord$RecordInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimeStamp(long j) {
        this.timeStamp_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTotalSize(int i) {
        this.totalSize_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = wtj.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new SoundRecord$RecordListResponse();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u000b\u0002\u0003\u0003\u000b\u0004\u001b", new Object[]{"code_", "timeStamp_", "totalSize_", "recordInfoList_", SoundRecord$RecordInfo.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SoundRecord$RecordListResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (SoundRecord$RecordListResponse.class) {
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

    @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordListResponseOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordListResponseOrBuilder
    public SoundRecord$RecordInfo getRecordInfoList(int i) {
        return this.recordInfoList_.get(i);
    }

    @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordListResponseOrBuilder
    public int getRecordInfoListCount() {
        return this.recordInfoList_.size();
    }

    @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordListResponseOrBuilder
    public List<SoundRecord$RecordInfo> getRecordInfoListList() {
        return this.recordInfoList_;
    }

    public SoundRecord$RecordInfoOrBuilder getRecordInfoListOrBuilder(int i) {
        return this.recordInfoList_.get(i);
    }

    public List<? extends SoundRecord$RecordInfoOrBuilder> getRecordInfoListOrBuilderList() {
        return this.recordInfoList_;
    }

    @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordListResponseOrBuilder
    public long getTimeStamp() {
        return this.timeStamp_;
    }

    @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordListResponseOrBuilder
    public int getTotalSize() {
        return this.totalSize_;
    }

    public static Builder newBuilder(SoundRecord$RecordListResponse soundRecord$RecordListResponse) {
        return DEFAULT_INSTANCE.createBuilder(soundRecord$RecordListResponse);
    }

    public static SoundRecord$RecordListResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SoundRecord$RecordListResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SoundRecord$RecordListResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static SoundRecord$RecordListResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRecordInfoList(int i, SoundRecord$RecordInfo soundRecord$RecordInfo) {
        soundRecord$RecordInfo.getClass();
        ensureRecordInfoListIsMutable();
        this.recordInfoList_.add(i, soundRecord$RecordInfo);
    }

    public static SoundRecord$RecordListResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static SoundRecord$RecordListResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static SoundRecord$RecordListResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static SoundRecord$RecordListResponse parseFrom(InputStream inputStream) throws IOException {
        return (SoundRecord$RecordListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SoundRecord$RecordListResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SoundRecord$RecordListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SoundRecord$RecordListResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (SoundRecord$RecordListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static SoundRecord$RecordListResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SoundRecord$RecordListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
