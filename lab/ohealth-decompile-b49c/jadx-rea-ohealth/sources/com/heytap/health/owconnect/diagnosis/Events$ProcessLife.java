package com.heytap.health.owconnect.diagnosis;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.x07;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class Events$ProcessLife extends GeneratedMessageLite<Events$ProcessLife, Builder> implements Events$ProcessLifeOrBuilder {
    private static final Events$ProcessLife DEFAULT_INSTANCE;
    public static final int MSG_FIELD_NUMBER = 4;
    private static volatile Parser<Events$ProcessLife> PARSER = null;
    public static final int PID_FIELD_NUMBER = 3;
    public static final int START_FIELD_NUMBER = 2;
    public static final int TIME_FIELD_NUMBER = 1;
    private String msg_ = "";
    private int pid_;
    private boolean start_;
    private long time_;

    public static final class Builder extends GeneratedMessageLite.Builder<Events$ProcessLife, Builder> implements Events$ProcessLifeOrBuilder {
        public Builder clearMsg() {
            copyOnWrite();
            ((Events$ProcessLife) this.instance).clearMsg();
            return this;
        }

        public Builder clearPid() {
            copyOnWrite();
            ((Events$ProcessLife) this.instance).clearPid();
            return this;
        }

        public Builder clearStart() {
            copyOnWrite();
            ((Events$ProcessLife) this.instance).clearStart();
            return this;
        }

        public Builder clearTime() {
            copyOnWrite();
            ((Events$ProcessLife) this.instance).clearTime();
            return this;
        }

        @Override // com.heytap.health.owconnect.diagnosis.Events$ProcessLifeOrBuilder
        public String getMsg() {
            return ((Events$ProcessLife) this.instance).getMsg();
        }

        @Override // com.heytap.health.owconnect.diagnosis.Events$ProcessLifeOrBuilder
        public ByteString getMsgBytes() {
            return ((Events$ProcessLife) this.instance).getMsgBytes();
        }

        @Override // com.heytap.health.owconnect.diagnosis.Events$ProcessLifeOrBuilder
        public int getPid() {
            return ((Events$ProcessLife) this.instance).getPid();
        }

        @Override // com.heytap.health.owconnect.diagnosis.Events$ProcessLifeOrBuilder
        public boolean getStart() {
            return ((Events$ProcessLife) this.instance).getStart();
        }

        @Override // com.heytap.health.owconnect.diagnosis.Events$ProcessLifeOrBuilder
        public long getTime() {
            return ((Events$ProcessLife) this.instance).getTime();
        }

        public Builder setMsg(String str) {
            copyOnWrite();
            ((Events$ProcessLife) this.instance).setMsg(str);
            return this;
        }

        public Builder setMsgBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((Events$ProcessLife) this.instance).setMsgBytes(byteString);
            return this;
        }

        public Builder setPid(int i) {
            copyOnWrite();
            ((Events$ProcessLife) this.instance).setPid(i);
            return this;
        }

        public Builder setStart(boolean z) {
            copyOnWrite();
            ((Events$ProcessLife) this.instance).setStart(z);
            return this;
        }

        public Builder setTime(long j) {
            copyOnWrite();
            ((Events$ProcessLife) this.instance).setTime(j);
            return this;
        }

        private Builder() {
            super(Events$ProcessLife.DEFAULT_INSTANCE);
        }
    }

    static {
        Events$ProcessLife events$ProcessLife = new Events$ProcessLife();
        DEFAULT_INSTANCE = events$ProcessLife;
        GeneratedMessageLite.registerDefaultInstance(Events$ProcessLife.class, events$ProcessLife);
    }

    private Events$ProcessLife() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMsg() {
        this.msg_ = getDefaultInstance().getMsg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPid() {
        this.pid_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStart() {
        this.start_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTime() {
        this.time_ = 0L;
    }

    public static Events$ProcessLife getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static Events$ProcessLife parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Events$ProcessLife) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Events$ProcessLife parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Events$ProcessLife) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Events$ProcessLife> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMsg(String str) {
        str.getClass();
        this.msg_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMsgBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.msg_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPid(int i) {
        this.pid_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStart(boolean z) {
        this.start_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTime(long j) {
        this.time_ = j;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = x07.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new Events$ProcessLife();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0002\u0002\u0007\u0003\u0004\u0004Ȉ", new Object[]{"time_", "start_", "pid_", "msg_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Events$ProcessLife> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Events$ProcessLife.class) {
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

    @Override // com.heytap.health.owconnect.diagnosis.Events$ProcessLifeOrBuilder
    public String getMsg() {
        return this.msg_;
    }

    @Override // com.heytap.health.owconnect.diagnosis.Events$ProcessLifeOrBuilder
    public ByteString getMsgBytes() {
        return ByteString.copyFromUtf8(this.msg_);
    }

    @Override // com.heytap.health.owconnect.diagnosis.Events$ProcessLifeOrBuilder
    public int getPid() {
        return this.pid_;
    }

    @Override // com.heytap.health.owconnect.diagnosis.Events$ProcessLifeOrBuilder
    public boolean getStart() {
        return this.start_;
    }

    @Override // com.heytap.health.owconnect.diagnosis.Events$ProcessLifeOrBuilder
    public long getTime() {
        return this.time_;
    }

    public static Builder newBuilder(Events$ProcessLife events$ProcessLife) {
        return DEFAULT_INSTANCE.createBuilder(events$ProcessLife);
    }

    public static Events$ProcessLife parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Events$ProcessLife) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Events$ProcessLife parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Events$ProcessLife) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Events$ProcessLife parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Events$ProcessLife) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Events$ProcessLife parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Events$ProcessLife) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Events$ProcessLife parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Events$ProcessLife) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Events$ProcessLife parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Events$ProcessLife) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Events$ProcessLife parseFrom(InputStream inputStream) throws IOException {
        return (Events$ProcessLife) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Events$ProcessLife parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Events$ProcessLife) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Events$ProcessLife parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Events$ProcessLife) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Events$ProcessLife parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Events$ProcessLife) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
