package com.op.proto;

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
public final class FindPhoneProto {

    /* renamed from: com.op.proto.FindPhoneProto$1, reason: invalid class name */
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

    public static final class FindPhone extends GeneratedMessageLite<FindPhone, Builder> implements FindPhoneOrBuilder {
        private static final FindPhone DEFAULT_INSTANCE;
        public static final int ERROR_CODE_FIELD_NUMBER = 1;
        private static volatile Parser<FindPhone> PARSER;
        private int errorCode_;

        public static final class Builder extends GeneratedMessageLite.Builder<FindPhone, Builder> implements FindPhoneOrBuilder {
            public Builder clearErrorCode() {
                copyOnWrite();
                ((FindPhone) this.instance).clearErrorCode();
                return this;
            }

            @Override // com.op.proto.FindPhoneProto.FindPhoneOrBuilder
            public int getErrorCode() {
                return ((FindPhone) this.instance).getErrorCode();
            }

            public Builder setErrorCode(int i) {
                copyOnWrite();
                ((FindPhone) this.instance).setErrorCode(i);
                return this;
            }

            private Builder() {
                super(FindPhone.DEFAULT_INSTANCE);
            }
        }

        static {
            FindPhone findPhone = new FindPhone();
            DEFAULT_INSTANCE = findPhone;
            GeneratedMessageLite.registerDefaultInstance(FindPhone.class, findPhone);
        }

        private FindPhone() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearErrorCode() {
            this.errorCode_ = 0;
        }

        public static FindPhone getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static FindPhone parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (FindPhone) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FindPhone parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (FindPhone) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<FindPhone> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setErrorCode(int i) {
            this.errorCode_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new FindPhone();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004", new Object[]{"errorCode_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FindPhone> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (FindPhone.class) {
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

        @Override // com.op.proto.FindPhoneProto.FindPhoneOrBuilder
        public int getErrorCode() {
            return this.errorCode_;
        }

        public static Builder newBuilder(FindPhone findPhone) {
            return DEFAULT_INSTANCE.createBuilder(findPhone);
        }

        public static FindPhone parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FindPhone) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static FindPhone parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FindPhone) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static FindPhone parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (FindPhone) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static FindPhone parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FindPhone) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static FindPhone parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (FindPhone) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static FindPhone parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FindPhone) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static FindPhone parseFrom(InputStream inputStream) throws IOException {
            return (FindPhone) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FindPhone parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FindPhone) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static FindPhone parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (FindPhone) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static FindPhone parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FindPhone) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public enum FindPhoneCid implements Internal.EnumLite {
        CMD_ID_UNDEFINED(0),
        CMD_ID_PLAY_RING(15),
        CMD_ID_START_RINGTONE(112),
        CMD_ID_STOP_RINGTONE(113),
        UNRECOGNIZED(-1);

        public static final int CMD_ID_PLAY_RING_VALUE = 15;
        public static final int CMD_ID_START_RINGTONE_VALUE = 112;
        public static final int CMD_ID_STOP_RINGTONE_VALUE = 113;
        public static final int CMD_ID_UNDEFINED_VALUE = 0;
        private static final Internal.EnumLiteMap<FindPhoneCid> internalValueMap = new Internal.EnumLiteMap<FindPhoneCid>() { // from class: com.op.proto.FindPhoneProto.FindPhoneCid.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public FindPhoneCid findValueByNumber(int i) {
                return FindPhoneCid.forNumber(i);
            }
        };
        private final int value;

        public static final class FindPhoneCidVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new FindPhoneCidVerifier();

            private FindPhoneCidVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return FindPhoneCid.forNumber(i) != null;
            }
        }

        FindPhoneCid(int i) {
            this.value = i;
        }

        public static FindPhoneCid forNumber(int i) {
            if (i == 0) {
                return CMD_ID_UNDEFINED;
            }
            if (i == 15) {
                return CMD_ID_PLAY_RING;
            }
            if (i == 112) {
                return CMD_ID_START_RINGTONE;
            }
            if (i != 113) {
                return null;
            }
            return CMD_ID_STOP_RINGTONE;
        }

        public static Internal.EnumLiteMap<FindPhoneCid> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return FindPhoneCidVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static FindPhoneCid valueOf(int i) {
            return forNumber(i);
        }
    }

    public interface FindPhoneOrBuilder extends MessageLiteOrBuilder {
        int getErrorCode();
    }

    public enum FindPhoneSid implements Internal.EnumLite {
        SERVICE_ID_UNDEFINED(0),
        SERVICE_ID_FIND_PHONE(1),
        UNRECOGNIZED(-1);

        public static final int SERVICE_ID_FIND_PHONE_VALUE = 1;
        public static final int SERVICE_ID_UNDEFINED_VALUE = 0;
        private static final Internal.EnumLiteMap<FindPhoneSid> internalValueMap = new Internal.EnumLiteMap<FindPhoneSid>() { // from class: com.op.proto.FindPhoneProto.FindPhoneSid.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public FindPhoneSid findValueByNumber(int i) {
                return FindPhoneSid.forNumber(i);
            }
        };
        private final int value;

        public static final class FindPhoneSidVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new FindPhoneSidVerifier();

            private FindPhoneSidVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return FindPhoneSid.forNumber(i) != null;
            }
        }

        FindPhoneSid(int i) {
            this.value = i;
        }

        public static FindPhoneSid forNumber(int i) {
            if (i == 0) {
                return SERVICE_ID_UNDEFINED;
            }
            if (i != 1) {
                return null;
            }
            return SERVICE_ID_FIND_PHONE;
        }

        public static Internal.EnumLiteMap<FindPhoneSid> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return FindPhoneSidVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static FindPhoneSid valueOf(int i) {
            return forNumber(i);
        }
    }

    private FindPhoneProto() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
