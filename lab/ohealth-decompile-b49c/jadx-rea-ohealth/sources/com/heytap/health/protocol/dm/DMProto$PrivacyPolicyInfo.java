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
public final class DMProto$PrivacyPolicyInfo extends GeneratedMessageLite<DMProto$PrivacyPolicyInfo, Builder> implements DMProto$PrivacyPolicyInfoOrBuilder {
    public static final int CLICKTIME_FIELD_NUMBER = 1;
    private static final DMProto$PrivacyPolicyInfo DEFAULT_INSTANCE;
    private static volatile Parser<DMProto$PrivacyPolicyInfo> PARSER = null;
    public static final int SN_FIELD_NUMBER = 3;
    public static final int VERSION_FIELD_NUMBER = 2;
    private long clickTime_;
    private String version_ = "";
    private String sn_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$PrivacyPolicyInfo, Builder> implements DMProto$PrivacyPolicyInfoOrBuilder {
        public Builder clearClickTime() {
            copyOnWrite();
            ((DMProto$PrivacyPolicyInfo) this.instance).clearClickTime();
            return this;
        }

        public Builder clearSn() {
            copyOnWrite();
            ((DMProto$PrivacyPolicyInfo) this.instance).clearSn();
            return this;
        }

        public Builder clearVersion() {
            copyOnWrite();
            ((DMProto$PrivacyPolicyInfo) this.instance).clearVersion();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$PrivacyPolicyInfoOrBuilder
        public long getClickTime() {
            return ((DMProto$PrivacyPolicyInfo) this.instance).getClickTime();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$PrivacyPolicyInfoOrBuilder
        public String getSn() {
            return ((DMProto$PrivacyPolicyInfo) this.instance).getSn();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$PrivacyPolicyInfoOrBuilder
        public ByteString getSnBytes() {
            return ((DMProto$PrivacyPolicyInfo) this.instance).getSnBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$PrivacyPolicyInfoOrBuilder
        public String getVersion() {
            return ((DMProto$PrivacyPolicyInfo) this.instance).getVersion();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$PrivacyPolicyInfoOrBuilder
        public ByteString getVersionBytes() {
            return ((DMProto$PrivacyPolicyInfo) this.instance).getVersionBytes();
        }

        public Builder setClickTime(long j) {
            copyOnWrite();
            ((DMProto$PrivacyPolicyInfo) this.instance).setClickTime(j);
            return this;
        }

        public Builder setSn(String str) {
            copyOnWrite();
            ((DMProto$PrivacyPolicyInfo) this.instance).setSn(str);
            return this;
        }

        public Builder setSnBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$PrivacyPolicyInfo) this.instance).setSnBytes(byteString);
            return this;
        }

        public Builder setVersion(String str) {
            copyOnWrite();
            ((DMProto$PrivacyPolicyInfo) this.instance).setVersion(str);
            return this;
        }

        public Builder setVersionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$PrivacyPolicyInfo) this.instance).setVersionBytes(byteString);
            return this;
        }

        private Builder() {
            super(DMProto$PrivacyPolicyInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        DMProto$PrivacyPolicyInfo dMProto$PrivacyPolicyInfo = new DMProto$PrivacyPolicyInfo();
        DEFAULT_INSTANCE = dMProto$PrivacyPolicyInfo;
        GeneratedMessageLite.registerDefaultInstance(DMProto$PrivacyPolicyInfo.class, dMProto$PrivacyPolicyInfo);
    }

    private DMProto$PrivacyPolicyInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearClickTime() {
        this.clickTime_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSn() {
        this.sn_ = getDefaultInstance().getSn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearVersion() {
        this.version_ = getDefaultInstance().getVersion();
    }

    public static DMProto$PrivacyPolicyInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$PrivacyPolicyInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$PrivacyPolicyInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$PrivacyPolicyInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$PrivacyPolicyInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$PrivacyPolicyInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClickTime(long j) {
        this.clickTime_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSn(String str) {
        str.getClass();
        this.sn_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSnBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.sn_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVersion(String str) {
        str.getClass();
        this.version_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVersionBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.version_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$PrivacyPolicyInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0003\u0002Ȉ\u0003Ȉ", new Object[]{"clickTime_", "version_", "sn_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$PrivacyPolicyInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$PrivacyPolicyInfo.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$PrivacyPolicyInfoOrBuilder
    public long getClickTime() {
        return this.clickTime_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$PrivacyPolicyInfoOrBuilder
    public String getSn() {
        return this.sn_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$PrivacyPolicyInfoOrBuilder
    public ByteString getSnBytes() {
        return ByteString.copyFromUtf8(this.sn_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$PrivacyPolicyInfoOrBuilder
    public String getVersion() {
        return this.version_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$PrivacyPolicyInfoOrBuilder
    public ByteString getVersionBytes() {
        return ByteString.copyFromUtf8(this.version_);
    }

    public static Builder newBuilder(DMProto$PrivacyPolicyInfo dMProto$PrivacyPolicyInfo) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$PrivacyPolicyInfo);
    }

    public static DMProto$PrivacyPolicyInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$PrivacyPolicyInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$PrivacyPolicyInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$PrivacyPolicyInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$PrivacyPolicyInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$PrivacyPolicyInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMProto$PrivacyPolicyInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$PrivacyPolicyInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$PrivacyPolicyInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$PrivacyPolicyInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$PrivacyPolicyInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$PrivacyPolicyInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$PrivacyPolicyInfo parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$PrivacyPolicyInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$PrivacyPolicyInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$PrivacyPolicyInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$PrivacyPolicyInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$PrivacyPolicyInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$PrivacyPolicyInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$PrivacyPolicyInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
