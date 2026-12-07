package com.heytap.health.ntf.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class TriggerIntentIdResult extends GeneratedMessageLite<TriggerIntentIdResult, Builder> implements TriggerIntentIdResultOrBuilder {
    private static final TriggerIntentIdResult DEFAULT_INSTANCE;
    public static final int INTENTID_FIELD_NUMBER = 1;
    private static volatile Parser<TriggerIntentIdResult> PARSER = null;
    public static final int RESULT_FIELD_NUMBER = 2;
    private String intentId_ = "";
    private boolean result_;

    public static final class Builder extends GeneratedMessageLite.Builder<TriggerIntentIdResult, Builder> implements TriggerIntentIdResultOrBuilder {
        public Builder clearIntentId() {
            copyOnWrite();
            ((TriggerIntentIdResult) this.instance).clearIntentId();
            return this;
        }

        public Builder clearResult() {
            copyOnWrite();
            ((TriggerIntentIdResult) this.instance).clearResult();
            return this;
        }

        @Override // com.heytap.health.ntf.proto.TriggerIntentIdResultOrBuilder
        public String getIntentId() {
            return ((TriggerIntentIdResult) this.instance).getIntentId();
        }

        @Override // com.heytap.health.ntf.proto.TriggerIntentIdResultOrBuilder
        public ByteString getIntentIdBytes() {
            return ((TriggerIntentIdResult) this.instance).getIntentIdBytes();
        }

        @Override // com.heytap.health.ntf.proto.TriggerIntentIdResultOrBuilder
        public boolean getResult() {
            return ((TriggerIntentIdResult) this.instance).getResult();
        }

        public Builder setIntentId(String str) {
            copyOnWrite();
            ((TriggerIntentIdResult) this.instance).setIntentId(str);
            return this;
        }

        public Builder setIntentIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((TriggerIntentIdResult) this.instance).setIntentIdBytes(byteString);
            return this;
        }

        public Builder setResult(boolean z) {
            copyOnWrite();
            ((TriggerIntentIdResult) this.instance).setResult(z);
            return this;
        }

        private Builder() {
            super(TriggerIntentIdResult.DEFAULT_INSTANCE);
        }
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static {
        TriggerIntentIdResult triggerIntentIdResult = new TriggerIntentIdResult();
        DEFAULT_INSTANCE = triggerIntentIdResult;
        GeneratedMessageLite.registerDefaultInstance(TriggerIntentIdResult.class, triggerIntentIdResult);
    }

    private TriggerIntentIdResult() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIntentId() {
        this.intentId_ = getDefaultInstance().getIntentId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResult() {
        this.result_ = false;
    }

    public static TriggerIntentIdResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static TriggerIntentIdResult parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (TriggerIntentIdResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static TriggerIntentIdResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (TriggerIntentIdResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<TriggerIntentIdResult> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntentId(String str) {
        str.getClass();
        this.intentId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntentIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.intentId_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResult(boolean z) {
        this.result_ = z;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new TriggerIntentIdResult();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0007", new Object[]{"intentId_", "result_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<TriggerIntentIdResult> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (TriggerIntentIdResult.class) {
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

    @Override // com.heytap.health.ntf.proto.TriggerIntentIdResultOrBuilder
    public String getIntentId() {
        return this.intentId_;
    }

    @Override // com.heytap.health.ntf.proto.TriggerIntentIdResultOrBuilder
    public ByteString getIntentIdBytes() {
        return ByteString.copyFromUtf8(this.intentId_);
    }

    @Override // com.heytap.health.ntf.proto.TriggerIntentIdResultOrBuilder
    public boolean getResult() {
        return this.result_;
    }

    public static Builder newBuilder(TriggerIntentIdResult triggerIntentIdResult) {
        return DEFAULT_INSTANCE.createBuilder(triggerIntentIdResult);
    }

    public static TriggerIntentIdResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TriggerIntentIdResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static TriggerIntentIdResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TriggerIntentIdResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static TriggerIntentIdResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (TriggerIntentIdResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static TriggerIntentIdResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TriggerIntentIdResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static TriggerIntentIdResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (TriggerIntentIdResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static TriggerIntentIdResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TriggerIntentIdResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static TriggerIntentIdResult parseFrom(InputStream inputStream) throws IOException {
        return (TriggerIntentIdResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static TriggerIntentIdResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TriggerIntentIdResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static TriggerIntentIdResult parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (TriggerIntentIdResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static TriggerIntentIdResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TriggerIntentIdResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
