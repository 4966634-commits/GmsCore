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
public final class SoundRecord$RecordCheckRequest extends GeneratedMessageLite<SoundRecord$RecordCheckRequest, Builder> implements SoundRecord$RecordCheckRequestOrBuilder {
    private static final SoundRecord$RecordCheckRequest DEFAULT_INSTANCE;
    public static final int FILE_ID_FIELD_NUMBER = 2;
    public static final int FILE_NAME_FIELD_NUMBER = 1;
    private static volatile Parser<SoundRecord$RecordCheckRequest> PARSER;
    private long fileId_;
    private String fileName_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<SoundRecord$RecordCheckRequest, Builder> implements SoundRecord$RecordCheckRequestOrBuilder {
        public Builder clearFileId() {
            copyOnWrite();
            ((SoundRecord$RecordCheckRequest) this.instance).clearFileId();
            return this;
        }

        public Builder clearFileName() {
            copyOnWrite();
            ((SoundRecord$RecordCheckRequest) this.instance).clearFileName();
            return this;
        }

        @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordCheckRequestOrBuilder
        public long getFileId() {
            return ((SoundRecord$RecordCheckRequest) this.instance).getFileId();
        }

        @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordCheckRequestOrBuilder
        public String getFileName() {
            return ((SoundRecord$RecordCheckRequest) this.instance).getFileName();
        }

        @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordCheckRequestOrBuilder
        public ByteString getFileNameBytes() {
            return ((SoundRecord$RecordCheckRequest) this.instance).getFileNameBytes();
        }

        public Builder setFileId(long j) {
            copyOnWrite();
            ((SoundRecord$RecordCheckRequest) this.instance).setFileId(j);
            return this;
        }

        public Builder setFileName(String str) {
            copyOnWrite();
            ((SoundRecord$RecordCheckRequest) this.instance).setFileName(str);
            return this;
        }

        public Builder setFileNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((SoundRecord$RecordCheckRequest) this.instance).setFileNameBytes(byteString);
            return this;
        }

        private Builder() {
            super(SoundRecord$RecordCheckRequest.DEFAULT_INSTANCE);
        }
    }

    static {
        SoundRecord$RecordCheckRequest soundRecord$RecordCheckRequest = new SoundRecord$RecordCheckRequest();
        DEFAULT_INSTANCE = soundRecord$RecordCheckRequest;
        GeneratedMessageLite.registerDefaultInstance(SoundRecord$RecordCheckRequest.class, soundRecord$RecordCheckRequest);
    }

    private SoundRecord$RecordCheckRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFileId() {
        this.fileId_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFileName() {
        this.fileName_ = getDefaultInstance().getFileName();
    }

    public static SoundRecord$RecordCheckRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static SoundRecord$RecordCheckRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SoundRecord$RecordCheckRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SoundRecord$RecordCheckRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordCheckRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<SoundRecord$RecordCheckRequest> parser() {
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
                return new SoundRecord$RecordCheckRequest();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0003", new Object[]{"fileName_", "fileId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SoundRecord$RecordCheckRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (SoundRecord$RecordCheckRequest.class) {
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

    @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordCheckRequestOrBuilder
    public long getFileId() {
        return this.fileId_;
    }

    @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordCheckRequestOrBuilder
    public String getFileName() {
        return this.fileName_;
    }

    @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordCheckRequestOrBuilder
    public ByteString getFileNameBytes() {
        return ByteString.copyFromUtf8(this.fileName_);
    }

    public static Builder newBuilder(SoundRecord$RecordCheckRequest soundRecord$RecordCheckRequest) {
        return DEFAULT_INSTANCE.createBuilder(soundRecord$RecordCheckRequest);
    }

    public static SoundRecord$RecordCheckRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SoundRecord$RecordCheckRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SoundRecord$RecordCheckRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordCheckRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static SoundRecord$RecordCheckRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordCheckRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static SoundRecord$RecordCheckRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordCheckRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static SoundRecord$RecordCheckRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordCheckRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static SoundRecord$RecordCheckRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordCheckRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static SoundRecord$RecordCheckRequest parseFrom(InputStream inputStream) throws IOException {
        return (SoundRecord$RecordCheckRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SoundRecord$RecordCheckRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SoundRecord$RecordCheckRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SoundRecord$RecordCheckRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (SoundRecord$RecordCheckRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static SoundRecord$RecordCheckRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SoundRecord$RecordCheckRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
