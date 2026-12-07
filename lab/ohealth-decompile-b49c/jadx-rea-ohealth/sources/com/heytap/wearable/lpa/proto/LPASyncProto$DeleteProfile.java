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
public final class LPASyncProto$DeleteProfile extends GeneratedMessageLite<LPASyncProto$DeleteProfile, Builder> implements LPASyncProto$DeleteProfileOrBuilder {
    private static final LPASyncProto$DeleteProfile DEFAULT_INSTANCE;
    private static volatile Parser<LPASyncProto$DeleteProfile> PARSER = null;
    public static final int PROFILE_ICCID_FIELD_NUMBER = 1;
    private String profileIccid_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<LPASyncProto$DeleteProfile, Builder> implements LPASyncProto$DeleteProfileOrBuilder {
        public Builder clearProfileIccid() {
            copyOnWrite();
            ((LPASyncProto$DeleteProfile) this.instance).clearProfileIccid();
            return this;
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$DeleteProfileOrBuilder
        public String getProfileIccid() {
            return ((LPASyncProto$DeleteProfile) this.instance).getProfileIccid();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$DeleteProfileOrBuilder
        public ByteString getProfileIccidBytes() {
            return ((LPASyncProto$DeleteProfile) this.instance).getProfileIccidBytes();
        }

        public Builder setProfileIccid(String str) {
            copyOnWrite();
            ((LPASyncProto$DeleteProfile) this.instance).setProfileIccid(str);
            return this;
        }

        public Builder setProfileIccidBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LPASyncProto$DeleteProfile) this.instance).setProfileIccidBytes(byteString);
            return this;
        }

        private Builder() {
            super(LPASyncProto$DeleteProfile.DEFAULT_INSTANCE);
        }
    }

    static {
        LPASyncProto$DeleteProfile lPASyncProto$DeleteProfile = new LPASyncProto$DeleteProfile();
        DEFAULT_INSTANCE = lPASyncProto$DeleteProfile;
        GeneratedMessageLite.registerDefaultInstance(LPASyncProto$DeleteProfile.class, lPASyncProto$DeleteProfile);
    }

    private LPASyncProto$DeleteProfile() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProfileIccid() {
        this.profileIccid_ = getDefaultInstance().getProfileIccid();
    }

    public static LPASyncProto$DeleteProfile getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static LPASyncProto$DeleteProfile parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$DeleteProfile) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$DeleteProfile parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LPASyncProto$DeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<LPASyncProto$DeleteProfile> parser() {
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

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = rpa.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new LPASyncProto$DeleteProfile();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"profileIccid_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LPASyncProto$DeleteProfile> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (LPASyncProto$DeleteProfile.class) {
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

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$DeleteProfileOrBuilder
    public String getProfileIccid() {
        return this.profileIccid_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$DeleteProfileOrBuilder
    public ByteString getProfileIccidBytes() {
        return ByteString.copyFromUtf8(this.profileIccid_);
    }

    public static Builder newBuilder(LPASyncProto$DeleteProfile lPASyncProto$DeleteProfile) {
        return DEFAULT_INSTANCE.createBuilder(lPASyncProto$DeleteProfile);
    }

    public static LPASyncProto$DeleteProfile parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$DeleteProfile) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$DeleteProfile parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$DeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static LPASyncProto$DeleteProfile parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LPASyncProto$DeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static LPASyncProto$DeleteProfile parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$DeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LPASyncProto$DeleteProfile parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LPASyncProto$DeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LPASyncProto$DeleteProfile parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$DeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LPASyncProto$DeleteProfile parseFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$DeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$DeleteProfile parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$DeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$DeleteProfile parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LPASyncProto$DeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LPASyncProto$DeleteProfile parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$DeleteProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
