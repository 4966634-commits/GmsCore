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
public final class LPASyncProto$ADDProfile extends GeneratedMessageLite<LPASyncProto$ADDProfile, Builder> implements LPASyncProto$ADDProfileOrBuilder {
    public static final int ACTIVATE_CODE_FIELD_NUMBER = 1;
    public static final int CONFIRMATION_CODE_FIELD_NUMBER = 2;
    private static final LPASyncProto$ADDProfile DEFAULT_INSTANCE;
    private static volatile Parser<LPASyncProto$ADDProfile> PARSER;
    private String activateCode_ = "";
    private String confirmationCode_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<LPASyncProto$ADDProfile, Builder> implements LPASyncProto$ADDProfileOrBuilder {
        public Builder clearActivateCode() {
            copyOnWrite();
            ((LPASyncProto$ADDProfile) this.instance).clearActivateCode();
            return this;
        }

        public Builder clearConfirmationCode() {
            copyOnWrite();
            ((LPASyncProto$ADDProfile) this.instance).clearConfirmationCode();
            return this;
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$ADDProfileOrBuilder
        public String getActivateCode() {
            return ((LPASyncProto$ADDProfile) this.instance).getActivateCode();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$ADDProfileOrBuilder
        public ByteString getActivateCodeBytes() {
            return ((LPASyncProto$ADDProfile) this.instance).getActivateCodeBytes();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$ADDProfileOrBuilder
        public String getConfirmationCode() {
            return ((LPASyncProto$ADDProfile) this.instance).getConfirmationCode();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$ADDProfileOrBuilder
        public ByteString getConfirmationCodeBytes() {
            return ((LPASyncProto$ADDProfile) this.instance).getConfirmationCodeBytes();
        }

        public Builder setActivateCode(String str) {
            copyOnWrite();
            ((LPASyncProto$ADDProfile) this.instance).setActivateCode(str);
            return this;
        }

        public Builder setActivateCodeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LPASyncProto$ADDProfile) this.instance).setActivateCodeBytes(byteString);
            return this;
        }

        public Builder setConfirmationCode(String str) {
            copyOnWrite();
            ((LPASyncProto$ADDProfile) this.instance).setConfirmationCode(str);
            return this;
        }

        public Builder setConfirmationCodeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LPASyncProto$ADDProfile) this.instance).setConfirmationCodeBytes(byteString);
            return this;
        }

        private Builder() {
            super(LPASyncProto$ADDProfile.DEFAULT_INSTANCE);
        }
    }

    static {
        LPASyncProto$ADDProfile lPASyncProto$ADDProfile = new LPASyncProto$ADDProfile();
        DEFAULT_INSTANCE = lPASyncProto$ADDProfile;
        GeneratedMessageLite.registerDefaultInstance(LPASyncProto$ADDProfile.class, lPASyncProto$ADDProfile);
    }

    private LPASyncProto$ADDProfile() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearActivateCode() {
        this.activateCode_ = getDefaultInstance().getActivateCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConfirmationCode() {
        this.confirmationCode_ = getDefaultInstance().getConfirmationCode();
    }

    public static LPASyncProto$ADDProfile getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static LPASyncProto$ADDProfile parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$ADDProfile) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$ADDProfile parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LPASyncProto$ADDProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<LPASyncProto$ADDProfile> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActivateCode(String str) {
        str.getClass();
        this.activateCode_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActivateCodeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.activateCode_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConfirmationCode(String str) {
        str.getClass();
        this.confirmationCode_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConfirmationCodeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.confirmationCode_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = rpa.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new LPASyncProto$ADDProfile();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"activateCode_", "confirmationCode_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LPASyncProto$ADDProfile> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (LPASyncProto$ADDProfile.class) {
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

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$ADDProfileOrBuilder
    public String getActivateCode() {
        return this.activateCode_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$ADDProfileOrBuilder
    public ByteString getActivateCodeBytes() {
        return ByteString.copyFromUtf8(this.activateCode_);
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$ADDProfileOrBuilder
    public String getConfirmationCode() {
        return this.confirmationCode_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$ADDProfileOrBuilder
    public ByteString getConfirmationCodeBytes() {
        return ByteString.copyFromUtf8(this.confirmationCode_);
    }

    public static Builder newBuilder(LPASyncProto$ADDProfile lPASyncProto$ADDProfile) {
        return DEFAULT_INSTANCE.createBuilder(lPASyncProto$ADDProfile);
    }

    public static LPASyncProto$ADDProfile parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$ADDProfile) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$ADDProfile parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$ADDProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static LPASyncProto$ADDProfile parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LPASyncProto$ADDProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static LPASyncProto$ADDProfile parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$ADDProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LPASyncProto$ADDProfile parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LPASyncProto$ADDProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LPASyncProto$ADDProfile parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$ADDProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LPASyncProto$ADDProfile parseFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$ADDProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$ADDProfile parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$ADDProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$ADDProfile parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LPASyncProto$ADDProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LPASyncProto$ADDProfile parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$ADDProfile) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
