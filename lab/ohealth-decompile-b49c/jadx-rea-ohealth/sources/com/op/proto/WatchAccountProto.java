package com.op.proto;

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
public final class WatchAccountProto {

    /* renamed from: com.op.proto.WatchAccountProto$1, reason: invalid class name */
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

    public static final class AccountExpired extends GeneratedMessageLite<AccountExpired, Builder> implements AccountExpiredOrBuilder {
        private static final AccountExpired DEFAULT_INSTANCE;
        private static volatile Parser<AccountExpired> PARSER = null;
        public static final int TYPE_FIELD_NUMBER = 1;
        private int type_;

        public static final class Builder extends GeneratedMessageLite.Builder<AccountExpired, Builder> implements AccountExpiredOrBuilder {
            public Builder clearType() {
                copyOnWrite();
                ((AccountExpired) this.instance).clearType();
                return this;
            }

            @Override // com.op.proto.WatchAccountProto.AccountExpiredOrBuilder
            public int getType() {
                return ((AccountExpired) this.instance).getType();
            }

            public Builder setType(int i) {
                copyOnWrite();
                ((AccountExpired) this.instance).setType(i);
                return this;
            }

            private Builder() {
                super(AccountExpired.DEFAULT_INSTANCE);
            }
        }

        static {
            AccountExpired accountExpired = new AccountExpired();
            DEFAULT_INSTANCE = accountExpired;
            GeneratedMessageLite.registerDefaultInstance(AccountExpired.class, accountExpired);
        }

        private AccountExpired() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearType() {
            this.type_ = 0;
        }

        public static AccountExpired getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static AccountExpired parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AccountExpired) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AccountExpired parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (AccountExpired) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<AccountExpired> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setType(int i) {
            this.type_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new AccountExpired();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004", new Object[]{"type_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AccountExpired> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (AccountExpired.class) {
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

        @Override // com.op.proto.WatchAccountProto.AccountExpiredOrBuilder
        public int getType() {
            return this.type_;
        }

        public static Builder newBuilder(AccountExpired accountExpired) {
            return DEFAULT_INSTANCE.createBuilder(accountExpired);
        }

        public static AccountExpired parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AccountExpired) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AccountExpired parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AccountExpired) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static AccountExpired parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (AccountExpired) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static AccountExpired parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AccountExpired) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static AccountExpired parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (AccountExpired) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static AccountExpired parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AccountExpired) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static AccountExpired parseFrom(InputStream inputStream) throws IOException {
            return (AccountExpired) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AccountExpired parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AccountExpired) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AccountExpired parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AccountExpired) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static AccountExpired parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AccountExpired) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface AccountExpiredOrBuilder extends MessageLiteOrBuilder {
        int getType();
    }

    public enum AccountExpiredType implements Internal.EnumLite {
        NONE(0),
        TOKEN_EXPIRED(1),
        PASSWORD_EXPIRED(2),
        UNRECOGNIZED(-1);

        public static final int NONE_VALUE = 0;
        public static final int PASSWORD_EXPIRED_VALUE = 2;
        public static final int TOKEN_EXPIRED_VALUE = 1;
        private static final Internal.EnumLiteMap<AccountExpiredType> internalValueMap = new Internal.EnumLiteMap<AccountExpiredType>() { // from class: com.op.proto.WatchAccountProto.AccountExpiredType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AccountExpiredType findValueByNumber(int i) {
                return AccountExpiredType.forNumber(i);
            }
        };
        private final int value;

        public static final class AccountExpiredTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new AccountExpiredTypeVerifier();

            private AccountExpiredTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return AccountExpiredType.forNumber(i) != null;
            }
        }

        AccountExpiredType(int i) {
            this.value = i;
        }

        public static AccountExpiredType forNumber(int i) {
            if (i == 0) {
                return NONE;
            }
            if (i == 1) {
                return TOKEN_EXPIRED;
            }
            if (i != 2) {
                return null;
            }
            return PASSWORD_EXPIRED;
        }

        public static Internal.EnumLiteMap<AccountExpiredType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return AccountExpiredTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static AccountExpiredType valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum VerifyStatusType implements Internal.EnumLite {
        TOKEN_VERIFY_SUC(0),
        TOKEN_VERIFY_CANCEL(1),
        PASSWORD_VERIFY_CANCEL(2),
        PASSWORD_VERIFY_FAIL(3),
        UNRECOGNIZED(-1);

        public static final int PASSWORD_VERIFY_CANCEL_VALUE = 2;
        public static final int PASSWORD_VERIFY_FAIL_VALUE = 3;
        public static final int TOKEN_VERIFY_CANCEL_VALUE = 1;
        public static final int TOKEN_VERIFY_SUC_VALUE = 0;
        private static final Internal.EnumLiteMap<VerifyStatusType> internalValueMap = new Internal.EnumLiteMap<VerifyStatusType>() { // from class: com.op.proto.WatchAccountProto.VerifyStatusType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public VerifyStatusType findValueByNumber(int i) {
                return VerifyStatusType.forNumber(i);
            }
        };
        private final int value;

        public static final class VerifyStatusTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new VerifyStatusTypeVerifier();

            private VerifyStatusTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return VerifyStatusType.forNumber(i) != null;
            }
        }

        VerifyStatusType(int i) {
            this.value = i;
        }

        public static VerifyStatusType forNumber(int i) {
            if (i == 0) {
                return TOKEN_VERIFY_SUC;
            }
            if (i == 1) {
                return TOKEN_VERIFY_CANCEL;
            }
            if (i == 2) {
                return PASSWORD_VERIFY_CANCEL;
            }
            if (i != 3) {
                return null;
            }
            return PASSWORD_VERIFY_FAIL;
        }

        public static Internal.EnumLiteMap<VerifyStatusType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return VerifyStatusTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static VerifyStatusType valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class WatchAccountData extends GeneratedMessageLite<WatchAccountData, Builder> implements WatchAccountDataOrBuilder {
        public static final int ACCOUNTTOKEN_FIELD_NUMBER = 2;
        private static final WatchAccountData DEFAULT_INSTANCE;
        private static volatile Parser<WatchAccountData> PARSER = null;
        public static final int PKGNAME_FIELD_NUMBER = 3;
        public static final int VERIFYSTATUS_FIELD_NUMBER = 1;
        private String accountToken_ = "";
        private String pkgName_ = "";
        private int verifyStatus_;

        public static final class Builder extends GeneratedMessageLite.Builder<WatchAccountData, Builder> implements WatchAccountDataOrBuilder {
            public Builder clearAccountToken() {
                copyOnWrite();
                ((WatchAccountData) this.instance).clearAccountToken();
                return this;
            }

            public Builder clearPkgName() {
                copyOnWrite();
                ((WatchAccountData) this.instance).clearPkgName();
                return this;
            }

            public Builder clearVerifyStatus() {
                copyOnWrite();
                ((WatchAccountData) this.instance).clearVerifyStatus();
                return this;
            }

            @Override // com.op.proto.WatchAccountProto.WatchAccountDataOrBuilder
            public String getAccountToken() {
                return ((WatchAccountData) this.instance).getAccountToken();
            }

            @Override // com.op.proto.WatchAccountProto.WatchAccountDataOrBuilder
            public ByteString getAccountTokenBytes() {
                return ((WatchAccountData) this.instance).getAccountTokenBytes();
            }

            @Override // com.op.proto.WatchAccountProto.WatchAccountDataOrBuilder
            public String getPkgName() {
                return ((WatchAccountData) this.instance).getPkgName();
            }

            @Override // com.op.proto.WatchAccountProto.WatchAccountDataOrBuilder
            public ByteString getPkgNameBytes() {
                return ((WatchAccountData) this.instance).getPkgNameBytes();
            }

            @Override // com.op.proto.WatchAccountProto.WatchAccountDataOrBuilder
            public int getVerifyStatus() {
                return ((WatchAccountData) this.instance).getVerifyStatus();
            }

            public Builder setAccountToken(String str) {
                copyOnWrite();
                ((WatchAccountData) this.instance).setAccountToken(str);
                return this;
            }

            public Builder setAccountTokenBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WatchAccountData) this.instance).setAccountTokenBytes(byteString);
                return this;
            }

            public Builder setPkgName(String str) {
                copyOnWrite();
                ((WatchAccountData) this.instance).setPkgName(str);
                return this;
            }

            public Builder setPkgNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WatchAccountData) this.instance).setPkgNameBytes(byteString);
                return this;
            }

            public Builder setVerifyStatus(int i) {
                copyOnWrite();
                ((WatchAccountData) this.instance).setVerifyStatus(i);
                return this;
            }

            private Builder() {
                super(WatchAccountData.DEFAULT_INSTANCE);
            }
        }

        static {
            WatchAccountData watchAccountData = new WatchAccountData();
            DEFAULT_INSTANCE = watchAccountData;
            GeneratedMessageLite.registerDefaultInstance(WatchAccountData.class, watchAccountData);
        }

        private WatchAccountData() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAccountToken() {
            this.accountToken_ = getDefaultInstance().getAccountToken();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPkgName() {
            this.pkgName_ = getDefaultInstance().getPkgName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVerifyStatus() {
            this.verifyStatus_ = 0;
        }

        public static WatchAccountData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WatchAccountData parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WatchAccountData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchAccountData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WatchAccountData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WatchAccountData> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAccountToken(String str) {
            str.getClass();
            this.accountToken_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAccountTokenBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.accountToken_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPkgName(String str) {
            str.getClass();
            this.pkgName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPkgNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.pkgName_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVerifyStatus(int i) {
            this.verifyStatus_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WatchAccountData();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ", new Object[]{"verifyStatus_", "accountToken_", "pkgName_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WatchAccountData> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WatchAccountData.class) {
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

        @Override // com.op.proto.WatchAccountProto.WatchAccountDataOrBuilder
        public String getAccountToken() {
            return this.accountToken_;
        }

        @Override // com.op.proto.WatchAccountProto.WatchAccountDataOrBuilder
        public ByteString getAccountTokenBytes() {
            return ByteString.copyFromUtf8(this.accountToken_);
        }

        @Override // com.op.proto.WatchAccountProto.WatchAccountDataOrBuilder
        public String getPkgName() {
            return this.pkgName_;
        }

        @Override // com.op.proto.WatchAccountProto.WatchAccountDataOrBuilder
        public ByteString getPkgNameBytes() {
            return ByteString.copyFromUtf8(this.pkgName_);
        }

        @Override // com.op.proto.WatchAccountProto.WatchAccountDataOrBuilder
        public int getVerifyStatus() {
            return this.verifyStatus_;
        }

        public static Builder newBuilder(WatchAccountData watchAccountData) {
            return DEFAULT_INSTANCE.createBuilder(watchAccountData);
        }

        public static WatchAccountData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchAccountData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchAccountData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchAccountData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WatchAccountData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WatchAccountData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static WatchAccountData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchAccountData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WatchAccountData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WatchAccountData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WatchAccountData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchAccountData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WatchAccountData parseFrom(InputStream inputStream) throws IOException {
            return (WatchAccountData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchAccountData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchAccountData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchAccountData parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WatchAccountData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WatchAccountData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchAccountData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WatchAccountDataOrBuilder extends MessageLiteOrBuilder {
        String getAccountToken();

        ByteString getAccountTokenBytes();

        String getPkgName();

        ByteString getPkgNameBytes();

        int getVerifyStatus();
    }

    private WatchAccountProto() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
