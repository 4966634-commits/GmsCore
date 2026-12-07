package com.heytap.health.ntf.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.ntf.proto.WatchReplyProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class ActionReplyProto extends GeneratedMessageLite<ActionReplyProto, Builder> implements ActionReplyProtoOrBuilder {
    private static final ActionReplyProto DEFAULT_INSTANCE;
    public static final int INTENTID_FIELD_NUMBER = 1;
    private static volatile Parser<ActionReplyProto> PARSER = null;
    public static final int REPLY_FIELD_NUMBER = 2;
    private String intentId_ = "";
    private Internal.ProtobufList<WatchReplyProto> reply_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<ActionReplyProto, Builder> implements ActionReplyProtoOrBuilder {
        public Builder addAllReply(Iterable<? extends WatchReplyProto> iterable) {
            copyOnWrite();
            ((ActionReplyProto) this.instance).addAllReply(iterable);
            return this;
        }

        public Builder addReply(WatchReplyProto watchReplyProto) {
            copyOnWrite();
            ((ActionReplyProto) this.instance).addReply(watchReplyProto);
            return this;
        }

        public Builder clearIntentId() {
            copyOnWrite();
            ((ActionReplyProto) this.instance).clearIntentId();
            return this;
        }

        public Builder clearReply() {
            copyOnWrite();
            ((ActionReplyProto) this.instance).clearReply();
            return this;
        }

        @Override // com.heytap.health.ntf.proto.ActionReplyProtoOrBuilder
        public String getIntentId() {
            return ((ActionReplyProto) this.instance).getIntentId();
        }

        @Override // com.heytap.health.ntf.proto.ActionReplyProtoOrBuilder
        public ByteString getIntentIdBytes() {
            return ((ActionReplyProto) this.instance).getIntentIdBytes();
        }

        @Override // com.heytap.health.ntf.proto.ActionReplyProtoOrBuilder
        public WatchReplyProto getReply(int i) {
            return ((ActionReplyProto) this.instance).getReply(i);
        }

        @Override // com.heytap.health.ntf.proto.ActionReplyProtoOrBuilder
        public int getReplyCount() {
            return ((ActionReplyProto) this.instance).getReplyCount();
        }

        @Override // com.heytap.health.ntf.proto.ActionReplyProtoOrBuilder
        public List<WatchReplyProto> getReplyList() {
            return Collections.unmodifiableList(((ActionReplyProto) this.instance).getReplyList());
        }

        public Builder removeReply(int i) {
            copyOnWrite();
            ((ActionReplyProto) this.instance).removeReply(i);
            return this;
        }

        public Builder setIntentId(String str) {
            copyOnWrite();
            ((ActionReplyProto) this.instance).setIntentId(str);
            return this;
        }

        public Builder setIntentIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((ActionReplyProto) this.instance).setIntentIdBytes(byteString);
            return this;
        }

        public Builder setReply(int i, WatchReplyProto watchReplyProto) {
            copyOnWrite();
            ((ActionReplyProto) this.instance).setReply(i, watchReplyProto);
            return this;
        }

        private Builder() {
            super(ActionReplyProto.DEFAULT_INSTANCE);
        }

        public Builder addReply(int i, WatchReplyProto watchReplyProto) {
            copyOnWrite();
            ((ActionReplyProto) this.instance).addReply(i, watchReplyProto);
            return this;
        }

        public Builder setReply(int i, WatchReplyProto.Builder builder) {
            copyOnWrite();
            ((ActionReplyProto) this.instance).setReply(i, builder.build());
            return this;
        }

        public Builder addReply(WatchReplyProto.Builder builder) {
            copyOnWrite();
            ((ActionReplyProto) this.instance).addReply(builder.build());
            return this;
        }

        public Builder addReply(int i, WatchReplyProto.Builder builder) {
            copyOnWrite();
            ((ActionReplyProto) this.instance).addReply(i, builder.build());
            return this;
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
        ActionReplyProto actionReplyProto = new ActionReplyProto();
        DEFAULT_INSTANCE = actionReplyProto;
        GeneratedMessageLite.registerDefaultInstance(ActionReplyProto.class, actionReplyProto);
    }

    private ActionReplyProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllReply(Iterable<? extends WatchReplyProto> iterable) {
        ensureReplyIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.reply_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addReply(WatchReplyProto watchReplyProto) {
        watchReplyProto.getClass();
        ensureReplyIsMutable();
        this.reply_.add(watchReplyProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIntentId() {
        this.intentId_ = getDefaultInstance().getIntentId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReply() {
        this.reply_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureReplyIsMutable() {
        Internal.ProtobufList<WatchReplyProto> protobufList = this.reply_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.reply_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static ActionReplyProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static ActionReplyProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ActionReplyProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ActionReplyProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ActionReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ActionReplyProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeReply(int i) {
        ensureReplyIsMutable();
        this.reply_.remove(i);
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
    public void setReply(int i, WatchReplyProto watchReplyProto) {
        watchReplyProto.getClass();
        ensureReplyIsMutable();
        this.reply_.set(i, watchReplyProto);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new ActionReplyProto();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"intentId_", "reply_", WatchReplyProto.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ActionReplyProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ActionReplyProto.class) {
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

    @Override // com.heytap.health.ntf.proto.ActionReplyProtoOrBuilder
    public String getIntentId() {
        return this.intentId_;
    }

    @Override // com.heytap.health.ntf.proto.ActionReplyProtoOrBuilder
    public ByteString getIntentIdBytes() {
        return ByteString.copyFromUtf8(this.intentId_);
    }

    @Override // com.heytap.health.ntf.proto.ActionReplyProtoOrBuilder
    public WatchReplyProto getReply(int i) {
        return this.reply_.get(i);
    }

    @Override // com.heytap.health.ntf.proto.ActionReplyProtoOrBuilder
    public int getReplyCount() {
        return this.reply_.size();
    }

    @Override // com.heytap.health.ntf.proto.ActionReplyProtoOrBuilder
    public List<WatchReplyProto> getReplyList() {
        return this.reply_;
    }

    public WatchReplyProtoOrBuilder getReplyOrBuilder(int i) {
        return this.reply_.get(i);
    }

    public List<? extends WatchReplyProtoOrBuilder> getReplyOrBuilderList() {
        return this.reply_;
    }

    public static Builder newBuilder(ActionReplyProto actionReplyProto) {
        return DEFAULT_INSTANCE.createBuilder(actionReplyProto);
    }

    public static ActionReplyProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ActionReplyProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ActionReplyProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ActionReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ActionReplyProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ActionReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addReply(int i, WatchReplyProto watchReplyProto) {
        watchReplyProto.getClass();
        ensureReplyIsMutable();
        this.reply_.add(i, watchReplyProto);
    }

    public static ActionReplyProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ActionReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ActionReplyProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ActionReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ActionReplyProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ActionReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ActionReplyProto parseFrom(InputStream inputStream) throws IOException {
        return (ActionReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ActionReplyProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ActionReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ActionReplyProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ActionReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ActionReplyProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ActionReplyProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
