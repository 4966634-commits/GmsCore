package com.heytap.wearable.soundrecord.bean;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordInfo;
import com.oplus.aiunit.vision.wtj;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class SoundRecord$RecordWatchSyncRequest extends GeneratedMessageLite<SoundRecord$RecordWatchSyncRequest, Builder> implements SoundRecord$RecordWatchSyncRequestOrBuilder {
    private static final SoundRecord$RecordWatchSyncRequest DEFAULT_INSTANCE;
    public static final int INFO_FIELD_NUMBER = 1;
    private static volatile Parser<SoundRecord$RecordWatchSyncRequest> PARSER;
    private int bitField0_;
    private SoundRecord$RecordInfo info_;

    public static final class Builder extends GeneratedMessageLite.Builder<SoundRecord$RecordWatchSyncRequest, Builder> implements SoundRecord$RecordWatchSyncRequestOrBuilder {
        public Builder clearInfo() {
            copyOnWrite();
            ((SoundRecord$RecordWatchSyncRequest) this.instance).clearInfo();
            return this;
        }

        @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordWatchSyncRequestOrBuilder
        public SoundRecord$RecordInfo getInfo() {
            return ((SoundRecord$RecordWatchSyncRequest) this.instance).getInfo();
        }

        @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordWatchSyncRequestOrBuilder
        public boolean hasInfo() {
            return ((SoundRecord$RecordWatchSyncRequest) this.instance).hasInfo();
        }

        public Builder mergeInfo(SoundRecord$RecordInfo soundRecord$RecordInfo) {
            copyOnWrite();
            ((SoundRecord$RecordWatchSyncRequest) this.instance).mergeInfo(soundRecord$RecordInfo);
            return this;
        }

        public Builder setInfo(SoundRecord$RecordInfo soundRecord$RecordInfo) {
            copyOnWrite();
            ((SoundRecord$RecordWatchSyncRequest) this.instance).setInfo(soundRecord$RecordInfo);
            return this;
        }

        private Builder() {
            super(SoundRecord$RecordWatchSyncRequest.DEFAULT_INSTANCE);
        }

        public Builder setInfo(SoundRecord$RecordInfo.Builder builder) {
            copyOnWrite();
            ((SoundRecord$RecordWatchSyncRequest) this.instance).setInfo(builder.build());
            return this;
        }
    }

    static {
        SoundRecord$RecordWatchSyncRequest soundRecord$RecordWatchSyncRequest = new SoundRecord$RecordWatchSyncRequest();
        DEFAULT_INSTANCE = soundRecord$RecordWatchSyncRequest;
        GeneratedMessageLite.registerDefaultInstance(SoundRecord$RecordWatchSyncRequest.class, soundRecord$RecordWatchSyncRequest);
    }

    private SoundRecord$RecordWatchSyncRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearInfo() {
        this.info_ = null;
        this.bitField0_ &= -2;
    }

    public static SoundRecord$RecordWatchSyncRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeInfo(SoundRecord$RecordInfo soundRecord$RecordInfo) {
        soundRecord$RecordInfo.getClass();
        SoundRecord$RecordInfo soundRecord$RecordInfo2 = this.info_;
        if (soundRecord$RecordInfo2 == null || soundRecord$RecordInfo2 == SoundRecord$RecordInfo.getDefaultInstance()) {
            this.info_ = soundRecord$RecordInfo;
        } else {
            this.info_ = SoundRecord$RecordInfo.newBuilder(this.info_).mergeFrom((SoundRecord$RecordInfo.Builder) soundRecord$RecordInfo).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static SoundRecord$RecordWatchSyncRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SoundRecord$RecordWatchSyncRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SoundRecord$RecordWatchSyncRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordWatchSyncRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<SoundRecord$RecordWatchSyncRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInfo(SoundRecord$RecordInfo soundRecord$RecordInfo) {
        soundRecord$RecordInfo.getClass();
        this.info_ = soundRecord$RecordInfo;
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = wtj.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new SoundRecord$RecordWatchSyncRequest();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "info_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SoundRecord$RecordWatchSyncRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (SoundRecord$RecordWatchSyncRequest.class) {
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

    @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordWatchSyncRequestOrBuilder
    public SoundRecord$RecordInfo getInfo() {
        SoundRecord$RecordInfo soundRecord$RecordInfo = this.info_;
        return soundRecord$RecordInfo == null ? SoundRecord$RecordInfo.getDefaultInstance() : soundRecord$RecordInfo;
    }

    @Override // com.heytap.wearable.soundrecord.bean.SoundRecord$RecordWatchSyncRequestOrBuilder
    public boolean hasInfo() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(SoundRecord$RecordWatchSyncRequest soundRecord$RecordWatchSyncRequest) {
        return DEFAULT_INSTANCE.createBuilder(soundRecord$RecordWatchSyncRequest);
    }

    public static SoundRecord$RecordWatchSyncRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SoundRecord$RecordWatchSyncRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SoundRecord$RecordWatchSyncRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordWatchSyncRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static SoundRecord$RecordWatchSyncRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordWatchSyncRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static SoundRecord$RecordWatchSyncRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordWatchSyncRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static SoundRecord$RecordWatchSyncRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordWatchSyncRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static SoundRecord$RecordWatchSyncRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SoundRecord$RecordWatchSyncRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static SoundRecord$RecordWatchSyncRequest parseFrom(InputStream inputStream) throws IOException {
        return (SoundRecord$RecordWatchSyncRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SoundRecord$RecordWatchSyncRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SoundRecord$RecordWatchSyncRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SoundRecord$RecordWatchSyncRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (SoundRecord$RecordWatchSyncRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static SoundRecord$RecordWatchSyncRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SoundRecord$RecordWatchSyncRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
