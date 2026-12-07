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
public final class LPASyncProto$RepalyDeleteProfile extends GeneratedMessageLite<LPASyncProto$RepalyDeleteProfile, Builder> implements LPASyncProto$RepalyDeleteProfileOrBuilder {
    private static final LPASyncProto$RepalyDeleteProfile DEFAULT_INSTANCE;
    private static volatile Parser<LPASyncProto$RepalyDeleteProfile> PARSER = null;
    public static final int PROFILE_ICCID_FIELD_NUMBER = 1;
    public static final int RESULTCODE_FIELD_NUMBER = 2;
    private String profileIccid_ = "";
    private int resultCode_;

    public static final class Builder extends GeneratedMessageLite.Builder<LPASyncProto$RepalyDeleteProfile, Builder> implements LPASyncProto$RepalyDeleteProfileOrBuilder {
        public Builder clearProfileIccid() {
            copyOnWrite();
            ((LPASyncProto$RepalyDeleteProfile) this.instance).clearProfileIccid();
            return this;
        }

        public Builder clearResultCode() {
            copyOnWrite();
            ((LPASyncProto$RepalyDeleteProfile) this.instance).clearResultCode();
            return this;
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$RepalyDeleteProfileOrBuilder
        public String getProfileIccid() {
            return ((LPASyncProto$RepalyDeleteProfile) this.instance).getProfileIccid();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$RepalyDeleteProfileOrBuilder
        public ByteString getProfileIccidBytes() {
            return ((LPASyncProto$RepalyDeleteProfile) this.instance).getProfileIccidBytes();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$RepalyDeleteProfileOrBuilder
        public int getResultCode() {
            return ((LPASyncProto$RepalyDeleteProfile) this.instance).getResultCode();
        }

        public Builder setProfileIccid(String str) {
            copyOnWrite();
            ((LPASyncProto$RepalyDeleteProfile) this.instance).setProfileIccid(str);
            return this;
        }

        public Builder setProfileIccidBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LPASyncProto$RepalyDeleteProfile) this.instance).setProfileIccidBytes(byteString);
            return this;
        }

        public Builder setResultCode(int i) {
            copyOnWrite();
            ((LPASyncProto$RepalyDeleteProfile) this.instance).setResultCode(i);
            return this;
        }

        private Builder() {
            super(LPASyncProto$RepalyDeleteProfile.DEFAULT_INSTANCE);
        }
    }

    static {
        LPASyncProto$RepalyDeleteProfile lPASyncProto$RepalyDeleteProfile = new LPASyncProto$RepalyDeleteProfile();
        DEFAULT_INSTANCE = lPASyncProto$RepalyDeleteProfile;
        GeneratedMessageLite.registerDefaultInstance(LPASyncProto$RepalyDeleteProfile.class, lPASyncProto$RepalyDeleteProfile);
    }

    private LPASyncProto$RepalyDeleteProfile() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProfileIccid() {
        this.profileIccid_ = getDefaultInstance().getProfileIccid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResultCode() {
        this.resultCode_ = 0;
    }

    public static LPASyncProto$RepalyDeleteProfile getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static LPASyncProto$RepalyDeleteProfile parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$RepalyDeleteProfile) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$RepalyDeleteProfile parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LPASyncProto$RepalyDeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<LPASyncProto$RepalyDeleteProfile> parser() {
        return DEFAULT_INSTANCE.getParserForType();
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
                return new LPASyncProto$RepalyDeleteProfile();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0004", new Object[]{"profileIccid_", "resultCode_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LPASyncProto$RepalyDeleteProfile> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (LPASyncProto$RepalyDeleteProfile.class) {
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

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$RepalyDeleteProfileOrBuilder
    public String getProfileIccid() {
        return this.profileIccid_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$RepalyDeleteProfileOrBuilder
    public ByteString getProfileIccidBytes() {
        return ByteString.copyFromUtf8(this.profileIccid_);
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$RepalyDeleteProfileOrBuilder
    public int getResultCode() {
        return this.resultCode_;
    }

    public static Builder newBuilder(LPASyncProto$RepalyDeleteProfile lPASyncProto$RepalyDeleteProfile) {
        return DEFAULT_INSTANCE.createBuilder(lPASyncProto$RepalyDeleteProfile);
    }

    public static LPASyncProto$RepalyDeleteProfile parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$RepalyDeleteProfile) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$RepalyDeleteProfile parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$RepalyDeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static LPASyncProto$RepalyDeleteProfile parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LPASyncProto$RepalyDeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static LPASyncProto$RepalyDeleteProfile parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$RepalyDeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LPASyncProto$RepalyDeleteProfile parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LPASyncProto$RepalyDeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LPASyncProto$RepalyDeleteProfile parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$RepalyDeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LPASyncProto$RepalyDeleteProfile parseFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$RepalyDeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$RepalyDeleteProfile parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$RepalyDeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$RepalyDeleteProfile parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LPASyncProto$RepalyDeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LPASyncProto$RepalyDeleteProfile parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$RepalyDeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
