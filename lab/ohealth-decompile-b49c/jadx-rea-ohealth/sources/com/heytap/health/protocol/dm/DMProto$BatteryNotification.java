package com.heytap.health.protocol.dm;

import com.google.protobuf.AbstractMessageLite;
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
public final class DMProto$BatteryNotification extends GeneratedMessageLite<DMProto$BatteryNotification, Builder> implements DMProto$BatteryNotificationOrBuilder {
    public static final int CONTENT_FIELD_NUMBER = 4;
    private static final DMProto$BatteryNotification DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    private static volatile Parser<DMProto$BatteryNotification> PARSER = null;
    public static final int TIMESTAMP_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 3;
    private String content_ = "";
    private int id_;
    private int timestamp_;
    private int type_;

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$BatteryNotification, Builder> implements DMProto$BatteryNotificationOrBuilder {
        public Builder clearContent() {
            copyOnWrite();
            ((DMProto$BatteryNotification) this.instance).clearContent();
            return this;
        }

        public Builder clearId() {
            copyOnWrite();
            ((DMProto$BatteryNotification) this.instance).clearId();
            return this;
        }

        public Builder clearTimestamp() {
            copyOnWrite();
            ((DMProto$BatteryNotification) this.instance).clearTimestamp();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((DMProto$BatteryNotification) this.instance).clearType();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$BatteryNotificationOrBuilder
        public String getContent() {
            return ((DMProto$BatteryNotification) this.instance).getContent();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$BatteryNotificationOrBuilder
        public ByteString getContentBytes() {
            return ((DMProto$BatteryNotification) this.instance).getContentBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$BatteryNotificationOrBuilder
        public int getId() {
            return ((DMProto$BatteryNotification) this.instance).getId();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$BatteryNotificationOrBuilder
        public int getTimestamp() {
            return ((DMProto$BatteryNotification) this.instance).getTimestamp();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$BatteryNotificationOrBuilder
        public int getType() {
            return ((DMProto$BatteryNotification) this.instance).getType();
        }

        public Builder setContent(String str) {
            copyOnWrite();
            ((DMProto$BatteryNotification) this.instance).setContent(str);
            return this;
        }

        public Builder setContentBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$BatteryNotification) this.instance).setContentBytes(byteString);
            return this;
        }

        public Builder setId(int i) {
            copyOnWrite();
            ((DMProto$BatteryNotification) this.instance).setId(i);
            return this;
        }

        public Builder setTimestamp(int i) {
            copyOnWrite();
            ((DMProto$BatteryNotification) this.instance).setTimestamp(i);
            return this;
        }

        public Builder setType(int i) {
            copyOnWrite();
            ((DMProto$BatteryNotification) this.instance).setType(i);
            return this;
        }

        private Builder() {
            super(DMProto$BatteryNotification.DEFAULT_INSTANCE);
        }
    }

    static {
        DMProto$BatteryNotification dMProto$BatteryNotification = new DMProto$BatteryNotification();
        DEFAULT_INSTANCE = dMProto$BatteryNotification;
        GeneratedMessageLite.registerDefaultInstance(DMProto$BatteryNotification.class, dMProto$BatteryNotification);
    }

    private DMProto$BatteryNotification() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearContent() {
        this.content_ = getDefaultInstance().getContent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimestamp() {
        this.timestamp_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    public static DMProto$BatteryNotification getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$BatteryNotification parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$BatteryNotification) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$BatteryNotification parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$BatteryNotification) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$BatteryNotification> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContent(String str) {
        str.getClass();
        this.content_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContentBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.content_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setId(int i) {
        this.id_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimestamp(int i) {
        this.timestamp_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(int i) {
        this.type_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$BatteryNotification();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0002\u000b\u0003\u000b\u0004Ȉ", new Object[]{"id_", "timestamp_", "type_", "content_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$BatteryNotification> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$BatteryNotification.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$BatteryNotificationOrBuilder
    public String getContent() {
        return this.content_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$BatteryNotificationOrBuilder
    public ByteString getContentBytes() {
        return ByteString.copyFromUtf8(this.content_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$BatteryNotificationOrBuilder
    public int getId() {
        return this.id_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$BatteryNotificationOrBuilder
    public int getTimestamp() {
        return this.timestamp_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$BatteryNotificationOrBuilder
    public int getType() {
        return this.type_;
    }

    public static Builder newBuilder(DMProto$BatteryNotification dMProto$BatteryNotification) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$BatteryNotification);
    }

    public static DMProto$BatteryNotification parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$BatteryNotification) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$BatteryNotification parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$BatteryNotification) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$BatteryNotification parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$BatteryNotification) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMProto$BatteryNotification parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$BatteryNotification) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$BatteryNotification parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$BatteryNotification) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$BatteryNotification parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$BatteryNotification) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$BatteryNotification parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$BatteryNotification) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$BatteryNotification parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$BatteryNotification) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$BatteryNotification parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$BatteryNotification) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$BatteryNotification parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$BatteryNotification) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
