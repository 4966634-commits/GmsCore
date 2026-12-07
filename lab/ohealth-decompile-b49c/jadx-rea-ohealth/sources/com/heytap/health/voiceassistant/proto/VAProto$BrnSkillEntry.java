package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.nao;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class VAProto$BrnSkillEntry extends GeneratedMessageLite<VAProto$BrnSkillEntry, Builder> implements VAProto$BrnSkillEntryOrBuilder {
    private static final VAProto$BrnSkillEntry DEFAULT_INSTANCE;
    public static final int DESC_FIELD_NUMBER = 2;
    public static final int ID_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile Parser<VAProto$BrnSkillEntry> PARSER;
    private int id_;
    private String name_ = "";
    private String desc_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<VAProto$BrnSkillEntry, Builder> implements VAProto$BrnSkillEntryOrBuilder {
        public Builder clearDesc() {
            copyOnWrite();
            ((VAProto$BrnSkillEntry) this.instance).clearDesc();
            return this;
        }

        public Builder clearId() {
            copyOnWrite();
            ((VAProto$BrnSkillEntry) this.instance).clearId();
            return this;
        }

        public Builder clearName() {
            copyOnWrite();
            ((VAProto$BrnSkillEntry) this.instance).clearName();
            return this;
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillEntryOrBuilder
        public String getDesc() {
            return ((VAProto$BrnSkillEntry) this.instance).getDesc();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillEntryOrBuilder
        public ByteString getDescBytes() {
            return ((VAProto$BrnSkillEntry) this.instance).getDescBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillEntryOrBuilder
        public int getId() {
            return ((VAProto$BrnSkillEntry) this.instance).getId();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillEntryOrBuilder
        public String getName() {
            return ((VAProto$BrnSkillEntry) this.instance).getName();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillEntryOrBuilder
        public ByteString getNameBytes() {
            return ((VAProto$BrnSkillEntry) this.instance).getNameBytes();
        }

        public Builder setDesc(String str) {
            copyOnWrite();
            ((VAProto$BrnSkillEntry) this.instance).setDesc(str);
            return this;
        }

        public Builder setDescBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnSkillEntry) this.instance).setDescBytes(byteString);
            return this;
        }

        public Builder setId(int i) {
            copyOnWrite();
            ((VAProto$BrnSkillEntry) this.instance).setId(i);
            return this;
        }

        public Builder setName(String str) {
            copyOnWrite();
            ((VAProto$BrnSkillEntry) this.instance).setName(str);
            return this;
        }

        public Builder setNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnSkillEntry) this.instance).setNameBytes(byteString);
            return this;
        }

        private Builder() {
            super(VAProto$BrnSkillEntry.DEFAULT_INSTANCE);
        }
    }

    static {
        VAProto$BrnSkillEntry vAProto$BrnSkillEntry = new VAProto$BrnSkillEntry();
        DEFAULT_INSTANCE = vAProto$BrnSkillEntry;
        GeneratedMessageLite.registerDefaultInstance(VAProto$BrnSkillEntry.class, vAProto$BrnSkillEntry);
    }

    private VAProto$BrnSkillEntry() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDesc() {
        this.desc_ = getDefaultInstance().getDesc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    public static VAProto$BrnSkillEntry getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static VAProto$BrnSkillEntry parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnSkillEntry) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnSkillEntry parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillEntry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<VAProto$BrnSkillEntry> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDesc(String str) {
        str.getClass();
        this.desc_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDescBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.desc_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setId(int i) {
        this.id_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = nao.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new VAProto$BrnSkillEntry();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b", new Object[]{"name_", "desc_", "id_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VAProto$BrnSkillEntry> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (VAProto$BrnSkillEntry.class) {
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

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillEntryOrBuilder
    public String getDesc() {
        return this.desc_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillEntryOrBuilder
    public ByteString getDescBytes() {
        return ByteString.copyFromUtf8(this.desc_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillEntryOrBuilder
    public int getId() {
        return this.id_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillEntryOrBuilder
    public String getName() {
        return this.name_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillEntryOrBuilder
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    public static Builder newBuilder(VAProto$BrnSkillEntry vAProto$BrnSkillEntry) {
        return DEFAULT_INSTANCE.createBuilder(vAProto$BrnSkillEntry);
    }

    public static VAProto$BrnSkillEntry parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnSkillEntry) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnSkillEntry parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillEntry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static VAProto$BrnSkillEntry parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillEntry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static VAProto$BrnSkillEntry parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillEntry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static VAProto$BrnSkillEntry parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillEntry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static VAProto$BrnSkillEntry parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillEntry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static VAProto$BrnSkillEntry parseFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnSkillEntry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnSkillEntry parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnSkillEntry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnSkillEntry parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (VAProto$BrnSkillEntry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static VAProto$BrnSkillEntry parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnSkillEntry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
