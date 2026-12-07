package com.heytap.health.ntf.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.ntf.proto.SimpleNotificationProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class DismissNotificationProto extends GeneratedMessageLite<DismissNotificationProto, Builder> implements DismissNotificationProtoOrBuilder {
    private static final DismissNotificationProto DEFAULT_INSTANCE;
    public static final int ISREMOVEALL_FIELD_NUMBER = 2;
    public static final int NTFS_FIELD_NUMBER = 1;
    private static volatile Parser<DismissNotificationProto> PARSER;
    private boolean isRemoveAll_;
    private Internal.ProtobufList<SimpleNotificationProto> ntfs_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<DismissNotificationProto, Builder> implements DismissNotificationProtoOrBuilder {
        public Builder addAllNtfs(Iterable<? extends SimpleNotificationProto> iterable) {
            copyOnWrite();
            ((DismissNotificationProto) this.instance).addAllNtfs(iterable);
            return this;
        }

        public Builder addNtfs(SimpleNotificationProto simpleNotificationProto) {
            copyOnWrite();
            ((DismissNotificationProto) this.instance).addNtfs(simpleNotificationProto);
            return this;
        }

        public Builder clearIsRemoveAll() {
            copyOnWrite();
            ((DismissNotificationProto) this.instance).clearIsRemoveAll();
            return this;
        }

        public Builder clearNtfs() {
            copyOnWrite();
            ((DismissNotificationProto) this.instance).clearNtfs();
            return this;
        }

        @Override // com.heytap.health.ntf.proto.DismissNotificationProtoOrBuilder
        public boolean getIsRemoveAll() {
            return ((DismissNotificationProto) this.instance).getIsRemoveAll();
        }

        @Override // com.heytap.health.ntf.proto.DismissNotificationProtoOrBuilder
        public SimpleNotificationProto getNtfs(int i) {
            return ((DismissNotificationProto) this.instance).getNtfs(i);
        }

        @Override // com.heytap.health.ntf.proto.DismissNotificationProtoOrBuilder
        public int getNtfsCount() {
            return ((DismissNotificationProto) this.instance).getNtfsCount();
        }

        @Override // com.heytap.health.ntf.proto.DismissNotificationProtoOrBuilder
        public List<SimpleNotificationProto> getNtfsList() {
            return Collections.unmodifiableList(((DismissNotificationProto) this.instance).getNtfsList());
        }

        public Builder removeNtfs(int i) {
            copyOnWrite();
            ((DismissNotificationProto) this.instance).removeNtfs(i);
            return this;
        }

        public Builder setIsRemoveAll(boolean z) {
            copyOnWrite();
            ((DismissNotificationProto) this.instance).setIsRemoveAll(z);
            return this;
        }

        public Builder setNtfs(int i, SimpleNotificationProto simpleNotificationProto) {
            copyOnWrite();
            ((DismissNotificationProto) this.instance).setNtfs(i, simpleNotificationProto);
            return this;
        }

        private Builder() {
            super(DismissNotificationProto.DEFAULT_INSTANCE);
        }

        public Builder addNtfs(int i, SimpleNotificationProto simpleNotificationProto) {
            copyOnWrite();
            ((DismissNotificationProto) this.instance).addNtfs(i, simpleNotificationProto);
            return this;
        }

        public Builder setNtfs(int i, SimpleNotificationProto.Builder builder) {
            copyOnWrite();
            ((DismissNotificationProto) this.instance).setNtfs(i, builder.build());
            return this;
        }

        public Builder addNtfs(SimpleNotificationProto.Builder builder) {
            copyOnWrite();
            ((DismissNotificationProto) this.instance).addNtfs(builder.build());
            return this;
        }

        public Builder addNtfs(int i, SimpleNotificationProto.Builder builder) {
            copyOnWrite();
            ((DismissNotificationProto) this.instance).addNtfs(i, builder.build());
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
        DismissNotificationProto dismissNotificationProto = new DismissNotificationProto();
        DEFAULT_INSTANCE = dismissNotificationProto;
        GeneratedMessageLite.registerDefaultInstance(DismissNotificationProto.class, dismissNotificationProto);
    }

    private DismissNotificationProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllNtfs(Iterable<? extends SimpleNotificationProto> iterable) {
        ensureNtfsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.ntfs_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addNtfs(SimpleNotificationProto simpleNotificationProto) {
        simpleNotificationProto.getClass();
        ensureNtfsIsMutable();
        this.ntfs_.add(simpleNotificationProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIsRemoveAll() {
        this.isRemoveAll_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNtfs() {
        this.ntfs_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureNtfsIsMutable() {
        Internal.ProtobufList<SimpleNotificationProto> protobufList = this.ntfs_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.ntfs_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static DismissNotificationProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DismissNotificationProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DismissNotificationProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DismissNotificationProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DismissNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DismissNotificationProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeNtfs(int i) {
        ensureNtfsIsMutable();
        this.ntfs_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsRemoveAll(boolean z) {
        this.isRemoveAll_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNtfs(int i, SimpleNotificationProto simpleNotificationProto) {
        simpleNotificationProto.getClass();
        ensureNtfsIsMutable();
        this.ntfs_.set(i, simpleNotificationProto);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DismissNotificationProto();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0007", new Object[]{"ntfs_", SimpleNotificationProto.class, "isRemoveAll_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DismissNotificationProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DismissNotificationProto.class) {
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

    @Override // com.heytap.health.ntf.proto.DismissNotificationProtoOrBuilder
    public boolean getIsRemoveAll() {
        return this.isRemoveAll_;
    }

    @Override // com.heytap.health.ntf.proto.DismissNotificationProtoOrBuilder
    public SimpleNotificationProto getNtfs(int i) {
        return this.ntfs_.get(i);
    }

    @Override // com.heytap.health.ntf.proto.DismissNotificationProtoOrBuilder
    public int getNtfsCount() {
        return this.ntfs_.size();
    }

    @Override // com.heytap.health.ntf.proto.DismissNotificationProtoOrBuilder
    public List<SimpleNotificationProto> getNtfsList() {
        return this.ntfs_;
    }

    public SimpleNotificationProtoOrBuilder getNtfsOrBuilder(int i) {
        return this.ntfs_.get(i);
    }

    public List<? extends SimpleNotificationProtoOrBuilder> getNtfsOrBuilderList() {
        return this.ntfs_;
    }

    public static Builder newBuilder(DismissNotificationProto dismissNotificationProto) {
        return DEFAULT_INSTANCE.createBuilder(dismissNotificationProto);
    }

    public static DismissNotificationProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DismissNotificationProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DismissNotificationProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DismissNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DismissNotificationProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DismissNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addNtfs(int i, SimpleNotificationProto simpleNotificationProto) {
        simpleNotificationProto.getClass();
        ensureNtfsIsMutable();
        this.ntfs_.add(i, simpleNotificationProto);
    }

    public static DismissNotificationProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DismissNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DismissNotificationProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DismissNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DismissNotificationProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DismissNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DismissNotificationProto parseFrom(InputStream inputStream) throws IOException {
        return (DismissNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DismissNotificationProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DismissNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DismissNotificationProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DismissNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DismissNotificationProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DismissNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
