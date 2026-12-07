package com.heytap.health.protocol.dm;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.hq4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class DMProto$AodSetting extends GeneratedMessageLite<DMProto$AodSetting, Builder> implements DMProto$AodSettingOrBuilder {
    public static final int AOD_ENABLE_FIELD_NUMBER = 1;
    private static final DMProto$AodSetting DEFAULT_INSTANCE;
    public static final int END_TIME_FIELD_NUMBER = 4;
    private static volatile Parser<DMProto$AodSetting> PARSER = null;
    public static final int START_TIME_FIELD_NUMBER = 3;
    public static final int TIME_RANGE_ENABLE_FIELD_NUMBER = 2;
    private boolean aodEnable_;
    private int endTime_;
    private int startTime_;
    private boolean timeRangeEnable_;

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$AodSetting, Builder> implements DMProto$AodSettingOrBuilder {
        public Builder clearAodEnable() {
            copyOnWrite();
            ((DMProto$AodSetting) this.instance).clearAodEnable();
            return this;
        }

        public Builder clearEndTime() {
            copyOnWrite();
            ((DMProto$AodSetting) this.instance).clearEndTime();
            return this;
        }

        public Builder clearStartTime() {
            copyOnWrite();
            ((DMProto$AodSetting) this.instance).clearStartTime();
            return this;
        }

        public Builder clearTimeRangeEnable() {
            copyOnWrite();
            ((DMProto$AodSetting) this.instance).clearTimeRangeEnable();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$AodSettingOrBuilder
        public boolean getAodEnable() {
            return ((DMProto$AodSetting) this.instance).getAodEnable();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$AodSettingOrBuilder
        public int getEndTime() {
            return ((DMProto$AodSetting) this.instance).getEndTime();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$AodSettingOrBuilder
        public int getStartTime() {
            return ((DMProto$AodSetting) this.instance).getStartTime();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$AodSettingOrBuilder
        public boolean getTimeRangeEnable() {
            return ((DMProto$AodSetting) this.instance).getTimeRangeEnable();
        }

        public Builder setAodEnable(boolean z) {
            copyOnWrite();
            ((DMProto$AodSetting) this.instance).setAodEnable(z);
            return this;
        }

        public Builder setEndTime(int i) {
            copyOnWrite();
            ((DMProto$AodSetting) this.instance).setEndTime(i);
            return this;
        }

        public Builder setStartTime(int i) {
            copyOnWrite();
            ((DMProto$AodSetting) this.instance).setStartTime(i);
            return this;
        }

        public Builder setTimeRangeEnable(boolean z) {
            copyOnWrite();
            ((DMProto$AodSetting) this.instance).setTimeRangeEnable(z);
            return this;
        }

        private Builder() {
            super(DMProto$AodSetting.DEFAULT_INSTANCE);
        }
    }

    static {
        DMProto$AodSetting dMProto$AodSetting = new DMProto$AodSetting();
        DEFAULT_INSTANCE = dMProto$AodSetting;
        GeneratedMessageLite.registerDefaultInstance(DMProto$AodSetting.class, dMProto$AodSetting);
    }

    private DMProto$AodSetting() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAodEnable() {
        this.aodEnable_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEndTime() {
        this.endTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartTime() {
        this.startTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimeRangeEnable() {
        this.timeRangeEnable_ = false;
    }

    public static DMProto$AodSetting getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$AodSetting parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$AodSetting) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$AodSetting parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$AodSetting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$AodSetting> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAodEnable(boolean z) {
        this.aodEnable_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndTime(int i) {
        this.endTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartTime(int i) {
        this.startTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimeRangeEnable(boolean z) {
        this.timeRangeEnable_ = z;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$AodSetting();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\u0004\u0004\u0004", new Object[]{"aodEnable_", "timeRangeEnable_", "startTime_", "endTime_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$AodSetting> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$AodSetting.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$AodSettingOrBuilder
    public boolean getAodEnable() {
        return this.aodEnable_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$AodSettingOrBuilder
    public int getEndTime() {
        return this.endTime_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$AodSettingOrBuilder
    public int getStartTime() {
        return this.startTime_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$AodSettingOrBuilder
    public boolean getTimeRangeEnable() {
        return this.timeRangeEnable_;
    }

    public static Builder newBuilder(DMProto$AodSetting dMProto$AodSetting) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$AodSetting);
    }

    public static DMProto$AodSetting parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$AodSetting) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$AodSetting parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$AodSetting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$AodSetting parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$AodSetting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMProto$AodSetting parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$AodSetting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$AodSetting parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$AodSetting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$AodSetting parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$AodSetting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$AodSetting parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$AodSetting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$AodSetting parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$AodSetting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$AodSetting parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$AodSetting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$AodSetting parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$AodSetting) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
