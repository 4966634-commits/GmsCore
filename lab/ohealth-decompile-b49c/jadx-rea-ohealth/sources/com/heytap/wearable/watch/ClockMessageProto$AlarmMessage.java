package com.heytap.wearable.watch;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.ma3;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class ClockMessageProto$AlarmMessage extends GeneratedMessageLite<ClockMessageProto$AlarmMessage, Builder> implements ClockMessageProto$AlarmMessageOrBuilder {
    public static final int ALARMID_FIELD_NUMBER = 1;
    public static final int ALARM_LATER_ENABLE_FIELD_NUMBER = 5;
    public static final int ALARM_NAME_FIELD_NUMBER = 3;
    public static final int ALARM_STATUS_FIELD_NUMBER = 2;
    public static final int ALARM_TIME_FIELD_NUMBER = 4;
    private static final ClockMessageProto$AlarmMessage DEFAULT_INSTANCE;
    private static volatile Parser<ClockMessageProto$AlarmMessage> PARSER;
    private int alarmId_;
    private int alarmLaterEnable_;
    private String alarmName_ = "";
    private int alarmStatus_;
    private long alarmTime_;

    public static final class Builder extends GeneratedMessageLite.Builder<ClockMessageProto$AlarmMessage, Builder> implements ClockMessageProto$AlarmMessageOrBuilder {
        public Builder clearAlarmId() {
            copyOnWrite();
            ((ClockMessageProto$AlarmMessage) this.instance).clearAlarmId();
            return this;
        }

        public Builder clearAlarmLaterEnable() {
            copyOnWrite();
            ((ClockMessageProto$AlarmMessage) this.instance).clearAlarmLaterEnable();
            return this;
        }

        public Builder clearAlarmName() {
            copyOnWrite();
            ((ClockMessageProto$AlarmMessage) this.instance).clearAlarmName();
            return this;
        }

        public Builder clearAlarmStatus() {
            copyOnWrite();
            ((ClockMessageProto$AlarmMessage) this.instance).clearAlarmStatus();
            return this;
        }

        public Builder clearAlarmTime() {
            copyOnWrite();
            ((ClockMessageProto$AlarmMessage) this.instance).clearAlarmTime();
            return this;
        }

        @Override // com.heytap.wearable.watch.ClockMessageProto$AlarmMessageOrBuilder
        public int getAlarmId() {
            return ((ClockMessageProto$AlarmMessage) this.instance).getAlarmId();
        }

        @Override // com.heytap.wearable.watch.ClockMessageProto$AlarmMessageOrBuilder
        public int getAlarmLaterEnable() {
            return ((ClockMessageProto$AlarmMessage) this.instance).getAlarmLaterEnable();
        }

        @Override // com.heytap.wearable.watch.ClockMessageProto$AlarmMessageOrBuilder
        public String getAlarmName() {
            return ((ClockMessageProto$AlarmMessage) this.instance).getAlarmName();
        }

        @Override // com.heytap.wearable.watch.ClockMessageProto$AlarmMessageOrBuilder
        public ByteString getAlarmNameBytes() {
            return ((ClockMessageProto$AlarmMessage) this.instance).getAlarmNameBytes();
        }

        @Override // com.heytap.wearable.watch.ClockMessageProto$AlarmMessageOrBuilder
        public int getAlarmStatus() {
            return ((ClockMessageProto$AlarmMessage) this.instance).getAlarmStatus();
        }

        @Override // com.heytap.wearable.watch.ClockMessageProto$AlarmMessageOrBuilder
        public long getAlarmTime() {
            return ((ClockMessageProto$AlarmMessage) this.instance).getAlarmTime();
        }

        public Builder setAlarmId(int i) {
            copyOnWrite();
            ((ClockMessageProto$AlarmMessage) this.instance).setAlarmId(i);
            return this;
        }

        public Builder setAlarmLaterEnable(int i) {
            copyOnWrite();
            ((ClockMessageProto$AlarmMessage) this.instance).setAlarmLaterEnable(i);
            return this;
        }

        public Builder setAlarmName(String str) {
            copyOnWrite();
            ((ClockMessageProto$AlarmMessage) this.instance).setAlarmName(str);
            return this;
        }

        public Builder setAlarmNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((ClockMessageProto$AlarmMessage) this.instance).setAlarmNameBytes(byteString);
            return this;
        }

        public Builder setAlarmStatus(int i) {
            copyOnWrite();
            ((ClockMessageProto$AlarmMessage) this.instance).setAlarmStatus(i);
            return this;
        }

        public Builder setAlarmTime(long j) {
            copyOnWrite();
            ((ClockMessageProto$AlarmMessage) this.instance).setAlarmTime(j);
            return this;
        }

        private Builder() {
            super(ClockMessageProto$AlarmMessage.DEFAULT_INSTANCE);
        }
    }

    static {
        ClockMessageProto$AlarmMessage clockMessageProto$AlarmMessage = new ClockMessageProto$AlarmMessage();
        DEFAULT_INSTANCE = clockMessageProto$AlarmMessage;
        GeneratedMessageLite.registerDefaultInstance(ClockMessageProto$AlarmMessage.class, clockMessageProto$AlarmMessage);
    }

    private ClockMessageProto$AlarmMessage() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAlarmId() {
        this.alarmId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAlarmLaterEnable() {
        this.alarmLaterEnable_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAlarmName() {
        this.alarmName_ = getDefaultInstance().getAlarmName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAlarmStatus() {
        this.alarmStatus_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAlarmTime() {
        this.alarmTime_ = 0L;
    }

    public static ClockMessageProto$AlarmMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static ClockMessageProto$AlarmMessage parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ClockMessageProto$AlarmMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ClockMessageProto$AlarmMessage parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ClockMessageProto$AlarmMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ClockMessageProto$AlarmMessage> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlarmId(int i) {
        this.alarmId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlarmLaterEnable(int i) {
        this.alarmLaterEnable_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlarmName(String str) {
        str.getClass();
        this.alarmName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlarmNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.alarmName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlarmStatus(int i) {
        this.alarmStatus_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlarmTime(long j) {
        this.alarmTime_ = j;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = ma3.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new ClockMessageProto$AlarmMessage();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003Ȉ\u0004\u0002\u0005\u0004", new Object[]{"alarmId_", "alarmStatus_", "alarmName_", "alarmTime_", "alarmLaterEnable_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ClockMessageProto$AlarmMessage> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ClockMessageProto$AlarmMessage.class) {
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

    @Override // com.heytap.wearable.watch.ClockMessageProto$AlarmMessageOrBuilder
    public int getAlarmId() {
        return this.alarmId_;
    }

    @Override // com.heytap.wearable.watch.ClockMessageProto$AlarmMessageOrBuilder
    public int getAlarmLaterEnable() {
        return this.alarmLaterEnable_;
    }

    @Override // com.heytap.wearable.watch.ClockMessageProto$AlarmMessageOrBuilder
    public String getAlarmName() {
        return this.alarmName_;
    }

    @Override // com.heytap.wearable.watch.ClockMessageProto$AlarmMessageOrBuilder
    public ByteString getAlarmNameBytes() {
        return ByteString.copyFromUtf8(this.alarmName_);
    }

    @Override // com.heytap.wearable.watch.ClockMessageProto$AlarmMessageOrBuilder
    public int getAlarmStatus() {
        return this.alarmStatus_;
    }

    @Override // com.heytap.wearable.watch.ClockMessageProto$AlarmMessageOrBuilder
    public long getAlarmTime() {
        return this.alarmTime_;
    }

    public static Builder newBuilder(ClockMessageProto$AlarmMessage clockMessageProto$AlarmMessage) {
        return DEFAULT_INSTANCE.createBuilder(clockMessageProto$AlarmMessage);
    }

    public static ClockMessageProto$AlarmMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClockMessageProto$AlarmMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ClockMessageProto$AlarmMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClockMessageProto$AlarmMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ClockMessageProto$AlarmMessage parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ClockMessageProto$AlarmMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ClockMessageProto$AlarmMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClockMessageProto$AlarmMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ClockMessageProto$AlarmMessage parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ClockMessageProto$AlarmMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ClockMessageProto$AlarmMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClockMessageProto$AlarmMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ClockMessageProto$AlarmMessage parseFrom(InputStream inputStream) throws IOException {
        return (ClockMessageProto$AlarmMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ClockMessageProto$AlarmMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClockMessageProto$AlarmMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ClockMessageProto$AlarmMessage parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ClockMessageProto$AlarmMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ClockMessageProto$AlarmMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClockMessageProto$AlarmMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
