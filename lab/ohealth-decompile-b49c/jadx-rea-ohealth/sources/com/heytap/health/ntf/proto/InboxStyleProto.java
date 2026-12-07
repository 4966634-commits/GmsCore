package com.heytap.health.ntf.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class InboxStyleProto extends GeneratedMessageLite<InboxStyleProto, Builder> implements InboxStyleProtoOrBuilder {
    public static final int BIGTITLE_FIELD_NUMBER = 2;
    public static final int BODY_FIELD_NUMBER = 1;
    private static final InboxStyleProto DEFAULT_INSTANCE;
    private static volatile Parser<InboxStyleProto> PARSER = null;
    public static final int TEXTS_FIELD_NUMBER = 3;
    private String body_ = "";
    private String bigTitle_ = "";
    private Internal.ProtobufList<String> texts_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<InboxStyleProto, Builder> implements InboxStyleProtoOrBuilder {
        public Builder addAllTexts(Iterable<String> iterable) {
            copyOnWrite();
            ((InboxStyleProto) this.instance).addAllTexts(iterable);
            return this;
        }

        public Builder addTexts(String str) {
            copyOnWrite();
            ((InboxStyleProto) this.instance).addTexts(str);
            return this;
        }

        public Builder addTextsBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((InboxStyleProto) this.instance).addTextsBytes(byteString);
            return this;
        }

        public Builder clearBigTitle() {
            copyOnWrite();
            ((InboxStyleProto) this.instance).clearBigTitle();
            return this;
        }

        public Builder clearBody() {
            copyOnWrite();
            ((InboxStyleProto) this.instance).clearBody();
            return this;
        }

        public Builder clearTexts() {
            copyOnWrite();
            ((InboxStyleProto) this.instance).clearTexts();
            return this;
        }

        @Override // com.heytap.health.ntf.proto.InboxStyleProtoOrBuilder
        public String getBigTitle() {
            return ((InboxStyleProto) this.instance).getBigTitle();
        }

        @Override // com.heytap.health.ntf.proto.InboxStyleProtoOrBuilder
        public ByteString getBigTitleBytes() {
            return ((InboxStyleProto) this.instance).getBigTitleBytes();
        }

        @Override // com.heytap.health.ntf.proto.InboxStyleProtoOrBuilder
        public String getBody() {
            return ((InboxStyleProto) this.instance).getBody();
        }

        @Override // com.heytap.health.ntf.proto.InboxStyleProtoOrBuilder
        public ByteString getBodyBytes() {
            return ((InboxStyleProto) this.instance).getBodyBytes();
        }

        @Override // com.heytap.health.ntf.proto.InboxStyleProtoOrBuilder
        public String getTexts(int i) {
            return ((InboxStyleProto) this.instance).getTexts(i);
        }

        @Override // com.heytap.health.ntf.proto.InboxStyleProtoOrBuilder
        public ByteString getTextsBytes(int i) {
            return ((InboxStyleProto) this.instance).getTextsBytes(i);
        }

        @Override // com.heytap.health.ntf.proto.InboxStyleProtoOrBuilder
        public int getTextsCount() {
            return ((InboxStyleProto) this.instance).getTextsCount();
        }

        @Override // com.heytap.health.ntf.proto.InboxStyleProtoOrBuilder
        public List<String> getTextsList() {
            return Collections.unmodifiableList(((InboxStyleProto) this.instance).getTextsList());
        }

        public Builder setBigTitle(String str) {
            copyOnWrite();
            ((InboxStyleProto) this.instance).setBigTitle(str);
            return this;
        }

        public Builder setBigTitleBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((InboxStyleProto) this.instance).setBigTitleBytes(byteString);
            return this;
        }

        public Builder setBody(String str) {
            copyOnWrite();
            ((InboxStyleProto) this.instance).setBody(str);
            return this;
        }

        public Builder setBodyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((InboxStyleProto) this.instance).setBodyBytes(byteString);
            return this;
        }

        public Builder setTexts(int i, String str) {
            copyOnWrite();
            ((InboxStyleProto) this.instance).setTexts(i, str);
            return this;
        }

        private Builder() {
            super(InboxStyleProto.DEFAULT_INSTANCE);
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
        InboxStyleProto inboxStyleProto = new InboxStyleProto();
        DEFAULT_INSTANCE = inboxStyleProto;
        GeneratedMessageLite.registerDefaultInstance(InboxStyleProto.class, inboxStyleProto);
    }

    private InboxStyleProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllTexts(Iterable<String> iterable) {
        ensureTextsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.texts_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTexts(String str) {
        str.getClass();
        ensureTextsIsMutable();
        this.texts_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTextsBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        ensureTextsIsMutable();
        this.texts_.add(byteString.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBigTitle() {
        this.bigTitle_ = getDefaultInstance().getBigTitle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBody() {
        this.body_ = getDefaultInstance().getBody();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTexts() {
        this.texts_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureTextsIsMutable() {
        Internal.ProtobufList<String> protobufList = this.texts_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.texts_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static InboxStyleProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static InboxStyleProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (InboxStyleProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InboxStyleProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (InboxStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<InboxStyleProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBigTitle(String str) {
        str.getClass();
        this.bigTitle_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBigTitleBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.bigTitle_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBody(String str) {
        str.getClass();
        this.body_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBodyBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.body_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTexts(int i, String str) {
        str.getClass();
        ensureTextsIsMutable();
        this.texts_.set(i, str);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new InboxStyleProto();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ț", new Object[]{"body_", "bigTitle_", "texts_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<InboxStyleProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (InboxStyleProto.class) {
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

    @Override // com.heytap.health.ntf.proto.InboxStyleProtoOrBuilder
    public String getBigTitle() {
        return this.bigTitle_;
    }

    @Override // com.heytap.health.ntf.proto.InboxStyleProtoOrBuilder
    public ByteString getBigTitleBytes() {
        return ByteString.copyFromUtf8(this.bigTitle_);
    }

    @Override // com.heytap.health.ntf.proto.InboxStyleProtoOrBuilder
    public String getBody() {
        return this.body_;
    }

    @Override // com.heytap.health.ntf.proto.InboxStyleProtoOrBuilder
    public ByteString getBodyBytes() {
        return ByteString.copyFromUtf8(this.body_);
    }

    @Override // com.heytap.health.ntf.proto.InboxStyleProtoOrBuilder
    public String getTexts(int i) {
        return this.texts_.get(i);
    }

    @Override // com.heytap.health.ntf.proto.InboxStyleProtoOrBuilder
    public ByteString getTextsBytes(int i) {
        return ByteString.copyFromUtf8(this.texts_.get(i));
    }

    @Override // com.heytap.health.ntf.proto.InboxStyleProtoOrBuilder
    public int getTextsCount() {
        return this.texts_.size();
    }

    @Override // com.heytap.health.ntf.proto.InboxStyleProtoOrBuilder
    public List<String> getTextsList() {
        return this.texts_;
    }

    public static Builder newBuilder(InboxStyleProto inboxStyleProto) {
        return DEFAULT_INSTANCE.createBuilder(inboxStyleProto);
    }

    public static InboxStyleProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InboxStyleProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InboxStyleProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (InboxStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static InboxStyleProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (InboxStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static InboxStyleProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (InboxStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static InboxStyleProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (InboxStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static InboxStyleProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (InboxStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static InboxStyleProto parseFrom(InputStream inputStream) throws IOException {
        return (InboxStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InboxStyleProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InboxStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InboxStyleProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (InboxStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static InboxStyleProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InboxStyleProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
