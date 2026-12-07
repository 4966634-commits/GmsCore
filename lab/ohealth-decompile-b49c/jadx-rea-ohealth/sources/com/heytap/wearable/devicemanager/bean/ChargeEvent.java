package com.heytap.wearable.devicemanager.bean;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class ChargeEvent {

    /* renamed from: com.heytap.wearable.devicemanager.bean.ChargeEvent$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public enum CHARGE_CID implements Internal.EnumLite {
        CHARGE_CID_DEFAULT(0),
        CHARGE_CID_FULL(76),
        UNRECOGNIZED(-1);

        public static final int CHARGE_CID_DEFAULT_VALUE = 0;
        public static final int CHARGE_CID_FULL_VALUE = 76;
        private static final Internal.EnumLiteMap<CHARGE_CID> internalValueMap = new Internal.EnumLiteMap<CHARGE_CID>() { // from class: com.heytap.wearable.devicemanager.bean.ChargeEvent.CHARGE_CID.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public CHARGE_CID findValueByNumber(int i) {
                return CHARGE_CID.forNumber(i);
            }
        };
        private final int value;

        public static final class CHARGE_CIDVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new CHARGE_CIDVerifier();

            private CHARGE_CIDVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return CHARGE_CID.forNumber(i) != null;
            }
        }

        CHARGE_CID(int i) {
            this.value = i;
        }

        public static CHARGE_CID forNumber(int i) {
            if (i == 0) {
                return CHARGE_CID_DEFAULT;
            }
            if (i != 76) {
                return null;
            }
            return CHARGE_CID_FULL;
        }

        public static Internal.EnumLiteMap<CHARGE_CID> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return CHARGE_CIDVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static CHARGE_CID valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum FINISH_STATUS implements Internal.EnumLite {
        FINISH_OK(0),
        FINISH_HIGH_TEM(1),
        FINISH_PORT_ERROR(2),
        UNRECOGNIZED(-1);

        public static final int FINISH_HIGH_TEM_VALUE = 1;
        public static final int FINISH_OK_VALUE = 0;
        public static final int FINISH_PORT_ERROR_VALUE = 2;
        private static final Internal.EnumLiteMap<FINISH_STATUS> internalValueMap = new Internal.EnumLiteMap<FINISH_STATUS>() { // from class: com.heytap.wearable.devicemanager.bean.ChargeEvent.FINISH_STATUS.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public FINISH_STATUS findValueByNumber(int i) {
                return FINISH_STATUS.forNumber(i);
            }
        };
        private final int value;

        public static final class FINISH_STATUSVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new FINISH_STATUSVerifier();

            private FINISH_STATUSVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return FINISH_STATUS.forNumber(i) != null;
            }
        }

        FINISH_STATUS(int i) {
            this.value = i;
        }

        public static FINISH_STATUS forNumber(int i) {
            if (i == 0) {
                return FINISH_OK;
            }
            if (i == 1) {
                return FINISH_HIGH_TEM;
            }
            if (i != 2) {
                return null;
            }
            return FINISH_PORT_ERROR;
        }

        public static Internal.EnumLiteMap<FINISH_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return FINISH_STATUSVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static FINISH_STATUS valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class charge extends GeneratedMessageLite<charge, Builder> implements chargeOrBuilder {
        public static final int CHARGE_TIME_FIELD_NUMBER = 4;
        private static final charge DEFAULT_INSTANCE;
        public static final int DEVICE_NAME_FIELD_NUMBER = 2;
        public static final int DEVICE_TYPE_FIELD_NUMBER = 1;
        public static final int FINISHSTATUS_FIELD_NUMBER = 5;
        private static volatile Parser<charge> PARSER = null;
        public static final int VOOC_FIELD_NUMBER = 3;
        private int chargeTime_;
        private String deviceName_ = "";
        private int deviceType_;
        private int finishStatus_;
        private boolean vooc_;

        public static final class Builder extends GeneratedMessageLite.Builder<charge, Builder> implements chargeOrBuilder {
            public Builder clearChargeTime() {
                copyOnWrite();
                ((charge) this.instance).clearChargeTime();
                return this;
            }

            public Builder clearDeviceName() {
                copyOnWrite();
                ((charge) this.instance).clearDeviceName();
                return this;
            }

            public Builder clearDeviceType() {
                copyOnWrite();
                ((charge) this.instance).clearDeviceType();
                return this;
            }

            public Builder clearFinishStatus() {
                copyOnWrite();
                ((charge) this.instance).clearFinishStatus();
                return this;
            }

            public Builder clearVooc() {
                copyOnWrite();
                ((charge) this.instance).clearVooc();
                return this;
            }

            @Override // com.heytap.wearable.devicemanager.bean.ChargeEvent.chargeOrBuilder
            public int getChargeTime() {
                return ((charge) this.instance).getChargeTime();
            }

            @Override // com.heytap.wearable.devicemanager.bean.ChargeEvent.chargeOrBuilder
            public String getDeviceName() {
                return ((charge) this.instance).getDeviceName();
            }

            @Override // com.heytap.wearable.devicemanager.bean.ChargeEvent.chargeOrBuilder
            public ByteString getDeviceNameBytes() {
                return ((charge) this.instance).getDeviceNameBytes();
            }

            @Override // com.heytap.wearable.devicemanager.bean.ChargeEvent.chargeOrBuilder
            public int getDeviceType() {
                return ((charge) this.instance).getDeviceType();
            }

            @Override // com.heytap.wearable.devicemanager.bean.ChargeEvent.chargeOrBuilder
            public int getFinishStatus() {
                return ((charge) this.instance).getFinishStatus();
            }

            @Override // com.heytap.wearable.devicemanager.bean.ChargeEvent.chargeOrBuilder
            public boolean getVooc() {
                return ((charge) this.instance).getVooc();
            }

            public Builder setChargeTime(int i) {
                copyOnWrite();
                ((charge) this.instance).setChargeTime(i);
                return this;
            }

            public Builder setDeviceName(String str) {
                copyOnWrite();
                ((charge) this.instance).setDeviceName(str);
                return this;
            }

            public Builder setDeviceNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((charge) this.instance).setDeviceNameBytes(byteString);
                return this;
            }

            public Builder setDeviceType(int i) {
                copyOnWrite();
                ((charge) this.instance).setDeviceType(i);
                return this;
            }

            public Builder setFinishStatus(int i) {
                copyOnWrite();
                ((charge) this.instance).setFinishStatus(i);
                return this;
            }

            public Builder setVooc(boolean z) {
                copyOnWrite();
                ((charge) this.instance).setVooc(z);
                return this;
            }

            private Builder() {
                super(charge.DEFAULT_INSTANCE);
            }
        }

        static {
            charge chargeVar = new charge();
            DEFAULT_INSTANCE = chargeVar;
            GeneratedMessageLite.registerDefaultInstance(charge.class, chargeVar);
        }

        private charge() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearChargeTime() {
            this.chargeTime_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeviceName() {
            this.deviceName_ = getDefaultInstance().getDeviceName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeviceType() {
            this.deviceType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFinishStatus() {
            this.finishStatus_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVooc() {
            this.vooc_ = false;
        }

        public static charge getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static charge parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (charge) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static charge parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (charge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<charge> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChargeTime(int i) {
            this.chargeTime_ = i;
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
        public void setDeviceType(int i) {
            this.deviceType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFinishStatus(int i) {
            this.finishStatus_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVooc(boolean z) {
            this.vooc_ = z;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new charge();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003\u0007\u0004\u0004\u0005\u0004", new Object[]{"deviceType_", "deviceName_", "vooc_", "chargeTime_", "finishStatus_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<charge> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (charge.class) {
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

        @Override // com.heytap.wearable.devicemanager.bean.ChargeEvent.chargeOrBuilder
        public int getChargeTime() {
            return this.chargeTime_;
        }

        @Override // com.heytap.wearable.devicemanager.bean.ChargeEvent.chargeOrBuilder
        public String getDeviceName() {
            return this.deviceName_;
        }

        @Override // com.heytap.wearable.devicemanager.bean.ChargeEvent.chargeOrBuilder
        public ByteString getDeviceNameBytes() {
            return ByteString.copyFromUtf8(this.deviceName_);
        }

        @Override // com.heytap.wearable.devicemanager.bean.ChargeEvent.chargeOrBuilder
        public int getDeviceType() {
            return this.deviceType_;
        }

        @Override // com.heytap.wearable.devicemanager.bean.ChargeEvent.chargeOrBuilder
        public int getFinishStatus() {
            return this.finishStatus_;
        }

        @Override // com.heytap.wearable.devicemanager.bean.ChargeEvent.chargeOrBuilder
        public boolean getVooc() {
            return this.vooc_;
        }

        public static Builder newBuilder(charge chargeVar) {
            return DEFAULT_INSTANCE.createBuilder(chargeVar);
        }

        public static charge parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (charge) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static charge parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (charge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static charge parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (charge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static charge parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (charge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static charge parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (charge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static charge parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (charge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static charge parseFrom(InputStream inputStream) throws IOException {
            return (charge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static charge parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (charge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static charge parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (charge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static charge parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (charge) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface chargeOrBuilder extends MessageLiteOrBuilder {
        int getChargeTime();

        String getDeviceName();

        ByteString getDeviceNameBytes();

        int getDeviceType();

        int getFinishStatus();

        boolean getVooc();
    }

    private ChargeEvent() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
