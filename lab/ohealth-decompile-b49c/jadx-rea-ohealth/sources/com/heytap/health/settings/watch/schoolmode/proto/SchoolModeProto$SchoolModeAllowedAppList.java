package com.heytap.health.settings.watch.schoolmode.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$SchoolModeAppInfo;
import com.oplus.aiunit.vision.jsh;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class SchoolModeProto$SchoolModeAllowedAppList extends GeneratedMessageLite<SchoolModeProto$SchoolModeAllowedAppList, Builder> implements SchoolModeProto$SchoolModeAllowedAppListOrBuilder {
    public static final int APPLIST_FIELD_NUMBER = 2;
    private static final SchoolModeProto$SchoolModeAllowedAppList DEFAULT_INSTANCE;
    private static volatile Parser<SchoolModeProto$SchoolModeAllowedAppList> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    private Internal.ProtobufList<SchoolModeProto$SchoolModeAppInfo> appList_ = GeneratedMessageLite.emptyProtobufList();
    private int type_;

    public static final class Builder extends GeneratedMessageLite.Builder<SchoolModeProto$SchoolModeAllowedAppList, Builder> implements SchoolModeProto$SchoolModeAllowedAppListOrBuilder {
        public Builder addAllAppList(Iterable<? extends SchoolModeProto$SchoolModeAppInfo> iterable) {
            copyOnWrite();
            ((SchoolModeProto$SchoolModeAllowedAppList) this.instance).addAllAppList(iterable);
            return this;
        }

        public Builder addAppList(SchoolModeProto$SchoolModeAppInfo schoolModeProto$SchoolModeAppInfo) {
            copyOnWrite();
            ((SchoolModeProto$SchoolModeAllowedAppList) this.instance).addAppList(schoolModeProto$SchoolModeAppInfo);
            return this;
        }

        public Builder clearAppList() {
            copyOnWrite();
            ((SchoolModeProto$SchoolModeAllowedAppList) this.instance).clearAppList();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((SchoolModeProto$SchoolModeAllowedAppList) this.instance).clearType();
            return this;
        }

        @Override // com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$SchoolModeAllowedAppListOrBuilder
        public SchoolModeProto$SchoolModeAppInfo getAppList(int i) {
            return ((SchoolModeProto$SchoolModeAllowedAppList) this.instance).getAppList(i);
        }

        @Override // com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$SchoolModeAllowedAppListOrBuilder
        public int getAppListCount() {
            return ((SchoolModeProto$SchoolModeAllowedAppList) this.instance).getAppListCount();
        }

        @Override // com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$SchoolModeAllowedAppListOrBuilder
        public List<SchoolModeProto$SchoolModeAppInfo> getAppListList() {
            return Collections.unmodifiableList(((SchoolModeProto$SchoolModeAllowedAppList) this.instance).getAppListList());
        }

        @Override // com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$SchoolModeAllowedAppListOrBuilder
        public int getType() {
            return ((SchoolModeProto$SchoolModeAllowedAppList) this.instance).getType();
        }

        public Builder removeAppList(int i) {
            copyOnWrite();
            ((SchoolModeProto$SchoolModeAllowedAppList) this.instance).removeAppList(i);
            return this;
        }

        public Builder setAppList(int i, SchoolModeProto$SchoolModeAppInfo schoolModeProto$SchoolModeAppInfo) {
            copyOnWrite();
            ((SchoolModeProto$SchoolModeAllowedAppList) this.instance).setAppList(i, schoolModeProto$SchoolModeAppInfo);
            return this;
        }

        public Builder setType(int i) {
            copyOnWrite();
            ((SchoolModeProto$SchoolModeAllowedAppList) this.instance).setType(i);
            return this;
        }

        private Builder() {
            super(SchoolModeProto$SchoolModeAllowedAppList.DEFAULT_INSTANCE);
        }

        public Builder addAppList(int i, SchoolModeProto$SchoolModeAppInfo schoolModeProto$SchoolModeAppInfo) {
            copyOnWrite();
            ((SchoolModeProto$SchoolModeAllowedAppList) this.instance).addAppList(i, schoolModeProto$SchoolModeAppInfo);
            return this;
        }

        public Builder setAppList(int i, SchoolModeProto$SchoolModeAppInfo.Builder builder) {
            copyOnWrite();
            ((SchoolModeProto$SchoolModeAllowedAppList) this.instance).setAppList(i, builder.build());
            return this;
        }

        public Builder addAppList(SchoolModeProto$SchoolModeAppInfo.Builder builder) {
            copyOnWrite();
            ((SchoolModeProto$SchoolModeAllowedAppList) this.instance).addAppList(builder.build());
            return this;
        }

        public Builder addAppList(int i, SchoolModeProto$SchoolModeAppInfo.Builder builder) {
            copyOnWrite();
            ((SchoolModeProto$SchoolModeAllowedAppList) this.instance).addAppList(i, builder.build());
            return this;
        }
    }

    static {
        SchoolModeProto$SchoolModeAllowedAppList schoolModeProto$SchoolModeAllowedAppList = new SchoolModeProto$SchoolModeAllowedAppList();
        DEFAULT_INSTANCE = schoolModeProto$SchoolModeAllowedAppList;
        GeneratedMessageLite.registerDefaultInstance(SchoolModeProto$SchoolModeAllowedAppList.class, schoolModeProto$SchoolModeAllowedAppList);
    }

    private SchoolModeProto$SchoolModeAllowedAppList() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllAppList(Iterable<? extends SchoolModeProto$SchoolModeAppInfo> iterable) {
        ensureAppListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.appList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAppList(SchoolModeProto$SchoolModeAppInfo schoolModeProto$SchoolModeAppInfo) {
        schoolModeProto$SchoolModeAppInfo.getClass();
        ensureAppListIsMutable();
        this.appList_.add(schoolModeProto$SchoolModeAppInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAppList() {
        this.appList_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    private void ensureAppListIsMutable() {
        Internal.ProtobufList<SchoolModeProto$SchoolModeAppInfo> protobufList = this.appList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.appList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static SchoolModeProto$SchoolModeAllowedAppList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static SchoolModeProto$SchoolModeAllowedAppList parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SchoolModeProto$SchoolModeAllowedAppList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SchoolModeProto$SchoolModeAllowedAppList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (SchoolModeProto$SchoolModeAllowedAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<SchoolModeProto$SchoolModeAllowedAppList> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAppList(int i) {
        ensureAppListIsMutable();
        this.appList_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppList(int i, SchoolModeProto$SchoolModeAppInfo schoolModeProto$SchoolModeAppInfo) {
        schoolModeProto$SchoolModeAppInfo.getClass();
        ensureAppListIsMutable();
        this.appList_.set(i, schoolModeProto$SchoolModeAppInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(int i) {
        this.type_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = jsh.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new SchoolModeProto$SchoolModeAllowedAppList();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"type_", "appList_", SchoolModeProto$SchoolModeAppInfo.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SchoolModeProto$SchoolModeAllowedAppList> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (SchoolModeProto$SchoolModeAllowedAppList.class) {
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

    @Override // com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$SchoolModeAllowedAppListOrBuilder
    public SchoolModeProto$SchoolModeAppInfo getAppList(int i) {
        return this.appList_.get(i);
    }

    @Override // com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$SchoolModeAllowedAppListOrBuilder
    public int getAppListCount() {
        return this.appList_.size();
    }

    @Override // com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$SchoolModeAllowedAppListOrBuilder
    public List<SchoolModeProto$SchoolModeAppInfo> getAppListList() {
        return this.appList_;
    }

    public SchoolModeProto$SchoolModeAppInfoOrBuilder getAppListOrBuilder(int i) {
        return this.appList_.get(i);
    }

    public List<? extends SchoolModeProto$SchoolModeAppInfoOrBuilder> getAppListOrBuilderList() {
        return this.appList_;
    }

    @Override // com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$SchoolModeAllowedAppListOrBuilder
    public int getType() {
        return this.type_;
    }

    public static Builder newBuilder(SchoolModeProto$SchoolModeAllowedAppList schoolModeProto$SchoolModeAllowedAppList) {
        return DEFAULT_INSTANCE.createBuilder(schoolModeProto$SchoolModeAllowedAppList);
    }

    public static SchoolModeProto$SchoolModeAllowedAppList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SchoolModeProto$SchoolModeAllowedAppList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SchoolModeProto$SchoolModeAllowedAppList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SchoolModeProto$SchoolModeAllowedAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static SchoolModeProto$SchoolModeAllowedAppList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (SchoolModeProto$SchoolModeAllowedAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAppList(int i, SchoolModeProto$SchoolModeAppInfo schoolModeProto$SchoolModeAppInfo) {
        schoolModeProto$SchoolModeAppInfo.getClass();
        ensureAppListIsMutable();
        this.appList_.add(i, schoolModeProto$SchoolModeAppInfo);
    }

    public static SchoolModeProto$SchoolModeAllowedAppList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SchoolModeProto$SchoolModeAllowedAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static SchoolModeProto$SchoolModeAllowedAppList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (SchoolModeProto$SchoolModeAllowedAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static SchoolModeProto$SchoolModeAllowedAppList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SchoolModeProto$SchoolModeAllowedAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static SchoolModeProto$SchoolModeAllowedAppList parseFrom(InputStream inputStream) throws IOException {
        return (SchoolModeProto$SchoolModeAllowedAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SchoolModeProto$SchoolModeAllowedAppList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SchoolModeProto$SchoolModeAllowedAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SchoolModeProto$SchoolModeAllowedAppList parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (SchoolModeProto$SchoolModeAllowedAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static SchoolModeProto$SchoolModeAllowedAppList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SchoolModeProto$SchoolModeAllowedAppList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
