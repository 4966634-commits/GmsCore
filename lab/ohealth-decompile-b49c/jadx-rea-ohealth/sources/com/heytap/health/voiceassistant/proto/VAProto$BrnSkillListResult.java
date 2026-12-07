package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.voiceassistant.proto.VAProto$BrnSkillEntry;
import com.oplus.aiunit.vision.nao;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class VAProto$BrnSkillListResult extends GeneratedMessageLite<VAProto$BrnSkillListResult, Builder> implements VAProto$BrnSkillListResultOrBuilder {
    public static final int CODE_FIELD_NUMBER = 1;
    private static final VAProto$BrnSkillListResult DEFAULT_INSTANCE;
    private static volatile Parser<VAProto$BrnSkillListResult> PARSER = null;
    public static final int REQID_FIELD_NUMBER = 2;
    public static final int SKILLLIST_FIELD_NUMBER = 3;
    private int code_;
    private String reqId_ = "";
    private Internal.ProtobufList<VAProto$BrnSkillEntry> skillList_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<VAProto$BrnSkillListResult, Builder> implements VAProto$BrnSkillListResultOrBuilder {
        public Builder addAllSkillList(Iterable<? extends VAProto$BrnSkillEntry> iterable) {
            copyOnWrite();
            ((VAProto$BrnSkillListResult) this.instance).addAllSkillList(iterable);
            return this;
        }

        public Builder addSkillList(VAProto$BrnSkillEntry vAProto$BrnSkillEntry) {
            copyOnWrite();
            ((VAProto$BrnSkillListResult) this.instance).addSkillList(vAProto$BrnSkillEntry);
            return this;
        }

        public Builder clearCode() {
            copyOnWrite();
            ((VAProto$BrnSkillListResult) this.instance).clearCode();
            return this;
        }

        public Builder clearReqId() {
            copyOnWrite();
            ((VAProto$BrnSkillListResult) this.instance).clearReqId();
            return this;
        }

        public Builder clearSkillList() {
            copyOnWrite();
            ((VAProto$BrnSkillListResult) this.instance).clearSkillList();
            return this;
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillListResultOrBuilder
        public int getCode() {
            return ((VAProto$BrnSkillListResult) this.instance).getCode();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillListResultOrBuilder
        public String getReqId() {
            return ((VAProto$BrnSkillListResult) this.instance).getReqId();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillListResultOrBuilder
        public ByteString getReqIdBytes() {
            return ((VAProto$BrnSkillListResult) this.instance).getReqIdBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillListResultOrBuilder
        public VAProto$BrnSkillEntry getSkillList(int i) {
            return ((VAProto$BrnSkillListResult) this.instance).getSkillList(i);
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillListResultOrBuilder
        public int getSkillListCount() {
            return ((VAProto$BrnSkillListResult) this.instance).getSkillListCount();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillListResultOrBuilder
        public List<VAProto$BrnSkillEntry> getSkillListList() {
            return Collections.unmodifiableList(((VAProto$BrnSkillListResult) this.instance).getSkillListList());
        }

        public Builder removeSkillList(int i) {
            copyOnWrite();
            ((VAProto$BrnSkillListResult) this.instance).removeSkillList(i);
            return this;
        }

        public Builder setCode(int i) {
            copyOnWrite();
            ((VAProto$BrnSkillListResult) this.instance).setCode(i);
            return this;
        }

        public Builder setReqId(String str) {
            copyOnWrite();
            ((VAProto$BrnSkillListResult) this.instance).setReqId(str);
            return this;
        }

        public Builder setReqIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnSkillListResult) this.instance).setReqIdBytes(byteString);
            return this;
        }

        public Builder setSkillList(int i, VAProto$BrnSkillEntry vAProto$BrnSkillEntry) {
            copyOnWrite();
            ((VAProto$BrnSkillListResult) this.instance).setSkillList(i, vAProto$BrnSkillEntry);
            return this;
        }

        private Builder() {
            super(VAProto$BrnSkillListResult.DEFAULT_INSTANCE);
        }

        public Builder addSkillList(int i, VAProto$BrnSkillEntry vAProto$BrnSkillEntry) {
            copyOnWrite();
            ((VAProto$BrnSkillListResult) this.instance).addSkillList(i, vAProto$BrnSkillEntry);
            return this;
        }

        public Builder setSkillList(int i, VAProto$BrnSkillEntry.Builder builder) {
            copyOnWrite();
            ((VAProto$BrnSkillListResult) this.instance).setSkillList(i, builder.build());
            return this;
        }

        public Builder addSkillList(VAProto$BrnSkillEntry.Builder builder) {
            copyOnWrite();
            ((VAProto$BrnSkillListResult) this.instance).addSkillList(builder.build());
            return this;
        }

        public Builder addSkillList(int i, VAProto$BrnSkillEntry.Builder builder) {
            copyOnWrite();
            ((VAProto$BrnSkillListResult) this.instance).addSkillList(i, builder.build());
            return this;
        }
    }

    static {
        VAProto$BrnSkillListResult vAProto$BrnSkillListResult = new VAProto$BrnSkillListResult();
        DEFAULT_INSTANCE = vAProto$BrnSkillListResult;
        GeneratedMessageLite.registerDefaultInstance(VAProto$BrnSkillListResult.class, vAProto$BrnSkillListResult);
    }

    private VAProto$BrnSkillListResult() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllSkillList(Iterable<? extends VAProto$BrnSkillEntry> iterable) {
        ensureSkillListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.skillList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSkillList(VAProto$BrnSkillEntry vAProto$BrnSkillEntry) {
        vAProto$BrnSkillEntry.getClass();
        ensureSkillListIsMutable();
        this.skillList_.add(vAProto$BrnSkillEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCode() {
        this.code_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReqId() {
        this.reqId_ = getDefaultInstance().getReqId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSkillList() {
        this.skillList_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureSkillListIsMutable() {
        Internal.ProtobufList<VAProto$BrnSkillEntry> protobufList = this.skillList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.skillList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static VAProto$BrnSkillListResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static VAProto$BrnSkillListResult parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnSkillListResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnSkillListResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillListResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<VAProto$BrnSkillListResult> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeSkillList(int i) {
        ensureSkillListIsMutable();
        this.skillList_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCode(int i) {
        this.code_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReqId(String str) {
        str.getClass();
        this.reqId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReqIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.reqId_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSkillList(int i, VAProto$BrnSkillEntry vAProto$BrnSkillEntry) {
        vAProto$BrnSkillEntry.getClass();
        ensureSkillListIsMutable();
        this.skillList_.set(i, vAProto$BrnSkillEntry);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = nao.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new VAProto$BrnSkillListResult();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002Ȉ\u0003\u001b", new Object[]{"code_", "reqId_", "skillList_", VAProto$BrnSkillEntry.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VAProto$BrnSkillListResult> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (VAProto$BrnSkillListResult.class) {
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

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillListResultOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillListResultOrBuilder
    public String getReqId() {
        return this.reqId_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillListResultOrBuilder
    public ByteString getReqIdBytes() {
        return ByteString.copyFromUtf8(this.reqId_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillListResultOrBuilder
    public VAProto$BrnSkillEntry getSkillList(int i) {
        return this.skillList_.get(i);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillListResultOrBuilder
    public int getSkillListCount() {
        return this.skillList_.size();
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillListResultOrBuilder
    public List<VAProto$BrnSkillEntry> getSkillListList() {
        return this.skillList_;
    }

    public VAProto$BrnSkillEntryOrBuilder getSkillListOrBuilder(int i) {
        return this.skillList_.get(i);
    }

    public List<? extends VAProto$BrnSkillEntryOrBuilder> getSkillListOrBuilderList() {
        return this.skillList_;
    }

    public static Builder newBuilder(VAProto$BrnSkillListResult vAProto$BrnSkillListResult) {
        return DEFAULT_INSTANCE.createBuilder(vAProto$BrnSkillListResult);
    }

    public static VAProto$BrnSkillListResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnSkillListResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnSkillListResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillListResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static VAProto$BrnSkillListResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillListResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSkillList(int i, VAProto$BrnSkillEntry vAProto$BrnSkillEntry) {
        vAProto$BrnSkillEntry.getClass();
        ensureSkillListIsMutable();
        this.skillList_.add(i, vAProto$BrnSkillEntry);
    }

    public static VAProto$BrnSkillListResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillListResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static VAProto$BrnSkillListResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillListResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static VAProto$BrnSkillListResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillListResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static VAProto$BrnSkillListResult parseFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnSkillListResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnSkillListResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnSkillListResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnSkillListResult parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (VAProto$BrnSkillListResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static VAProto$BrnSkillListResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnSkillListResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
