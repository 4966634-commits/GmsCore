package com.heytap.health.protocol.cardiovascular;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.oz2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class CardiovascularProto$UserBodyInfoV1 extends GeneratedMessageLite<CardiovascularProto$UserBodyInfoV1, Builder> implements CardiovascularProto$UserBodyInfoV1OrBuilder {
    public static final int AGE_FIELD_NUMBER = 5;
    private static final CardiovascularProto$UserBodyInfoV1 DEFAULT_INSTANCE;
    public static final int DEVICENAME_FIELD_NUMBER = 1;
    public static final int HEIGHT_FIELD_NUMBER = 4;
    private static volatile Parser<CardiovascularProto$UserBodyInfoV1> PARSER = null;
    public static final int SEX_FIELD_NUMBER = 2;
    public static final int WEIGHT_FIELD_NUMBER = 3;
    private int age_;
    private String deviceName_ = "";
    private float height_;
    private int sex_;
    private float weight_;

    public static final class Builder extends GeneratedMessageLite.Builder<CardiovascularProto$UserBodyInfoV1, Builder> implements CardiovascularProto$UserBodyInfoV1OrBuilder {
        public Builder clearAge() {
            copyOnWrite();
            ((CardiovascularProto$UserBodyInfoV1) this.instance).clearAge();
            return this;
        }

        public Builder clearDeviceName() {
            copyOnWrite();
            ((CardiovascularProto$UserBodyInfoV1) this.instance).clearDeviceName();
            return this;
        }

        public Builder clearHeight() {
            copyOnWrite();
            ((CardiovascularProto$UserBodyInfoV1) this.instance).clearHeight();
            return this;
        }

        public Builder clearSex() {
            copyOnWrite();
            ((CardiovascularProto$UserBodyInfoV1) this.instance).clearSex();
            return this;
        }

        public Builder clearWeight() {
            copyOnWrite();
            ((CardiovascularProto$UserBodyInfoV1) this.instance).clearWeight();
            return this;
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$UserBodyInfoV1OrBuilder
        public int getAge() {
            return ((CardiovascularProto$UserBodyInfoV1) this.instance).getAge();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$UserBodyInfoV1OrBuilder
        public String getDeviceName() {
            return ((CardiovascularProto$UserBodyInfoV1) this.instance).getDeviceName();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$UserBodyInfoV1OrBuilder
        public ByteString getDeviceNameBytes() {
            return ((CardiovascularProto$UserBodyInfoV1) this.instance).getDeviceNameBytes();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$UserBodyInfoV1OrBuilder
        public float getHeight() {
            return ((CardiovascularProto$UserBodyInfoV1) this.instance).getHeight();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$UserBodyInfoV1OrBuilder
        public int getSex() {
            return ((CardiovascularProto$UserBodyInfoV1) this.instance).getSex();
        }

        @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$UserBodyInfoV1OrBuilder
        public float getWeight() {
            return ((CardiovascularProto$UserBodyInfoV1) this.instance).getWeight();
        }

        public Builder setAge(int i) {
            copyOnWrite();
            ((CardiovascularProto$UserBodyInfoV1) this.instance).setAge(i);
            return this;
        }

        public Builder setDeviceName(String str) {
            copyOnWrite();
            ((CardiovascularProto$UserBodyInfoV1) this.instance).setDeviceName(str);
            return this;
        }

        public Builder setDeviceNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((CardiovascularProto$UserBodyInfoV1) this.instance).setDeviceNameBytes(byteString);
            return this;
        }

        public Builder setHeight(float f) {
            copyOnWrite();
            ((CardiovascularProto$UserBodyInfoV1) this.instance).setHeight(f);
            return this;
        }

        public Builder setSex(int i) {
            copyOnWrite();
            ((CardiovascularProto$UserBodyInfoV1) this.instance).setSex(i);
            return this;
        }

        public Builder setWeight(float f) {
            copyOnWrite();
            ((CardiovascularProto$UserBodyInfoV1) this.instance).setWeight(f);
            return this;
        }

        private Builder() {
            super(CardiovascularProto$UserBodyInfoV1.DEFAULT_INSTANCE);
        }
    }

    static {
        CardiovascularProto$UserBodyInfoV1 cardiovascularProto$UserBodyInfoV1 = new CardiovascularProto$UserBodyInfoV1();
        DEFAULT_INSTANCE = cardiovascularProto$UserBodyInfoV1;
        GeneratedMessageLite.registerDefaultInstance(CardiovascularProto$UserBodyInfoV1.class, cardiovascularProto$UserBodyInfoV1);
    }

    private CardiovascularProto$UserBodyInfoV1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAge() {
        this.age_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceName() {
        this.deviceName_ = getDefaultInstance().getDeviceName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHeight() {
        this.height_ = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSex() {
        this.sex_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWeight() {
        this.weight_ = 0.0f;
    }

    public static CardiovascularProto$UserBodyInfoV1 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static CardiovascularProto$UserBodyInfoV1 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$UserBodyInfoV1) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$UserBodyInfoV1 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (CardiovascularProto$UserBodyInfoV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<CardiovascularProto$UserBodyInfoV1> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAge(int i) {
        this.age_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceName(String str) {
        str.getClass();
        this.deviceName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.deviceName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeight(float f) {
        this.height_ = f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSex(int i) {
        this.sex_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWeight(float f) {
        this.weight_ = f;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = oz2.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new CardiovascularProto$UserBodyInfoV1();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\u0001\u0004\u0001\u0005\u0004", new Object[]{"deviceName_", "sex_", "weight_", "height_", "age_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<CardiovascularProto$UserBodyInfoV1> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (CardiovascularProto$UserBodyInfoV1.class) {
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

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$UserBodyInfoV1OrBuilder
    public int getAge() {
        return this.age_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$UserBodyInfoV1OrBuilder
    public String getDeviceName() {
        return this.deviceName_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$UserBodyInfoV1OrBuilder
    public ByteString getDeviceNameBytes() {
        return ByteString.copyFromUtf8(this.deviceName_);
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$UserBodyInfoV1OrBuilder
    public float getHeight() {
        return this.height_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$UserBodyInfoV1OrBuilder
    public int getSex() {
        return this.sex_;
    }

    @Override // com.heytap.health.protocol.cardiovascular.CardiovascularProto$UserBodyInfoV1OrBuilder
    public float getWeight() {
        return this.weight_;
    }

    public static Builder newBuilder(CardiovascularProto$UserBodyInfoV1 cardiovascularProto$UserBodyInfoV1) {
        return DEFAULT_INSTANCE.createBuilder(cardiovascularProto$UserBodyInfoV1);
    }

    public static CardiovascularProto$UserBodyInfoV1 parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$UserBodyInfoV1) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$UserBodyInfoV1 parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$UserBodyInfoV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static CardiovascularProto$UserBodyInfoV1 parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (CardiovascularProto$UserBodyInfoV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static CardiovascularProto$UserBodyInfoV1 parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$UserBodyInfoV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static CardiovascularProto$UserBodyInfoV1 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (CardiovascularProto$UserBodyInfoV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static CardiovascularProto$UserBodyInfoV1 parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CardiovascularProto$UserBodyInfoV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static CardiovascularProto$UserBodyInfoV1 parseFrom(InputStream inputStream) throws IOException {
        return (CardiovascularProto$UserBodyInfoV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CardiovascularProto$UserBodyInfoV1 parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$UserBodyInfoV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CardiovascularProto$UserBodyInfoV1 parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CardiovascularProto$UserBodyInfoV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static CardiovascularProto$UserBodyInfoV1 parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CardiovascularProto$UserBodyInfoV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
