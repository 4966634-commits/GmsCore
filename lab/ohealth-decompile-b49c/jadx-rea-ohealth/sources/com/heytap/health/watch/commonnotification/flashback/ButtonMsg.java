package com.heytap.health.watch.commonnotification.flashback;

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

/* loaded from: classes2.dex */
public final class ButtonMsg extends GeneratedMessageLite<ButtonMsg, Builder> implements ButtonMsgOrBuilder {
    public static final int BUTTON_ID_FIELD_NUMBER = 1;
    public static final int BUTTON_TEXT_FIELD_NUMBER = 2;
    private static final ButtonMsg DEFAULT_INSTANCE;
    private static volatile Parser<ButtonMsg> PARSER;
    private int buttonId_;
    private String buttonText_ = "";

    /* renamed from: com.heytap.health.watch.commonnotification.flashback.ButtonMsg$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<ButtonMsg, Builder> implements ButtonMsgOrBuilder {
        public Builder clearButtonId() {
            copyOnWrite();
            ((ButtonMsg) this.instance).clearButtonId();
            return this;
        }

        public Builder clearButtonText() {
            copyOnWrite();
            ((ButtonMsg) this.instance).clearButtonText();
            return this;
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.ButtonMsgOrBuilder
        public int getButtonId() {
            return ((ButtonMsg) this.instance).getButtonId();
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.ButtonMsgOrBuilder
        public String getButtonText() {
            return ((ButtonMsg) this.instance).getButtonText();
        }

        @Override // com.heytap.health.watch.commonnotification.flashback.ButtonMsgOrBuilder
        public ByteString getButtonTextBytes() {
            return ((ButtonMsg) this.instance).getButtonTextBytes();
        }

        public Builder setButtonId(int i) {
            copyOnWrite();
            ((ButtonMsg) this.instance).setButtonId(i);
            return this;
        }

        public Builder setButtonText(String str) {
            copyOnWrite();
            ((ButtonMsg) this.instance).setButtonText(str);
            return this;
        }

        public Builder setButtonTextBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((ButtonMsg) this.instance).setButtonTextBytes(byteString);
            return this;
        }

        private Builder() {
            super(ButtonMsg.DEFAULT_INSTANCE);
        }
    }

    static {
        ButtonMsg buttonMsg = new ButtonMsg();
        DEFAULT_INSTANCE = buttonMsg;
        GeneratedMessageLite.registerDefaultInstance(ButtonMsg.class, buttonMsg);
    }

    private ButtonMsg() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearButtonId() {
        this.buttonId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearButtonText() {
        this.buttonText_ = getDefaultInstance().getButtonText();
    }

    public static ButtonMsg getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static ButtonMsg parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ButtonMsg) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ButtonMsg parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ButtonMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ButtonMsg> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setButtonId(int i) {
        this.buttonId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setButtonText(String str) {
        str.getClass();
        this.buttonText_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setButtonTextBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.buttonText_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new ButtonMsg();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002Ȉ", new Object[]{"buttonId_", "buttonText_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ButtonMsg> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ButtonMsg.class) {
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

    @Override // com.heytap.health.watch.commonnotification.flashback.ButtonMsgOrBuilder
    public int getButtonId() {
        return this.buttonId_;
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.ButtonMsgOrBuilder
    public String getButtonText() {
        return this.buttonText_;
    }

    @Override // com.heytap.health.watch.commonnotification.flashback.ButtonMsgOrBuilder
    public ByteString getButtonTextBytes() {
        return ByteString.copyFromUtf8(this.buttonText_);
    }

    public static Builder newBuilder(ButtonMsg buttonMsg) {
        return DEFAULT_INSTANCE.createBuilder(buttonMsg);
    }

    public static ButtonMsg parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ButtonMsg) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ButtonMsg parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ButtonMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ButtonMsg parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ButtonMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ButtonMsg parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ButtonMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ButtonMsg parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ButtonMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ButtonMsg parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ButtonMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ButtonMsg parseFrom(InputStream inputStream) throws IOException {
        return (ButtonMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ButtonMsg parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ButtonMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ButtonMsg parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ButtonMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ButtonMsg parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ButtonMsg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
