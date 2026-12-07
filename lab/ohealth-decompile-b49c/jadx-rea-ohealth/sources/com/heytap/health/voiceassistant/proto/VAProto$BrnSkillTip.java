package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.nao;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class VAProto$BrnSkillTip extends GeneratedMessageLite<VAProto$BrnSkillTip, Builder> implements VAProto$BrnSkillTipOrBuilder {
    private static final VAProto$BrnSkillTip DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile Parser<VAProto$BrnSkillTip> PARSER = null;
    public static final int TIPSINFO_FIELD_NUMBER = 3;
    private int id_;
    private String name_ = "";
    private Internal.ProtobufList<String> tipsInfo_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<VAProto$BrnSkillTip, Builder> implements VAProto$BrnSkillTipOrBuilder {
        public Builder addAllTipsInfo(Iterable<String> iterable) {
            copyOnWrite();
            ((VAProto$BrnSkillTip) this.instance).addAllTipsInfo(iterable);
            return this;
        }

        public Builder addTipsInfo(String str) {
            copyOnWrite();
            ((VAProto$BrnSkillTip) this.instance).addTipsInfo(str);
            return this;
        }

        public Builder addTipsInfoBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnSkillTip) this.instance).addTipsInfoBytes(byteString);
            return this;
        }

        public Builder clearId() {
            copyOnWrite();
            ((VAProto$BrnSkillTip) this.instance).clearId();
            return this;
        }

        public Builder clearName() {
            copyOnWrite();
            ((VAProto$BrnSkillTip) this.instance).clearName();
            return this;
        }

        public Builder clearTipsInfo() {
            copyOnWrite();
            ((VAProto$BrnSkillTip) this.instance).clearTipsInfo();
            return this;
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillTipOrBuilder
        public int getId() {
            return ((VAProto$BrnSkillTip) this.instance).getId();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillTipOrBuilder
        public String getName() {
            return ((VAProto$BrnSkillTip) this.instance).getName();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillTipOrBuilder
        public ByteString getNameBytes() {
            return ((VAProto$BrnSkillTip) this.instance).getNameBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillTipOrBuilder
        public String getTipsInfo(int i) {
            return ((VAProto$BrnSkillTip) this.instance).getTipsInfo(i);
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillTipOrBuilder
        public ByteString getTipsInfoBytes(int i) {
            return ((VAProto$BrnSkillTip) this.instance).getTipsInfoBytes(i);
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillTipOrBuilder
        public int getTipsInfoCount() {
            return ((VAProto$BrnSkillTip) this.instance).getTipsInfoCount();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillTipOrBuilder
        public List<String> getTipsInfoList() {
            return Collections.unmodifiableList(((VAProto$BrnSkillTip) this.instance).getTipsInfoList());
        }

        public Builder setId(int i) {
            copyOnWrite();
            ((VAProto$BrnSkillTip) this.instance).setId(i);
            return this;
        }

        public Builder setName(String str) {
            copyOnWrite();
            ((VAProto$BrnSkillTip) this.instance).setName(str);
            return this;
        }

        public Builder setNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnSkillTip) this.instance).setNameBytes(byteString);
            return this;
        }

        public Builder setTipsInfo(int i, String str) {
            copyOnWrite();
            ((VAProto$BrnSkillTip) this.instance).setTipsInfo(i, str);
            return this;
        }

        private Builder() {
            super(VAProto$BrnSkillTip.DEFAULT_INSTANCE);
        }
    }

    static {
        VAProto$BrnSkillTip vAProto$BrnSkillTip = new VAProto$BrnSkillTip();
        DEFAULT_INSTANCE = vAProto$BrnSkillTip;
        GeneratedMessageLite.registerDefaultInstance(VAProto$BrnSkillTip.class, vAProto$BrnSkillTip);
    }

    private VAProto$BrnSkillTip() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllTipsInfo(Iterable<String> iterable) {
        ensureTipsInfoIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.tipsInfo_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTipsInfo(String str) {
        str.getClass();
        ensureTipsInfoIsMutable();
        this.tipsInfo_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTipsInfoBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        ensureTipsInfoIsMutable();
        this.tipsInfo_.add(byteString.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTipsInfo() {
        this.tipsInfo_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureTipsInfoIsMutable() {
        Internal.ProtobufList<String> protobufList = this.tipsInfo_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.tipsInfo_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static VAProto$BrnSkillTip getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static VAProto$BrnSkillTip parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnSkillTip) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnSkillTip parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillTip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<VAProto$BrnSkillTip> parser() {
        return DEFAULT_INSTANCE.getParserForType();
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

    /* JADX INFO: Access modifiers changed from: private */
    public void setTipsInfo(int i, String str) {
        str.getClass();
        ensureTipsInfoIsMutable();
        this.tipsInfo_.set(i, str);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = nao.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new VAProto$BrnSkillTip();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u000b\u0003Ț", new Object[]{"name_", "id_", "tipsInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VAProto$BrnSkillTip> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (VAProto$BrnSkillTip.class) {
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

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillTipOrBuilder
    public int getId() {
        return this.id_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillTipOrBuilder
    public String getName() {
        return this.name_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillTipOrBuilder
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillTipOrBuilder
    public String getTipsInfo(int i) {
        return this.tipsInfo_.get(i);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillTipOrBuilder
    public ByteString getTipsInfoBytes(int i) {
        return ByteString.copyFromUtf8(this.tipsInfo_.get(i));
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillTipOrBuilder
    public int getTipsInfoCount() {
        return this.tipsInfo_.size();
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillTipOrBuilder
    public List<String> getTipsInfoList() {
        return this.tipsInfo_;
    }

    public static Builder newBuilder(VAProto$BrnSkillTip vAProto$BrnSkillTip) {
        return DEFAULT_INSTANCE.createBuilder(vAProto$BrnSkillTip);
    }

    public static VAProto$BrnSkillTip parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnSkillTip) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnSkillTip parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillTip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static VAProto$BrnSkillTip parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillTip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static VAProto$BrnSkillTip parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillTip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static VAProto$BrnSkillTip parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillTip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static VAProto$BrnSkillTip parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillTip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static VAProto$BrnSkillTip parseFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnSkillTip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnSkillTip parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnSkillTip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnSkillTip parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (VAProto$BrnSkillTip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static VAProto$BrnSkillTip parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnSkillTip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
