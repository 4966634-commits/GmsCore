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
public final class LPASyncProto$EnableProfile extends GeneratedMessageLite<LPASyncProto$EnableProfile, Builder> implements LPASyncProto$EnableProfileOrBuilder {
    private static final LPASyncProto$EnableProfile DEFAULT_INSTANCE;
    public static final int ENABLE_FIELD_NUMBER = 2;
    private static volatile Parser<LPASyncProto$EnableProfile> PARSER = null;
    public static final int PROFILE_ICCID_FIELD_NUMBER = 1;
    private int enable_;
    private String profileIccid_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<LPASyncProto$EnableProfile, Builder> implements LPASyncProto$EnableProfileOrBuilder {
        public Builder clearEnable() {
            copyOnWrite();
            ((LPASyncProto$EnableProfile) this.instance).clearEnable();
            return this;
        }

        public Builder clearProfileIccid() {
            copyOnWrite();
            ((LPASyncProto$EnableProfile) this.instance).clearProfileIccid();
            return this;
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$EnableProfileOrBuilder
        public int getEnable() {
            return ((LPASyncProto$EnableProfile) this.instance).getEnable();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$EnableProfileOrBuilder
        public String getProfileIccid() {
            return ((LPASyncProto$EnableProfile) this.instance).getProfileIccid();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$EnableProfileOrBuilder
        public ByteString getProfileIccidBytes() {
            return ((LPASyncProto$EnableProfile) this.instance).getProfileIccidBytes();
        }

        public Builder setEnable(int i) {
            copyOnWrite();
            ((LPASyncProto$EnableProfile) this.instance).setEnable(i);
            return this;
        }

        public Builder setProfileIccid(String str) {
            copyOnWrite();
            ((LPASyncProto$EnableProfile) this.instance).setProfileIccid(str);
            return this;
        }

        public Builder setProfileIccidBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LPASyncProto$EnableProfile) this.instance).setProfileIccidBytes(byteString);
            return this;
        }

        private Builder() {
            super(LPASyncProto$EnableProfile.DEFAULT_INSTANCE);
        }
    }

    static {
        LPASyncProto$EnableProfile lPASyncProto$EnableProfile = new LPASyncProto$EnableProfile();
        DEFAULT_INSTANCE = lPASyncProto$EnableProfile;
        GeneratedMessageLite.registerDefaultInstance(LPASyncProto$EnableProfile.class, lPASyncProto$EnableProfile);
    }

    private LPASyncProto$EnableProfile() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEnable() {
        this.enable_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProfileIccid() {
        this.profileIccid_ = getDefaultInstance().getProfileIccid();
    }

    public static LPASyncProto$EnableProfile getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static LPASyncProto$EnableProfile parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$EnableProfile) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$EnableProfile parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LPASyncProto$EnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<LPASyncProto$EnableProfile> parser() {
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

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = rpa.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new LPASyncProto$EnableProfile();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0004", new Object[]{"profileIccid_", "enable_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LPASyncProto$EnableProfile> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (LPASyncProto$EnableProfile.class) {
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

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$EnableProfileOrBuilder
    public int getEnable() {
        return this.enable_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$EnableProfileOrBuilder
    public String getProfileIccid() {
        return this.profileIccid_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$EnableProfileOrBuilder
    public ByteString getProfileIccidBytes() {
        return ByteString.copyFromUtf8(this.profileIccid_);
    }

    public static Builder newBuilder(LPASyncProto$EnableProfile lPASyncProto$EnableProfile) {
        return DEFAULT_INSTANCE.createBuilder(lPASyncProto$EnableProfile);
    }

    public static LPASyncProto$EnableProfile parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$EnableProfile) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$EnableProfile parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$EnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static LPASyncProto$EnableProfile parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LPASyncProto$EnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static LPASyncProto$EnableProfile parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$EnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LPASyncProto$EnableProfile parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LPASyncProto$EnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LPASyncProto$EnableProfile parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$EnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LPASyncProto$EnableProfile parseFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$EnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$EnableProfile parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$EnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$EnableProfile parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LPASyncProto$EnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LPASyncProto$EnableProfile parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$EnableProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
