package com.heytap.wearable.soundrecord.bean;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.wtj;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class SoundRecord$RecordDeleteRequest extends GeneratedMessageLite<SoundRecord$RecordDeleteRequest, Builder> implements SoundRecord$RecordDeleteRequestOrBuilder {
    private static final SoundRecord$RecordDeleteRequest DEFAULT_INSTANCE;
    public static final int FILE_ID_FIELD_NUMBER = 2;
    public static final int FILE_NAME_FIELD_NUMBER = 1;
    private static volatile Parser<SoundRecord$RecordDeleteRequest> PARSER;
    private long fileId_;
    private String fileName_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<SoundRecord$RecordDeleteRequest, Builder> implements SoundRecord$RecordDeleteRequestOrBuilder {
        public Builder clearFileId() {
            copyOnWrite();
            ((SoundRecord$RecordDeleteRequest) this.instance).clearFileId();
            return this;
        }

        public Builder clearFileName() {
            copyOnWrite();
            ((SoundRecord$RecordDeleteRequest) this.instance).clearFileName();
            return this;
        }

        @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordDeleteRequestOrBuilder
        public long getFileId() {
            return ((SoundRecord$RecordDeleteRequest) this.instance).getFileId();
        }

        @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordDeleteRequestOrBuilder
        public String getFileName() {
            return ((SoundRecord$RecordDeleteRequest) this.instance).getFileName();
        }

        @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordDeleteRequestOrBuilder
        public ByteString getFileNameBytes() {
            return ((SoundRecord$RecordDeleteRequest) this.instance).getFileNameBytes();
        }

        public Builder setFileId(long j) {
            copyOnWrite();
            ((SoundRecord$RecordDeleteRequest) this.instance).setFileId(j);
            return this;
        }

        public Builder setFileName(String str) {
            copyOnWrite();
            ((SoundRecord$RecordDeleteRequest) this.instance).setFileName(str);
            return this;
        }

        public Builder setFileNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((SoundRecord$RecordDeleteRequest) this.instance).setFileNameBytes(byteString);
            return this;
        }

        private Builder() {
            super(SoundRecord$RecordDeleteRequest.DEFAULT_INSTANCE);
        }
    }

    static {
        SoundRecord$RecordDeleteRequest soundRecord$RecordDeleteRequest = new SoundRecord$RecordDeleteRequest();
        DEFAULT_INSTANCE = soundRecord$RecordDeleteRequest;
        GeneratedMessageLite.registerDefaultInstance(SoundRecord$RecordDeleteRequest.class, soundRecord$RecordDeleteRequest);
    }

    private SoundRecord$RecordDeleteRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFileId() {
        this.fileId_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFileName() {
        this.fileName_ = getDefaultInstance().getFileName();
    }

    public static SoundRecord$RecordDeleteRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static SoundRecord$RecordDeleteRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SoundRecord$RecordDeleteRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SoundRecord$RecordDeleteRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordDeleteRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<SoundRecord$RecordDeleteRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileId(long j) {
        this.fileId_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileName(String str) {
        str.getClass();
        this.fileName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.fileName_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = wtj.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new SoundRecord$RecordDeleteRequest();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0003", new Object[]{"fileName_", "fileId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SoundRecord$RecordDeleteRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (SoundRecord$RecordDeleteRequest.class) {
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

    @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordDeleteRequestOrBuilder
    public long getFileId() {
        return this.fileId_;
    }

    @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordDeleteRequestOrBuilder
    public String getFileName() {
        return this.fileName_;
    }

    @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordDeleteRequestOrBuilder
    public ByteString getFileNameBytes() {
        return ByteString.copyFromUtf8(this.fileName_);
    }

    public static Builder newBuilder(SoundRecord$RecordDeleteRequest soundRecord$RecordDeleteRequest) {
        return DEFAULT_INSTANCE.createBuilder(soundRecord$RecordDeleteRequest);
    }

    public static SoundRecord$RecordDeleteRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SoundRecord$RecordDeleteRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SoundRecord$RecordDeleteRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordDeleteRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static SoundRecord$RecordDeleteRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordDeleteRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static SoundRecord$RecordDeleteRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordDeleteRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static SoundRecord$RecordDeleteRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordDeleteRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static SoundRecord$RecordDeleteRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordDeleteRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static SoundRecord$RecordDeleteRequest parseFrom(InputStream inputStream) throws IOException {
        return (SoundRecord$RecordDeleteRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SoundRecord$RecordDeleteRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SoundRecord$RecordDeleteRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SoundRecord$RecordDeleteRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (SoundRecord$RecordDeleteRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static SoundRecord$RecordDeleteRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SoundRecord$RecordDeleteRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
