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
public final class ReSyncNotificationProto extends GeneratedMessageLite<ReSyncNotificationProto, Builder> implements ReSyncNotificationProtoOrBuilder {
    private static final ReSyncNotificationProto DEFAULT_INSTANCE;
    public static final int DISMISS_FIELD_NUMBER = 2;
    public static final int HAVE_FIELD_NUMBER = 1;
    private static volatile Parser<ReSyncNotificationProto> PARSER;
    private Internal.ProtobufList<SimpleNotificationProto> have_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<SimpleNotificationProto> dismiss_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<ReSyncNotificationProto, Builder> implements ReSyncNotificationProtoOrBuilder {
        public Builder addAllDismiss(Iterable<? extends SimpleNotificationProto> iterable) {
            copyOnWrite();
            ((ReSyncNotificationProto) this.instance).addAllDismiss(iterable);
            return this;
        }

        public Builder addAllHave(Iterable<? extends SimpleNotificationProto> iterable) {
            copyOnWrite();
            ((ReSyncNotificationProto) this.instance).addAllHave(iterable);
            return this;
        }

        public Builder addDismiss(SimpleNotificationProto simpleNotificationProto) {
            copyOnWrite();
            ((ReSyncNotificationProto) this.instance).addDismiss(simpleNotificationProto);
            return this;
        }

        public Builder addHave(SimpleNotificationProto simpleNotificationProto) {
            copyOnWrite();
            ((ReSyncNotificationProto) this.instance).addHave(simpleNotificationProto);
            return this;
        }

        public Builder clearDismiss() {
            copyOnWrite();
            ((ReSyncNotificationProto) this.instance).clearDismiss();
            return this;
        }

        public Builder clearHave() {
            copyOnWrite();
            ((ReSyncNotificationProto) this.instance).clearHave();
            return this;
        }

        @Override // com.heytap.health.ntf.proto.ReSyncNotificationProtoOrBuilder
        public SimpleNotificationProto getDismiss(int i) {
            return ((ReSyncNotificationProto) this.instance).getDismiss(i);
        }

        @Override // com.heytap.health.ntf.proto.ReSyncNotificationProtoOrBuilder
        public int getDismissCount() {
            return ((ReSyncNotificationProto) this.instance).getDismissCount();
        }

        @Override // com.heytap.health.ntf.proto.ReSyncNotificationProtoOrBuilder
        public List<SimpleNotificationProto> getDismissList() {
            return Collections.unmodifiableList(((ReSyncNotificationProto) this.instance).getDismissList());
        }

        @Override // com.heytap.health.ntf.proto.ReSyncNotificationProtoOrBuilder
        public SimpleNotificationProto getHave(int i) {
            return ((ReSyncNotificationProto) this.instance).getHave(i);
        }

        @Override // com.heytap.health.ntf.proto.ReSyncNotificationProtoOrBuilder
        public int getHaveCount() {
            return ((ReSyncNotificationProto) this.instance).getHaveCount();
        }

        @Override // com.heytap.health.ntf.proto.ReSyncNotificationProtoOrBuilder
        public List<SimpleNotificationProto> getHaveList() {
            return Collections.unmodifiableList(((ReSyncNotificationProto) this.instance).getHaveList());
        }

        public Builder removeDismiss(int i) {
            copyOnWrite();
            ((ReSyncNotificationProto) this.instance).removeDismiss(i);
            return this;
        }

        public Builder removeHave(int i) {
            copyOnWrite();
            ((ReSyncNotificationProto) this.instance).removeHave(i);
            return this;
        }

        public Builder setDismiss(int i, SimpleNotificationProto simpleNotificationProto) {
            copyOnWrite();
            ((ReSyncNotificationProto) this.instance).setDismiss(i, simpleNotificationProto);
            return this;
        }

        public Builder setHave(int i, SimpleNotificationProto simpleNotificationProto) {
            copyOnWrite();
            ((ReSyncNotificationProto) this.instance).setHave(i, simpleNotificationProto);
            return this;
        }

        private Builder() {
            super(ReSyncNotificationProto.DEFAULT_INSTANCE);
        }

        public Builder addDismiss(int i, SimpleNotificationProto simpleNotificationProto) {
            copyOnWrite();
            ((ReSyncNotificationProto) this.instance).addDismiss(i, simpleNotificationProto);
            return this;
        }

        public Builder addHave(int i, SimpleNotificationProto simpleNotificationProto) {
            copyOnWrite();
            ((ReSyncNotificationProto) this.instance).addHave(i, simpleNotificationProto);
            return this;
        }

        public Builder setDismiss(int i, SimpleNotificationProto.Builder builder) {
            copyOnWrite();
            ((ReSyncNotificationProto) this.instance).setDismiss(i, builder.build());
            return this;
        }

        public Builder setHave(int i, SimpleNotificationProto.Builder builder) {
            copyOnWrite();
            ((ReSyncNotificationProto) this.instance).setHave(i, builder.build());
            return this;
        }

        public Builder addDismiss(SimpleNotificationProto.Builder builder) {
            copyOnWrite();
            ((ReSyncNotificationProto) this.instance).addDismiss(builder.build());
            return this;
        }

        public Builder addHave(SimpleNotificationProto.Builder builder) {
            copyOnWrite();
            ((ReSyncNotificationProto) this.instance).addHave(builder.build());
            return this;
        }

        public Builder addDismiss(int i, SimpleNotificationProto.Builder builder) {
            copyOnWrite();
            ((ReSyncNotificationProto) this.instance).addDismiss(i, builder.build());
            return this;
        }

        public Builder addHave(int i, SimpleNotificationProto.Builder builder) {
            copyOnWrite();
            ((ReSyncNotificationProto) this.instance).addHave(i, builder.build());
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
        ReSyncNotificationProto reSyncNotificationProto = new ReSyncNotificationProto();
        DEFAULT_INSTANCE = reSyncNotificationProto;
        GeneratedMessageLite.registerDefaultInstance(ReSyncNotificationProto.class, reSyncNotificationProto);
    }

    private ReSyncNotificationProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDismiss(Iterable<? extends SimpleNotificationProto> iterable) {
        ensureDismissIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.dismiss_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllHave(Iterable<? extends SimpleNotificationProto> iterable) {
        ensureHaveIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.have_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDismiss(SimpleNotificationProto simpleNotificationProto) {
        simpleNotificationProto.getClass();
        ensureDismissIsMutable();
        this.dismiss_.add(simpleNotificationProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addHave(SimpleNotificationProto simpleNotificationProto) {
        simpleNotificationProto.getClass();
        ensureHaveIsMutable();
        this.have_.add(simpleNotificationProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDismiss() {
        this.dismiss_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHave() {
        this.have_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureDismissIsMutable() {
        Internal.ProtobufList<SimpleNotificationProto> protobufList = this.dismiss_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.dismiss_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    private void ensureHaveIsMutable() {
        Internal.ProtobufList<SimpleNotificationProto> protobufList = this.have_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.have_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static ReSyncNotificationProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static ReSyncNotificationProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ReSyncNotificationProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ReSyncNotificationProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ReSyncNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ReSyncNotificationProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeDismiss(int i) {
        ensureDismissIsMutable();
        this.dismiss_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeHave(int i) {
        ensureHaveIsMutable();
        this.have_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDismiss(int i, SimpleNotificationProto simpleNotificationProto) {
        simpleNotificationProto.getClass();
        ensureDismissIsMutable();
        this.dismiss_.set(i, simpleNotificationProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHave(int i, SimpleNotificationProto simpleNotificationProto) {
        simpleNotificationProto.getClass();
        ensureHaveIsMutable();
        this.have_.set(i, simpleNotificationProto);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new ReSyncNotificationProto();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"have_", SimpleNotificationProto.class, "dismiss_", SimpleNotificationProto.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ReSyncNotificationProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ReSyncNotificationProto.class) {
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

    @Override // com.heytap.health.ntf.proto.ReSyncNotificationProtoOrBuilder
    public SimpleNotificationProto getDismiss(int i) {
        return this.dismiss_.get(i);
    }

    @Override // com.heytap.health.ntf.proto.ReSyncNotificationProtoOrBuilder
    public int getDismissCount() {
        return this.dismiss_.size();
    }

    @Override // com.heytap.health.ntf.proto.ReSyncNotificationProtoOrBuilder
    public List<SimpleNotificationProto> getDismissList() {
        return this.dismiss_;
    }

    public SimpleNotificationProtoOrBuilder getDismissOrBuilder(int i) {
        return this.dismiss_.get(i);
    }

    public List<? extends SimpleNotificationProtoOrBuilder> getDismissOrBuilderList() {
        return this.dismiss_;
    }

    @Override // com.heytap.health.ntf.proto.ReSyncNotificationProtoOrBuilder
    public SimpleNotificationProto getHave(int i) {
        return this.have_.get(i);
    }

    @Override // com.heytap.health.ntf.proto.ReSyncNotificationProtoOrBuilder
    public int getHaveCount() {
        return this.have_.size();
    }

    @Override // com.heytap.health.ntf.proto.ReSyncNotificationProtoOrBuilder
    public List<SimpleNotificationProto> getHaveList() {
        return this.have_;
    }

    public SimpleNotificationProtoOrBuilder getHaveOrBuilder(int i) {
        return this.have_.get(i);
    }

    public List<? extends SimpleNotificationProtoOrBuilder> getHaveOrBuilderList() {
        return this.have_;
    }

    public static Builder newBuilder(ReSyncNotificationProto reSyncNotificationProto) {
        return DEFAULT_INSTANCE.createBuilder(reSyncNotificationProto);
    }

    public static ReSyncNotificationProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ReSyncNotificationProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ReSyncNotificationProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ReSyncNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ReSyncNotificationProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ReSyncNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDismiss(int i, SimpleNotificationProto simpleNotificationProto) {
        simpleNotificationProto.getClass();
        ensureDismissIsMutable();
        this.dismiss_.add(i, simpleNotificationProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addHave(int i, SimpleNotificationProto simpleNotificationProto) {
        simpleNotificationProto.getClass();
        ensureHaveIsMutable();
        this.have_.add(i, simpleNotificationProto);
    }

    public static ReSyncNotificationProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ReSyncNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ReSyncNotificationProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ReSyncNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ReSyncNotificationProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ReSyncNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ReSyncNotificationProto parseFrom(InputStream inputStream) throws IOException {
        return (ReSyncNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ReSyncNotificationProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ReSyncNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ReSyncNotificationProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ReSyncNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ReSyncNotificationProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ReSyncNotificationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
