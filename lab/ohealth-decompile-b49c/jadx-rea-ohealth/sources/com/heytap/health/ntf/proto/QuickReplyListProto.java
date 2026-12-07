package com.heytap.health.ntf.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.ntf.proto.QuickReplyItemProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class QuickReplyListProto extends GeneratedMessageLite<QuickReplyListProto, Builder> implements QuickReplyListProtoOrBuilder {
    private static final QuickReplyListProto DEFAULT_INSTANCE;
    public static final int ITEMS_FIELD_NUMBER = 1;
    private static volatile Parser<QuickReplyListProto> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 2;
    private Internal.ProtobufList<QuickReplyItemProto> items_ = GeneratedMessageLite.emptyProtobufList();
    private long version_;

    public static final class Builder extends GeneratedMessageLite.Builder<QuickReplyListProto, Builder> implements QuickReplyListProtoOrBuilder {
        public Builder addAllItems(Iterable<? extends QuickReplyItemProto> iterable) {
            copyOnWrite();
            ((QuickReplyListProto) this.instance).addAllItems(iterable);
            return this;
        }

        public Builder addItems(QuickReplyItemProto quickReplyItemProto) {
            copyOnWrite();
            ((QuickReplyListProto) this.instance).addItems(quickReplyItemProto);
            return this;
        }

        public Builder clearItems() {
            copyOnWrite();
            ((QuickReplyListProto) this.instance).clearItems();
            return this;
        }

        public Builder clearVersion() {
            copyOnWrite();
            ((QuickReplyListProto) this.instance).clearVersion();
            return this;
        }

        @Override // com.heytap.health.ntf.proto.QuickReplyListProtoOrBuilder
        public QuickReplyItemProto getItems(int i) {
            return ((QuickReplyListProto) this.instance).getItems(i);
        }

        @Override // com.heytap.health.ntf.proto.QuickReplyListProtoOrBuilder
        public int getItemsCount() {
            return ((QuickReplyListProto) this.instance).getItemsCount();
        }

        @Override // com.heytap.health.ntf.proto.QuickReplyListProtoOrBuilder
        public List<QuickReplyItemProto> getItemsList() {
            return Collections.unmodifiableList(((QuickReplyListProto) this.instance).getItemsList());
        }

        @Override // com.heytap.health.ntf.proto.QuickReplyListProtoOrBuilder
        public long getVersion() {
            return ((QuickReplyListProto) this.instance).getVersion();
        }

        public Builder removeItems(int i) {
            copyOnWrite();
            ((QuickReplyListProto) this.instance).removeItems(i);
            return this;
        }

        public Builder setItems(int i, QuickReplyItemProto quickReplyItemProto) {
            copyOnWrite();
            ((QuickReplyListProto) this.instance).setItems(i, quickReplyItemProto);
            return this;
        }

        public Builder setVersion(long j) {
            copyOnWrite();
            ((QuickReplyListProto) this.instance).setVersion(j);
            return this;
        }

        private Builder() {
            super(QuickReplyListProto.DEFAULT_INSTANCE);
        }

        public Builder addItems(int i, QuickReplyItemProto quickReplyItemProto) {
            copyOnWrite();
            ((QuickReplyListProto) this.instance).addItems(i, quickReplyItemProto);
            return this;
        }

        public Builder setItems(int i, QuickReplyItemProto.Builder builder) {
            copyOnWrite();
            ((QuickReplyListProto) this.instance).setItems(i, builder.build());
            return this;
        }

        public Builder addItems(QuickReplyItemProto.Builder builder) {
            copyOnWrite();
            ((QuickReplyListProto) this.instance).addItems(builder.build());
            return this;
        }

        public Builder addItems(int i, QuickReplyItemProto.Builder builder) {
            copyOnWrite();
            ((QuickReplyListProto) this.instance).addItems(i, builder.build());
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
        QuickReplyListProto quickReplyListProto = new QuickReplyListProto();
        DEFAULT_INSTANCE = quickReplyListProto;
        GeneratedMessageLite.registerDefaultInstance(QuickReplyListProto.class, quickReplyListProto);
    }

    private QuickReplyListProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllItems(Iterable<? extends QuickReplyItemProto> iterable) {
        ensureItemsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.items_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addItems(QuickReplyItemProto quickReplyItemProto) {
        quickReplyItemProto.getClass();
        ensureItemsIsMutable();
        this.items_.add(quickReplyItemProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearItems() {
        this.items_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearVersion() {
        this.version_ = 0L;
    }

    private void ensureItemsIsMutable() {
        Internal.ProtobufList<QuickReplyItemProto> protobufList = this.items_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.items_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static QuickReplyListProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static QuickReplyListProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (QuickReplyListProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static QuickReplyListProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (QuickReplyListProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<QuickReplyListProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeItems(int i) {
        ensureItemsIsMutable();
        this.items_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setItems(int i, QuickReplyItemProto quickReplyItemProto) {
        quickReplyItemProto.getClass();
        ensureItemsIsMutable();
        this.items_.set(i, quickReplyItemProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVersion(long j) {
        this.version_ = j;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new QuickReplyListProto();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0003", new Object[]{"items_", QuickReplyItemProto.class, "version_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<QuickReplyListProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (QuickReplyListProto.class) {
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

    @Override // com.heytap.health.ntf.proto.QuickReplyListProtoOrBuilder
    public QuickReplyItemProto getItems(int i) {
        return this.items_.get(i);
    }

    @Override // com.heytap.health.ntf.proto.QuickReplyListProtoOrBuilder
    public int getItemsCount() {
        return this.items_.size();
    }

    @Override // com.heytap.health.ntf.proto.QuickReplyListProtoOrBuilder
    public List<QuickReplyItemProto> getItemsList() {
        return this.items_;
    }

    public QuickReplyItemProtoOrBuilder getItemsOrBuilder(int i) {
        return this.items_.get(i);
    }

    public List<? extends QuickReplyItemProtoOrBuilder> getItemsOrBuilderList() {
        return this.items_;
    }

    @Override // com.heytap.health.ntf.proto.QuickReplyListProtoOrBuilder
    public long getVersion() {
        return this.version_;
    }

    public static Builder newBuilder(QuickReplyListProto quickReplyListProto) {
        return DEFAULT_INSTANCE.createBuilder(quickReplyListProto);
    }

    public static QuickReplyListProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (QuickReplyListProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static QuickReplyListProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (QuickReplyListProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static QuickReplyListProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (QuickReplyListProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addItems(int i, QuickReplyItemProto quickReplyItemProto) {
        quickReplyItemProto.getClass();
        ensureItemsIsMutable();
        this.items_.add(i, quickReplyItemProto);
    }

    public static QuickReplyListProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (QuickReplyListProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static QuickReplyListProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (QuickReplyListProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static QuickReplyListProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (QuickReplyListProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static QuickReplyListProto parseFrom(InputStream inputStream) throws IOException {
        return (QuickReplyListProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static QuickReplyListProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (QuickReplyListProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static QuickReplyListProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (QuickReplyListProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static QuickReplyListProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (QuickReplyListProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
