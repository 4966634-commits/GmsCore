package com.heytap.health.watch.watchapp.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.vso;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class WatchAppProto$PrivacyAgreement extends GeneratedMessageLite<WatchAppProto$PrivacyAgreement, Builder> implements WatchAppProto$PrivacyAgreementOrBuilder {
    private static final WatchAppProto$PrivacyAgreement DEFAULT_INSTANCE;
    public static final int IS_AGREE_FIELD_NUMBER = 2;
    public static final int OPERATE_TYPE_FIELD_NUMBER = 1;
    private static volatile Parser<WatchAppProto$PrivacyAgreement> PARSER;
    private boolean isAgree_;
    private int operateType_;

    public static final class Builder extends GeneratedMessageLite.Builder<WatchAppProto$PrivacyAgreement, Builder> implements WatchAppProto$PrivacyAgreementOrBuilder {
        public Builder clearIsAgree() {
            copyOnWrite();
            ((WatchAppProto$PrivacyAgreement) this.instance).clearIsAgree();
            return this;
        }

        public Builder clearOperateType() {
            copyOnWrite();
            ((WatchAppProto$PrivacyAgreement) this.instance).clearOperateType();
            return this;
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$PrivacyAgreementOrBuilder
        public boolean getIsAgree() {
            return ((WatchAppProto$PrivacyAgreement) this.instance).getIsAgree();
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$PrivacyAgreementOrBuilder
        public WatchAppProto$OperateType getOperateType() {
            return ((WatchAppProto$PrivacyAgreement) this.instance).getOperateType();
        }

        @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$PrivacyAgreementOrBuilder
        public int getOperateTypeValue() {
            return ((WatchAppProto$PrivacyAgreement) this.instance).getOperateTypeValue();
        }

        public Builder setIsAgree(boolean z) {
            copyOnWrite();
            ((WatchAppProto$PrivacyAgreement) this.instance).setIsAgree(z);
            return this;
        }

        public Builder setOperateType(WatchAppProto$OperateType watchAppProto$OperateType) {
            copyOnWrite();
            ((WatchAppProto$PrivacyAgreement) this.instance).setOperateType(watchAppProto$OperateType);
            return this;
        }

        public Builder setOperateTypeValue(int i) {
            copyOnWrite();
            ((WatchAppProto$PrivacyAgreement) this.instance).setOperateTypeValue(i);
            return this;
        }

        private Builder() {
            super(WatchAppProto$PrivacyAgreement.DEFAULT_INSTANCE);
        }
    }

    static {
        WatchAppProto$PrivacyAgreement watchAppProto$PrivacyAgreement = new WatchAppProto$PrivacyAgreement();
        DEFAULT_INSTANCE = watchAppProto$PrivacyAgreement;
        GeneratedMessageLite.registerDefaultInstance(WatchAppProto$PrivacyAgreement.class, watchAppProto$PrivacyAgreement);
    }

    private WatchAppProto$PrivacyAgreement() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIsAgree() {
        this.isAgree_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOperateType() {
        this.operateType_ = 0;
    }

    public static WatchAppProto$PrivacyAgreement getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WatchAppProto$PrivacyAgreement parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WatchAppProto$PrivacyAgreement) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WatchAppProto$PrivacyAgreement parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WatchAppProto$PrivacyAgreement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WatchAppProto$PrivacyAgreement> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsAgree(boolean z) {
        this.isAgree_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOperateType(WatchAppProto$OperateType watchAppProto$OperateType) {
        this.operateType_ = watchAppProto$OperateType.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOperateTypeValue(int i) {
        this.operateType_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = vso.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WatchAppProto$PrivacyAgreement();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u0007", new Object[]{"operateType_", "isAgree_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WatchAppProto$PrivacyAgreement> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WatchAppProto$PrivacyAgreement.class) {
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

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$PrivacyAgreementOrBuilder
    public boolean getIsAgree() {
        return this.isAgree_;
    }

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$PrivacyAgreementOrBuilder
    public WatchAppProto$OperateType getOperateType() {
        WatchAppProto$OperateType watchAppProto$OperateTypeForNumber = WatchAppProto$OperateType.forNumber(this.operateType_);
        return watchAppProto$OperateTypeForNumber == null ? WatchAppProto$OperateType.UNRECOGNIZED : watchAppProto$OperateTypeForNumber;
    }

    @Override // com.heytap.health.watch.watchapp.proto.WatchAppProto$PrivacyAgreementOrBuilder
    public int getOperateTypeValue() {
        return this.operateType_;
    }

    public static Builder newBuilder(WatchAppProto$PrivacyAgreement watchAppProto$PrivacyAgreement) {
        return DEFAULT_INSTANCE.createBuilder(watchAppProto$PrivacyAgreement);
    }

    public static WatchAppProto$PrivacyAgreement parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WatchAppProto$PrivacyAgreement) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WatchAppProto$PrivacyAgreement parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WatchAppProto$PrivacyAgreement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WatchAppProto$PrivacyAgreement parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WatchAppProto$PrivacyAgreement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WatchAppProto$PrivacyAgreement parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WatchAppProto$PrivacyAgreement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WatchAppProto$PrivacyAgreement parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WatchAppProto$PrivacyAgreement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WatchAppProto$PrivacyAgreement parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WatchAppProto$PrivacyAgreement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WatchAppProto$PrivacyAgreement parseFrom(InputStream inputStream) throws IOException {
        return (WatchAppProto$PrivacyAgreement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WatchAppProto$PrivacyAgreement parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WatchAppProto$PrivacyAgreement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WatchAppProto$PrivacyAgreement parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WatchAppProto$PrivacyAgreement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WatchAppProto$PrivacyAgreement parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WatchAppProto$PrivacyAgreement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
