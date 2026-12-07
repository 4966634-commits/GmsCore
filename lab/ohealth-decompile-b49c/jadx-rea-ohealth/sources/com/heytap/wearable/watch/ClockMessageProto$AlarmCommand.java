package com.heytap.wearable.watch;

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
public final class ClockMessageProto$AlarmCommand extends GeneratedMessageLite<ClockMessageProto$AlarmCommand, Builder> implements ClockMessageProto$AlarmCommandOrBuilder {
    public static final int ALARM_ID_FIELD_NUMBER = 1;
    public static final int ALARM_OPERATION_FIELD_NUMBER = 2;
    private static final ClockMessageProto$AlarmCommand DEFAULT_INSTANCE;
    private static volatile Parser<ClockMessageProto$AlarmCommand> PARSER;
    private int alarmId_;
    private int alarmOperation_;

    public static final class Builder extends GeneratedMessageLite.Builder<ClockMessageProto$AlarmCommand, Builder> implements ClockMessageProto$AlarmCommandOrBuilder {
        public Builder clearAlarmId() {
            copyOnWrite();
            ((ClockMessageProto$AlarmCommand) this.instance).clearAlarmId();
            return this;
        }

        public Builder clearAlarmOperation() {
            copyOnWrite();
            ((ClockMessageProto$AlarmCommand) this.instance).clearAlarmOperation();
            return this;
        }

        @Override // com.heytap.wearable.watch.ClockMessageProto$AlarmCommandOrBuilder
        public int getAlarmId() {
            return ((ClockMessageProto$AlarmCommand) this.instance).getAlarmId();
        }

        @Override // com.heytap.wearable.watch.ClockMessageProto$AlarmCommandOrBuilder
        public ClockMessageProto$Operation getAlarmOperation() {
            return ((ClockMessageProto$AlarmCommand) this.instance).getAlarmOperation();
        }

        @Override // com.heytap.wearable.watch.ClockMessageProto$AlarmCommandOrBuilder
        public int getAlarmOperationValue() {
            return ((ClockMessageProto$AlarmCommand) this.instance).getAlarmOperationValue();
        }

        public Builder setAlarmId(int i) {
            copyOnWrite();
            ((ClockMessageProto$AlarmCommand) this.instance).setAlarmId(i);
            return this;
        }

        public Builder setAlarmOperation(ClockMessageProto$Operation clockMessageProto$Operation) {
            copyOnWrite();
            ((ClockMessageProto$AlarmCommand) this.instance).setAlarmOperation(clockMessageProto$Operation);
            return this;
        }

        public Builder setAlarmOperationValue(int i) {
            copyOnWrite();
            ((ClockMessageProto$AlarmCommand) this.instance).setAlarmOperationValue(i);
            return this;
        }

        private Builder() {
            super(ClockMessageProto$AlarmCommand.DEFAULT_INSTANCE);
        }
    }

    static {
        ClockMessageProto$AlarmCommand clockMessageProto$AlarmCommand = new ClockMessageProto$AlarmCommand();
        DEFAULT_INSTANCE = clockMessageProto$AlarmCommand;
        GeneratedMessageLite.registerDefaultInstance(ClockMessageProto$AlarmCommand.class, clockMessageProto$AlarmCommand);
    }

    private ClockMessageProto$AlarmCommand() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAlarmId() {
        this.alarmId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAlarmOperation() {
        this.alarmOperation_ = 0;
    }

    public static ClockMessageProto$AlarmCommand getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static ClockMessageProto$AlarmCommand parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ClockMessageProto$AlarmCommand) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ClockMessageProto$AlarmCommand parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ClockMessageProto$AlarmCommand) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ClockMessageProto$AlarmCommand> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlarmId(int i) {
        this.alarmId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlarmOperation(ClockMessageProto$Operation clockMessageProto$Operation) {
        this.alarmOperation_ = clockMessageProto$Operation.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlarmOperationValue(int i) {
        this.alarmOperation_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = ma3.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new ClockMessageProto$AlarmCommand();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\f", new Object[]{"alarmId_", "alarmOperation_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ClockMessageProto$AlarmCommand> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ClockMessageProto$AlarmCommand.class) {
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

    @Override // com.heytap.wearable.watch.ClockMessageProto$AlarmCommandOrBuilder
    public int getAlarmId() {
        return this.alarmId_;
    }

    @Override // com.heytap.wearable.watch.ClockMessageProto$AlarmCommandOrBuilder
    public ClockMessageProto$Operation getAlarmOperation() {
        ClockMessageProto$Operation clockMessageProto$OperationForNumber = ClockMessageProto$Operation.forNumber(this.alarmOperation_);
        return clockMessageProto$OperationForNumber == null ? ClockMessageProto$Operation.UNRECOGNIZED : clockMessageProto$OperationForNumber;
    }

    @Override // com.heytap.wearable.watch.ClockMessageProto$AlarmCommandOrBuilder
    public int getAlarmOperationValue() {
        return this.alarmOperation_;
    }

    public static Builder newBuilder(ClockMessageProto$AlarmCommand clockMessageProto$AlarmCommand) {
        return DEFAULT_INSTANCE.createBuilder(clockMessageProto$AlarmCommand);
    }

    public static ClockMessageProto$AlarmCommand parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClockMessageProto$AlarmCommand) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ClockMessageProto$AlarmCommand parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClockMessageProto$AlarmCommand) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ClockMessageProto$AlarmCommand parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ClockMessageProto$AlarmCommand) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ClockMessageProto$AlarmCommand parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClockMessageProto$AlarmCommand) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ClockMessageProto$AlarmCommand parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ClockMessageProto$AlarmCommand) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ClockMessageProto$AlarmCommand parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClockMessageProto$AlarmCommand) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ClockMessageProto$AlarmCommand parseFrom(InputStream inputStream) throws IOException {
        return (ClockMessageProto$AlarmCommand) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ClockMessageProto$AlarmCommand parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClockMessageProto$AlarmCommand) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ClockMessageProto$AlarmCommand parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ClockMessageProto$AlarmCommand) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ClockMessageProto$AlarmCommand parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClockMessageProto$AlarmCommand) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
