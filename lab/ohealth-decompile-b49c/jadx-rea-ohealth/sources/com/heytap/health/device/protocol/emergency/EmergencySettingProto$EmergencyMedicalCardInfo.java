package com.heytap.health.device.protocol.emergency;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.tv6;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class EmergencySettingProto$EmergencyMedicalCardInfo extends GeneratedMessageLite<EmergencySettingProto$EmergencyMedicalCardInfo, Builder> implements EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder {
    public static final int ALLERGICREACTION_FIELD_NUMBER = 8;
    public static final int BIRTHDAY_FIELD_NUMBER = 3;
    public static final int BLOODTYPE_FIELD_NUMBER = 6;
    private static final EmergencySettingProto$EmergencyMedicalCardInfo DEFAULT_INSTANCE;
    public static final int GENDER_FIELD_NUMBER = 2;
    public static final int HEIGHT_FIELD_NUMBER = 4;
    public static final int MEDICALHISTORY_FIELD_NUMBER = 7;
    public static final int MEDICINE_FIELD_NUMBER = 9;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile Parser<EmergencySettingProto$EmergencyMedicalCardInfo> PARSER = null;
    public static final int WEIGHT_FIELD_NUMBER = 5;
    private int birthday_;
    private int bloodType_;
    private int gender_;
    private int height_;
    private int weight_;
    private String name_ = "";
    private String medicalHistory_ = "";
    private String allergicReaction_ = "";
    private String medicine_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<EmergencySettingProto$EmergencyMedicalCardInfo, Builder> implements EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder {
        public Builder clearAllergicReaction() {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).clearAllergicReaction();
            return this;
        }

        public Builder clearBirthday() {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).clearBirthday();
            return this;
        }

        public Builder clearBloodType() {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).clearBloodType();
            return this;
        }

        public Builder clearGender() {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).clearGender();
            return this;
        }

        public Builder clearHeight() {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).clearHeight();
            return this;
        }

        public Builder clearMedicalHistory() {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).clearMedicalHistory();
            return this;
        }

        public Builder clearMedicine() {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).clearMedicine();
            return this;
        }

        public Builder clearName() {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).clearName();
            return this;
        }

        public Builder clearWeight() {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).clearWeight();
            return this;
        }

        @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
        public String getAllergicReaction() {
            return ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).getAllergicReaction();
        }

        @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
        public ByteString getAllergicReactionBytes() {
            return ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).getAllergicReactionBytes();
        }

        @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
        public int getBirthday() {
            return ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).getBirthday();
        }

        @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
        public int getBloodType() {
            return ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).getBloodType();
        }

        @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
        public int getGender() {
            return ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).getGender();
        }

        @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
        public int getHeight() {
            return ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).getHeight();
        }

        @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
        public String getMedicalHistory() {
            return ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).getMedicalHistory();
        }

        @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
        public ByteString getMedicalHistoryBytes() {
            return ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).getMedicalHistoryBytes();
        }

        @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
        public String getMedicine() {
            return ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).getMedicine();
        }

        @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
        public ByteString getMedicineBytes() {
            return ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).getMedicineBytes();
        }

        @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
        public String getName() {
            return ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).getName();
        }

        @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
        public ByteString getNameBytes() {
            return ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).getNameBytes();
        }

        @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
        public int getWeight() {
            return ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).getWeight();
        }

        public Builder setAllergicReaction(String str) {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).setAllergicReaction(str);
            return this;
        }

        public Builder setAllergicReactionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).setAllergicReactionBytes(byteString);
            return this;
        }

        public Builder setBirthday(int i) {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).setBirthday(i);
            return this;
        }

        public Builder setBloodType(int i) {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).setBloodType(i);
            return this;
        }

        public Builder setGender(int i) {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).setGender(i);
            return this;
        }

        public Builder setHeight(int i) {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).setHeight(i);
            return this;
        }

        public Builder setMedicalHistory(String str) {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).setMedicalHistory(str);
            return this;
        }

        public Builder setMedicalHistoryBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).setMedicalHistoryBytes(byteString);
            return this;
        }

        public Builder setMedicine(String str) {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).setMedicine(str);
            return this;
        }

        public Builder setMedicineBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).setMedicineBytes(byteString);
            return this;
        }

        public Builder setName(String str) {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).setName(str);
            return this;
        }

        public Builder setNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).setNameBytes(byteString);
            return this;
        }

        public Builder setWeight(int i) {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyMedicalCardInfo) this.instance).setWeight(i);
            return this;
        }

        private Builder() {
            super(EmergencySettingProto$EmergencyMedicalCardInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        EmergencySettingProto$EmergencyMedicalCardInfo emergencySettingProto$EmergencyMedicalCardInfo = new EmergencySettingProto$EmergencyMedicalCardInfo();
        DEFAULT_INSTANCE = emergencySettingProto$EmergencyMedicalCardInfo;
        GeneratedMessageLite.registerDefaultInstance(EmergencySettingProto$EmergencyMedicalCardInfo.class, emergencySettingProto$EmergencyMedicalCardInfo);
    }

    private EmergencySettingProto$EmergencyMedicalCardInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAllergicReaction() {
        this.allergicReaction_ = getDefaultInstance().getAllergicReaction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBirthday() {
        this.birthday_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBloodType() {
        this.bloodType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGender() {
        this.gender_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHeight() {
        this.height_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMedicalHistory() {
        this.medicalHistory_ = getDefaultInstance().getMedicalHistory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMedicine() {
        this.medicine_ = getDefaultInstance().getMedicine();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWeight() {
        this.weight_ = 0;
    }

    public static EmergencySettingProto$EmergencyMedicalCardInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static EmergencySettingProto$EmergencyMedicalCardInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (EmergencySettingProto$EmergencyMedicalCardInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static EmergencySettingProto$EmergencyMedicalCardInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (EmergencySettingProto$EmergencyMedicalCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<EmergencySettingProto$EmergencyMedicalCardInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAllergicReaction(String str) {
        str.getClass();
        this.allergicReaction_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAllergicReactionBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.allergicReaction_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBirthday(int i) {
        this.birthday_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBloodType(int i) {
        this.bloodType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGender(int i) {
        this.gender_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeight(int i) {
        this.height_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMedicalHistory(String str) {
        str.getClass();
        this.medicalHistory_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMedicalHistoryBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.medicalHistory_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMedicine(String str) {
        str.getClass();
        this.medicine_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMedicineBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.medicine_ = byteString.toStringUtf8();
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
    public void setWeight(int i) {
        this.weight_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = tv6.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new EmergencySettingProto$EmergencyMedicalCardInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0000\u0001\t\t\u0000\u0000\u0000\u0001Ȉ\u0002\u000b\u0003\u000b\u0004\u000b\u0005\u000b\u0006\u000b\u0007Ȉ\bȈ\tȈ", new Object[]{"name_", "gender_", "birthday_", "height_", "weight_", "bloodType_", "medicalHistory_", "allergicReaction_", "medicine_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<EmergencySettingProto$EmergencyMedicalCardInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (EmergencySettingProto$EmergencyMedicalCardInfo.class) {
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

    @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
    public String getAllergicReaction() {
        return this.allergicReaction_;
    }

    @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
    public ByteString getAllergicReactionBytes() {
        return ByteString.copyFromUtf8(this.allergicReaction_);
    }

    @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
    public int getBirthday() {
        return this.birthday_;
    }

    @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
    public int getBloodType() {
        return this.bloodType_;
    }

    @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
    public int getGender() {
        return this.gender_;
    }

    @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
    public int getHeight() {
        return this.height_;
    }

    @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
    public String getMedicalHistory() {
        return this.medicalHistory_;
    }

    @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
    public ByteString getMedicalHistoryBytes() {
        return ByteString.copyFromUtf8(this.medicalHistory_);
    }

    @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
    public String getMedicine() {
        return this.medicine_;
    }

    @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
    public ByteString getMedicineBytes() {
        return ByteString.copyFromUtf8(this.medicine_);
    }

    @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
    public String getName() {
        return this.name_;
    }

    @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyMedicalCardInfoOrBuilder
    public int getWeight() {
        return this.weight_;
    }

    public static Builder newBuilder(EmergencySettingProto$EmergencyMedicalCardInfo emergencySettingProto$EmergencyMedicalCardInfo) {
        return DEFAULT_INSTANCE.createBuilder(emergencySettingProto$EmergencyMedicalCardInfo);
    }

    public static EmergencySettingProto$EmergencyMedicalCardInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EmergencySettingProto$EmergencyMedicalCardInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static EmergencySettingProto$EmergencyMedicalCardInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EmergencySettingProto$EmergencyMedicalCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static EmergencySettingProto$EmergencyMedicalCardInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (EmergencySettingProto$EmergencyMedicalCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static EmergencySettingProto$EmergencyMedicalCardInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EmergencySettingProto$EmergencyMedicalCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static EmergencySettingProto$EmergencyMedicalCardInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (EmergencySettingProto$EmergencyMedicalCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static EmergencySettingProto$EmergencyMedicalCardInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EmergencySettingProto$EmergencyMedicalCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static EmergencySettingProto$EmergencyMedicalCardInfo parseFrom(InputStream inputStream) throws IOException {
        return (EmergencySettingProto$EmergencyMedicalCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static EmergencySettingProto$EmergencyMedicalCardInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EmergencySettingProto$EmergencyMedicalCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static EmergencySettingProto$EmergencyMedicalCardInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (EmergencySettingProto$EmergencyMedicalCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static EmergencySettingProto$EmergencyMedicalCardInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EmergencySettingProto$EmergencyMedicalCardInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
