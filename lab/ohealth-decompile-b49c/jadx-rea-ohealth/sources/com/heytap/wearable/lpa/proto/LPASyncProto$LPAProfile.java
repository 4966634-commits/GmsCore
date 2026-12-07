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
public final class LPASyncProto$LPAProfile extends GeneratedMessageLite<LPASyncProto$LPAProfile, Builder> implements LPASyncProto$LPAProfileOrBuilder {
    private static final LPASyncProto$LPAProfile DEFAULT_INSTANCE;
    private static volatile Parser<LPASyncProto$LPAProfile> PARSER = null;
    public static final int PROFILE_ACTIVE_FIELD_NUMBER = 2;
    public static final int PROFILE_AID_FIELD_NUMBER = 3;
    public static final int PROFILE_ICCID_FIELD_NUMBER = 1;
    public static final int PROFILE_IMSI_FIELD_NUMBER = 4;
    public static final int PROFILE_NAME_FIELD_NUMBER = 5;
    public static final int PROFILE_NICKNAME_FIELD_NUMBER = 6;
    public static final int PROVIDER_NAME_FIELD_NUMBER = 7;
    private int profileActive_;
    private String profileIccid_ = "";
    private String profileAid_ = "";
    private String profileImsi_ = "";
    private String profileName_ = "";
    private String profileNickname_ = "";
    private String providerName_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<LPASyncProto$LPAProfile, Builder> implements LPASyncProto$LPAProfileOrBuilder {
        public Builder clearProfileActive() {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).clearProfileActive();
            return this;
        }

        public Builder clearProfileAid() {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).clearProfileAid();
            return this;
        }

        public Builder clearProfileIccid() {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).clearProfileIccid();
            return this;
        }

        public Builder clearProfileImsi() {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).clearProfileImsi();
            return this;
        }

        public Builder clearProfileName() {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).clearProfileName();
            return this;
        }

        public Builder clearProfileNickname() {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).clearProfileNickname();
            return this;
        }

        public Builder clearProviderName() {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).clearProviderName();
            return this;
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
        public int getProfileActive() {
            return ((LPASyncProto$LPAProfile) this.instance).getProfileActive();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
        public String getProfileAid() {
            return ((LPASyncProto$LPAProfile) this.instance).getProfileAid();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
        public ByteString getProfileAidBytes() {
            return ((LPASyncProto$LPAProfile) this.instance).getProfileAidBytes();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
        public String getProfileIccid() {
            return ((LPASyncProto$LPAProfile) this.instance).getProfileIccid();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
        public ByteString getProfileIccidBytes() {
            return ((LPASyncProto$LPAProfile) this.instance).getProfileIccidBytes();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
        public String getProfileImsi() {
            return ((LPASyncProto$LPAProfile) this.instance).getProfileImsi();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
        public ByteString getProfileImsiBytes() {
            return ((LPASyncProto$LPAProfile) this.instance).getProfileImsiBytes();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
        public String getProfileName() {
            return ((LPASyncProto$LPAProfile) this.instance).getProfileName();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
        public ByteString getProfileNameBytes() {
            return ((LPASyncProto$LPAProfile) this.instance).getProfileNameBytes();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
        public String getProfileNickname() {
            return ((LPASyncProto$LPAProfile) this.instance).getProfileNickname();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
        public ByteString getProfileNicknameBytes() {
            return ((LPASyncProto$LPAProfile) this.instance).getProfileNicknameBytes();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
        public String getProviderName() {
            return ((LPASyncProto$LPAProfile) this.instance).getProviderName();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
        public ByteString getProviderNameBytes() {
            return ((LPASyncProto$LPAProfile) this.instance).getProviderNameBytes();
        }

        public Builder setProfileActive(int i) {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).setProfileActive(i);
            return this;
        }

        public Builder setProfileAid(String str) {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).setProfileAid(str);
            return this;
        }

        public Builder setProfileAidBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).setProfileAidBytes(byteString);
            return this;
        }

        public Builder setProfileIccid(String str) {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).setProfileIccid(str);
            return this;
        }

        public Builder setProfileIccidBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).setProfileIccidBytes(byteString);
            return this;
        }

        public Builder setProfileImsi(String str) {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).setProfileImsi(str);
            return this;
        }

        public Builder setProfileImsiBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).setProfileImsiBytes(byteString);
            return this;
        }

        public Builder setProfileName(String str) {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).setProfileName(str);
            return this;
        }

        public Builder setProfileNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).setProfileNameBytes(byteString);
            return this;
        }

        public Builder setProfileNickname(String str) {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).setProfileNickname(str);
            return this;
        }

        public Builder setProfileNicknameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).setProfileNicknameBytes(byteString);
            return this;
        }

        public Builder setProviderName(String str) {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).setProviderName(str);
            return this;
        }

        public Builder setProviderNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LPASyncProto$LPAProfile) this.instance).setProviderNameBytes(byteString);
            return this;
        }

        private Builder() {
            super(LPASyncProto$LPAProfile.DEFAULT_INSTANCE);
        }
    }

    static {
        LPASyncProto$LPAProfile lPASyncProto$LPAProfile = new LPASyncProto$LPAProfile();
        DEFAULT_INSTANCE = lPASyncProto$LPAProfile;
        GeneratedMessageLite.registerDefaultInstance(LPASyncProto$LPAProfile.class, lPASyncProto$LPAProfile);
    }

    private LPASyncProto$LPAProfile() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProfileActive() {
        this.profileActive_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProfileAid() {
        this.profileAid_ = getDefaultInstance().getProfileAid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProfileIccid() {
        this.profileIccid_ = getDefaultInstance().getProfileIccid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProfileImsi() {
        this.profileImsi_ = getDefaultInstance().getProfileImsi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProfileName() {
        this.profileName_ = getDefaultInstance().getProfileName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProfileNickname() {
        this.profileNickname_ = getDefaultInstance().getProfileNickname();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProviderName() {
        this.providerName_ = getDefaultInstance().getProviderName();
    }

    public static LPASyncProto$LPAProfile getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static LPASyncProto$LPAProfile parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$LPAProfile) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$LPAProfile parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LPASyncProto$LPAProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<LPASyncProto$LPAProfile> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProfileActive(int i) {
        this.profileActive_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProfileAid(String str) {
        str.getClass();
        this.profileAid_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProfileAidBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.profileAid_ = byteString.toStringUtf8();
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
    public void setProfileImsi(String str) {
        str.getClass();
        this.profileImsi_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProfileImsiBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.profileImsi_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProfileName(String str) {
        str.getClass();
        this.profileName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProfileNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.profileName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProfileNickname(String str) {
        str.getClass();
        this.profileNickname_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProfileNicknameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.profileNickname_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProviderName(String str) {
        str.getClass();
        this.providerName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProviderNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.providerName_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = rpa.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new LPASyncProto$LPAProfile();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ", new Object[]{"profileIccid_", "profileActive_", "profileAid_", "profileImsi_", "profileName_", "profileNickname_", "providerName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LPASyncProto$LPAProfile> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (LPASyncProto$LPAProfile.class) {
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

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
    public int getProfileActive() {
        return this.profileActive_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
    public String getProfileAid() {
        return this.profileAid_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
    public ByteString getProfileAidBytes() {
        return ByteString.copyFromUtf8(this.profileAid_);
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
    public String getProfileIccid() {
        return this.profileIccid_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
    public ByteString getProfileIccidBytes() {
        return ByteString.copyFromUtf8(this.profileIccid_);
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
    public String getProfileImsi() {
        return this.profileImsi_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
    public ByteString getProfileImsiBytes() {
        return ByteString.copyFromUtf8(this.profileImsi_);
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
    public String getProfileName() {
        return this.profileName_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
    public ByteString getProfileNameBytes() {
        return ByteString.copyFromUtf8(this.profileName_);
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
    public String getProfileNickname() {
        return this.profileNickname_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
    public ByteString getProfileNicknameBytes() {
        return ByteString.copyFromUtf8(this.profileNickname_);
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
    public String getProviderName() {
        return this.providerName_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfileOrBuilder
    public ByteString getProviderNameBytes() {
        return ByteString.copyFromUtf8(this.providerName_);
    }

    public static Builder newBuilder(LPASyncProto$LPAProfile lPASyncProto$LPAProfile) {
        return DEFAULT_INSTANCE.createBuilder(lPASyncProto$LPAProfile);
    }

    public static LPASyncProto$LPAProfile parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$LPAProfile) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$LPAProfile parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$LPAProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static LPASyncProto$LPAProfile parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LPASyncProto$LPAProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static LPASyncProto$LPAProfile parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$LPAProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LPASyncProto$LPAProfile parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LPASyncProto$LPAProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LPASyncProto$LPAProfile parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$LPAProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LPASyncProto$LPAProfile parseFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$LPAProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$LPAProfile parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$LPAProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$LPAProfile parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LPASyncProto$LPAProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LPASyncProto$LPAProfile parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$LPAProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
