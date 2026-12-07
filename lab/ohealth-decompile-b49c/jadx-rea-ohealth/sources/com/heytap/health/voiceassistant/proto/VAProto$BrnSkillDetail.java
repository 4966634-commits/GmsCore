package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.voiceassistant.proto.VAProto$BrnSkillTip;
import com.oplus.aiunit.vision.nao;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class VAProto$BrnSkillDetail extends GeneratedMessageLite<VAProto$BrnSkillDetail, Builder> implements VAProto$BrnSkillDetailOrBuilder {
    private static final VAProto$BrnSkillDetail DEFAULT_INSTANCE;
    public static final int DESC_FIELD_NUMBER = 3;
    public static final int FUNCTIONINFO_FIELD_NUMBER = 4;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile Parser<VAProto$BrnSkillDetail> PARSER = null;
    public static final int SKILLID_FIELD_NUMBER = 2;
    public static final int TIPS_FIELD_NUMBER = 5;
    private int skillId_;
    private String name_ = "";
    private String desc_ = "";
    private String functionInfo_ = "";
    private Internal.ProtobufList<VAProto$BrnSkillTip> tips_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<VAProto$BrnSkillDetail, Builder> implements VAProto$BrnSkillDetailOrBuilder {
        public Builder addAllTips(Iterable<? extends VAProto$BrnSkillTip> iterable) {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).addAllTips(iterable);
            return this;
        }

        public Builder addTips(VAProto$BrnSkillTip vAProto$BrnSkillTip) {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).addTips(vAProto$BrnSkillTip);
            return this;
        }

        public Builder clearDesc() {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).clearDesc();
            return this;
        }

        public Builder clearFunctionInfo() {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).clearFunctionInfo();
            return this;
        }

        public Builder clearName() {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).clearName();
            return this;
        }

        public Builder clearSkillId() {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).clearSkillId();
            return this;
        }

        public Builder clearTips() {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).clearTips();
            return this;
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
        public String getDesc() {
            return ((VAProto$BrnSkillDetail) this.instance).getDesc();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
        public ByteString getDescBytes() {
            return ((VAProto$BrnSkillDetail) this.instance).getDescBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
        public String getFunctionInfo() {
            return ((VAProto$BrnSkillDetail) this.instance).getFunctionInfo();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
        public ByteString getFunctionInfoBytes() {
            return ((VAProto$BrnSkillDetail) this.instance).getFunctionInfoBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
        public String getName() {
            return ((VAProto$BrnSkillDetail) this.instance).getName();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
        public ByteString getNameBytes() {
            return ((VAProto$BrnSkillDetail) this.instance).getNameBytes();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
        public int getSkillId() {
            return ((VAProto$BrnSkillDetail) this.instance).getSkillId();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
        public VAProto$BrnSkillTip getTips(int i) {
            return ((VAProto$BrnSkillDetail) this.instance).getTips(i);
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
        public int getTipsCount() {
            return ((VAProto$BrnSkillDetail) this.instance).getTipsCount();
        }

        @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
        public List<VAProto$BrnSkillTip> getTipsList() {
            return Collections.unmodifiableList(((VAProto$BrnSkillDetail) this.instance).getTipsList());
        }

        public Builder removeTips(int i) {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).removeTips(i);
            return this;
        }

        public Builder setDesc(String str) {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).setDesc(str);
            return this;
        }

        public Builder setDescBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).setDescBytes(byteString);
            return this;
        }

        public Builder setFunctionInfo(String str) {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).setFunctionInfo(str);
            return this;
        }

        public Builder setFunctionInfoBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).setFunctionInfoBytes(byteString);
            return this;
        }

        public Builder setName(String str) {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).setName(str);
            return this;
        }

        public Builder setNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).setNameBytes(byteString);
            return this;
        }

        public Builder setSkillId(int i) {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).setSkillId(i);
            return this;
        }

        public Builder setTips(int i, VAProto$BrnSkillTip vAProto$BrnSkillTip) {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).setTips(i, vAProto$BrnSkillTip);
            return this;
        }

        private Builder() {
            super(VAProto$BrnSkillDetail.DEFAULT_INSTANCE);
        }

        public Builder addTips(int i, VAProto$BrnSkillTip vAProto$BrnSkillTip) {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).addTips(i, vAProto$BrnSkillTip);
            return this;
        }

        public Builder setTips(int i, VAProto$BrnSkillTip.Builder builder) {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).setTips(i, builder.build());
            return this;
        }

        public Builder addTips(VAProto$BrnSkillTip.Builder builder) {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).addTips(builder.build());
            return this;
        }

        public Builder addTips(int i, VAProto$BrnSkillTip.Builder builder) {
            copyOnWrite();
            ((VAProto$BrnSkillDetail) this.instance).addTips(i, builder.build());
            return this;
        }
    }

    static {
        VAProto$BrnSkillDetail vAProto$BrnSkillDetail = new VAProto$BrnSkillDetail();
        DEFAULT_INSTANCE = vAProto$BrnSkillDetail;
        GeneratedMessageLite.registerDefaultInstance(VAProto$BrnSkillDetail.class, vAProto$BrnSkillDetail);
    }

    private VAProto$BrnSkillDetail() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllTips(Iterable<? extends VAProto$BrnSkillTip> iterable) {
        ensureTipsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.tips_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTips(VAProto$BrnSkillTip vAProto$BrnSkillTip) {
        vAProto$BrnSkillTip.getClass();
        ensureTipsIsMutable();
        this.tips_.add(vAProto$BrnSkillTip);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDesc() {
        this.desc_ = getDefaultInstance().getDesc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFunctionInfo() {
        this.functionInfo_ = getDefaultInstance().getFunctionInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSkillId() {
        this.skillId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTips() {
        this.tips_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureTipsIsMutable() {
        Internal.ProtobufList<VAProto$BrnSkillTip> protobufList = this.tips_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.tips_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static VAProto$BrnSkillDetail getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static VAProto$BrnSkillDetail parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnSkillDetail) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnSkillDetail parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<VAProto$BrnSkillDetail> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeTips(int i) {
        ensureTipsIsMutable();
        this.tips_.remove(i);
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
    public void setFunctionInfo(String str) {
        str.getClass();
        this.functionInfo_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFunctionInfoBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.functionInfo_ = byteString.toStringUtf8();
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
    public void setSkillId(int i) {
        this.skillId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTips(int i, VAProto$BrnSkillTip vAProto$BrnSkillTip) {
        vAProto$BrnSkillTip.getClass();
        ensureTipsIsMutable();
        this.tips_.set(i, vAProto$BrnSkillTip);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = nao.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new VAProto$BrnSkillDetail();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0001\u0000\u0001Ȉ\u0002\u000b\u0003Ȉ\u0004Ȉ\u0005\u001b", new Object[]{"name_", "skillId_", "desc_", "functionInfo_", "tips_", VAProto$BrnSkillTip.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VAProto$BrnSkillDetail> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (VAProto$BrnSkillDetail.class) {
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

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
    public String getDesc() {
        return this.desc_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
    public ByteString getDescBytes() {
        return ByteString.copyFromUtf8(this.desc_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
    public String getFunctionInfo() {
        return this.functionInfo_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
    public ByteString getFunctionInfoBytes() {
        return ByteString.copyFromUtf8(this.functionInfo_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
    public String getName() {
        return this.name_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
    public int getSkillId() {
        return this.skillId_;
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
    public VAProto$BrnSkillTip getTips(int i) {
        return this.tips_.get(i);
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
    public int getTipsCount() {
        return this.tips_.size();
    }

    @Override // com.heytap.health.voiceassistant.proto.VAProto$BrnSkillDetailOrBuilder
    public List<VAProto$BrnSkillTip> getTipsList() {
        return this.tips_;
    }

    public VAProto$BrnSkillTipOrBuilder getTipsOrBuilder(int i) {
        return this.tips_.get(i);
    }

    public List<? extends VAProto$BrnSkillTipOrBuilder> getTipsOrBuilderList() {
        return this.tips_;
    }

    public static Builder newBuilder(VAProto$BrnSkillDetail vAProto$BrnSkillDetail) {
        return DEFAULT_INSTANCE.createBuilder(vAProto$BrnSkillDetail);
    }

    public static VAProto$BrnSkillDetail parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnSkillDetail) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnSkillDetail parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static VAProto$BrnSkillDetail parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTips(int i, VAProto$BrnSkillTip vAProto$BrnSkillTip) {
        vAProto$BrnSkillTip.getClass();
        ensureTipsIsMutable();
        this.tips_.add(i, vAProto$BrnSkillTip);
    }

    public static VAProto$BrnSkillDetail parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static VAProto$BrnSkillDetail parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static VAProto$BrnSkillDetail parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (VAProto$BrnSkillDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static VAProto$BrnSkillDetail parseFrom(InputStream inputStream) throws IOException {
        return (VAProto$BrnSkillDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static VAProto$BrnSkillDetail parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnSkillDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static VAProto$BrnSkillDetail parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (VAProto$BrnSkillDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static VAProto$BrnSkillDetail parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (VAProto$BrnSkillDetail) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
