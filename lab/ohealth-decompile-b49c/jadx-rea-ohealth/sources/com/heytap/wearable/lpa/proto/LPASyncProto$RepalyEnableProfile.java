package com.heytap.wearable.lpa.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.rpa;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class LPASyncProto$RepalyEnableProfile extends GeneratedMessageLite<LPASyncProto$RepalyEnableProfile, Builder> implements LPASyncProto$RepalyEnableProfileOrBuilder {
    private static final LPASyncProto$RepalyEnableProfile DEFAULT_INSTANCE;
    public static final int ENABLE_FIELD_NUMBER = 3;
    private static volatile Parser<LPASyncProto$RepalyEnableProfile> PARSER = null;
    public static final int PROFILE_ICCID_FIELD_NUMBER = 1;
    public static final int RESULTCODE_FIELD_NUMBER = 2;
    private int enable_;
    private String profileIccid_ = "";
    private int resultCode_;

    public static final class Builder extends GeneratedMessageLite.Builder<LPASyncProto$RepalyEnableProfile, Builder> implements LPASyncProto$RepalyEnableProfileOrBuilder {
        public Builder clearEnable() {
            copyOnWrite();
            ((LPASyncProto$RepalyEnableProfile) this.instance).clearEnable();
            return this;
        }

        public Builder clearProfileIccid() {
            copyOnWrite();
            ((LPASyncProto$RepalyEnableProfile) this.instance).clearProfileIccid();
            return this;
        }

        public Builder clearResultCode() {
            copyOnWrite();
            ((LPASyncProto$RepalyEnableProfile) this.instance).clearResultCode();
            return this;
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$RepalyEnableProfileOrBuilder
        public int getEnable() {
            return ((LPASyncProto$RepalyEnableProfile) this.instance).getEnable();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$RepalyEnableProfileOrBuilder
        public String getProfileIccid() {
            return ((LPASyncProto$RepalyEnableProfile) this.instance).getProfileIccid();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$RepalyEnableProfileOrBuilder
        public ByteString getProfileIccidBytes() {
            return ((LPASyncProto$RepalyEnableProfile) this.instance).getProfileIccidBytes();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$RepalyEnableProfileOrBuilder
        public int getResultCode() {
            return ((LPASyncProto$RepalyEnableProfile) this.instance).getResultCode();
        }

        public Builder setEnable(int i) {
            copyOnWrite();
            ((LPASyncProto$RepalyEnableProfile) this.instance).setEnable(i);
            return this;
        }

        public Builder setProfileIccid(String str) {
            copyOnWrite();
            ((LPASyncProto$RepalyEnableProfile) this.instance).setProfileIccid(str);
            return this;
        }

        public Builder setProfileIccidBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LPASyncProto$RepalyEnableProfile) this.instance).setProfileIccidBytes(byteString);
            return this;
        }

        public Builder setResultCode(int i) {
            copyOnWrite();
            ((LPASyncProto$RepalyEnableProfile) this.instance).setResultCode(i);
            return this;
        }

        private Builder() {
            super(LPASyncProto$RepalyEnableProfile.DEFAULT_INSTANCE);
        }
    }

    static {
        LPASyncProto$RepalyEnableProfile lPASyncProto$RepalyEnableProfile = new LPASyncProto$RepalyEnableProfile();
        DEFAULT_INSTANCE = lPASyncProto$RepalyEnableProfile;
        GeneratedMessageLite.registerDefaultInstance(LPASyncProto$RepalyEnableProfile.class, lPASyncProto$RepalyEnableProfile);
    }

    private LPASyncProto$RepalyEnableProfile() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEnable() {
        this.enable_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProfileIccid() {
        this.profileIccid_ = getDefaultInstance().getProfileIccid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResultCode() {
        this.resultCode_ = 0;
    }

    public static LPASyncProto$RepalyEnableProfile getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static LPASyncProto$RepalyEnableProfile parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$RepalyEnableProfile) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$RepalyEnableProfile parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LPASyncProto$RepalyEnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<LPASyncProto$RepalyEnableProfile> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnable(int i) {
        this.enable_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProfileIccid(String str) {
        str.getClass();
        this.profileIccid_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProfileIccidBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.profileIccid_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResultCode(int i) {
        this.resultCode_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = rpa.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new LPASyncProto$RepalyEnableProfile();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\u0004", new Object[]{"profileIccid_", "resultCode_", "enable_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LPASyncProto$RepalyEnableProfile> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (LPASyncProto$RepalyEnableProfile.class) {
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

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$RepalyEnableProfileOrBuilder
    public int getEnable() {
        return this.enable_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$RepalyEnableProfileOrBuilder
    public String getProfileIccid() {
        return this.profileIccid_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$RepalyEnableProfileOrBuilder
    public ByteString getProfileIccidBytes() {
        return ByteString.copyFromUtf8(this.profileIccid_);
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$RepalyEnableProfileOrBuilder
    public int getResultCode() {
        return this.resultCode_;
    }

    public static Builder newBuilder(LPASyncProto$RepalyEnableProfile lPASyncProto$RepalyEnableProfile) {
        return DEFAULT_INSTANCE.createBuilder(lPASyncProto$RepalyEnableProfile);
    }

    public static LPASyncProto$RepalyEnableProfile parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$RepalyEnableProfile) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$RepalyEnableProfile parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$RepalyEnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static LPASyncProto$RepalyEnableProfile parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LPASyncProto$RepalyEnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static LPASyncProto$RepalyEnableProfile parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$RepalyEnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LPASyncProto$RepalyEnableProfile parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LPASyncProto$RepalyEnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LPASyncProto$RepalyEnableProfile parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$RepalyEnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LPASyncProto$RepalyEnableProfile parseFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$RepalyEnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$RepalyEnableProfile parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$RepalyEnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$RepalyEnableProfile parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LPASyncProto$RepalyEnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LPASyncProto$RepalyEnableProfile parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$RepalyEnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
