package com.heytap.health.linkage.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.linkage.proto.LinkageDeviceProto$LinkageDeviceInfo;
import com.oplus.aiunit.vision.cva;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class LinkageDeviceProto$DeviceInfoList extends GeneratedMessageLite<LinkageDeviceProto$DeviceInfoList, Builder> implements LinkageDeviceProto$DeviceInfoListOrBuilder {
    private static final LinkageDeviceProto$DeviceInfoList DEFAULT_INSTANCE;
    public static final int DEVICEINFOLIST_FIELD_NUMBER = 1;
    private static volatile Parser<LinkageDeviceProto$DeviceInfoList> PARSER;
    private Internal.ProtobufList<LinkageDeviceProto$LinkageDeviceInfo> deviceInfoList_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<LinkageDeviceProto$DeviceInfoList, Builder> implements LinkageDeviceProto$DeviceInfoListOrBuilder {
        public Builder addAllDeviceInfoList(Iterable<? extends LinkageDeviceProto$LinkageDeviceInfo> iterable) {
            copyOnWrite();
            ((LinkageDeviceProto$DeviceInfoList) this.instance).addAllDeviceInfoList(iterable);
            return this;
        }

        public Builder addDeviceInfoList(LinkageDeviceProto$LinkageDeviceInfo linkageDeviceProto$LinkageDeviceInfo) {
            copyOnWrite();
            ((LinkageDeviceProto$DeviceInfoList) this.instance).addDeviceInfoList(linkageDeviceProto$LinkageDeviceInfo);
            return this;
        }

        public Builder clearDeviceInfoList() {
            copyOnWrite();
            ((LinkageDeviceProto$DeviceInfoList) this.instance).clearDeviceInfoList();
            return this;
        }

        @Override // com.heytap.health.linkage.proto.LinkageDeviceProto$DeviceInfoListOrBuilder
        public LinkageDeviceProto$LinkageDeviceInfo getDeviceInfoList(int i) {
            return ((LinkageDeviceProto$DeviceInfoList) this.instance).getDeviceInfoList(i);
        }

        @Override // com.heytap.health.linkage.proto.LinkageDeviceProto$DeviceInfoListOrBuilder
        public int getDeviceInfoListCount() {
            return ((LinkageDeviceProto$DeviceInfoList) this.instance).getDeviceInfoListCount();
        }

        @Override // com.heytap.health.linkage.proto.LinkageDeviceProto$DeviceInfoListOrBuilder
        public List<LinkageDeviceProto$LinkageDeviceInfo> getDeviceInfoListList() {
            return Collections.unmodifiableList(((LinkageDeviceProto$DeviceInfoList) this.instance).getDeviceInfoListList());
        }

        public Builder removeDeviceInfoList(int i) {
            copyOnWrite();
            ((LinkageDeviceProto$DeviceInfoList) this.instance).removeDeviceInfoList(i);
            return this;
        }

        public Builder setDeviceInfoList(int i, LinkageDeviceProto$LinkageDeviceInfo linkageDeviceProto$LinkageDeviceInfo) {
            copyOnWrite();
            ((LinkageDeviceProto$DeviceInfoList) this.instance).setDeviceInfoList(i, linkageDeviceProto$LinkageDeviceInfo);
            return this;
        }

        private Builder() {
            super(LinkageDeviceProto$DeviceInfoList.DEFAULT_INSTANCE);
        }

        public Builder addDeviceInfoList(int i, LinkageDeviceProto$LinkageDeviceInfo linkageDeviceProto$LinkageDeviceInfo) {
            copyOnWrite();
            ((LinkageDeviceProto$DeviceInfoList) this.instance).addDeviceInfoList(i, linkageDeviceProto$LinkageDeviceInfo);
            return this;
        }

        public Builder setDeviceInfoList(int i, LinkageDeviceProto$LinkageDeviceInfo.Builder builder) {
            copyOnWrite();
            ((LinkageDeviceProto$DeviceInfoList) this.instance).setDeviceInfoList(i, builder.build());
            return this;
        }

        public Builder addDeviceInfoList(LinkageDeviceProto$LinkageDeviceInfo.Builder builder) {
            copyOnWrite();
            ((LinkageDeviceProto$DeviceInfoList) this.instance).addDeviceInfoList(builder.build());
            return this;
        }

        public Builder addDeviceInfoList(int i, LinkageDeviceProto$LinkageDeviceInfo.Builder builder) {
            copyOnWrite();
            ((LinkageDeviceProto$DeviceInfoList) this.instance).addDeviceInfoList(i, builder.build());
            return this;
        }
    }

    static {
        LinkageDeviceProto$DeviceInfoList linkageDeviceProto$DeviceInfoList = new LinkageDeviceProto$DeviceInfoList();
        DEFAULT_INSTANCE = linkageDeviceProto$DeviceInfoList;
        GeneratedMessageLite.registerDefaultInstance(LinkageDeviceProto$DeviceInfoList.class, linkageDeviceProto$DeviceInfoList);
    }

    private LinkageDeviceProto$DeviceInfoList() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDeviceInfoList(Iterable<? extends LinkageDeviceProto$LinkageDeviceInfo> iterable) {
        ensureDeviceInfoListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.deviceInfoList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDeviceInfoList(LinkageDeviceProto$LinkageDeviceInfo linkageDeviceProto$LinkageDeviceInfo) {
        linkageDeviceProto$LinkageDeviceInfo.getClass();
        ensureDeviceInfoListIsMutable();
        this.deviceInfoList_.add(linkageDeviceProto$LinkageDeviceInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceInfoList() {
        this.deviceInfoList_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureDeviceInfoListIsMutable() {
        Internal.ProtobufList<LinkageDeviceProto$LinkageDeviceInfo> protobufList = this.deviceInfoList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.deviceInfoList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static LinkageDeviceProto$DeviceInfoList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static LinkageDeviceProto$DeviceInfoList parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LinkageDeviceProto$DeviceInfoList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LinkageDeviceProto$DeviceInfoList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LinkageDeviceProto$DeviceInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<LinkageDeviceProto$DeviceInfoList> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeDeviceInfoList(int i) {
        ensureDeviceInfoListIsMutable();
        this.deviceInfoList_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceInfoList(int i, LinkageDeviceProto$LinkageDeviceInfo linkageDeviceProto$LinkageDeviceInfo) {
        linkageDeviceProto$LinkageDeviceInfo.getClass();
        ensureDeviceInfoListIsMutable();
        this.deviceInfoList_.set(i, linkageDeviceProto$LinkageDeviceInfo);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = cva.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new LinkageDeviceProto$DeviceInfoList();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"deviceInfoList_", LinkageDeviceProto$LinkageDeviceInfo.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LinkageDeviceProto$DeviceInfoList> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (LinkageDeviceProto$DeviceInfoList.class) {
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

    @Override // com.heytap.health.linkage.proto.LinkageDeviceProto$DeviceInfoListOrBuilder
    public LinkageDeviceProto$LinkageDeviceInfo getDeviceInfoList(int i) {
        return this.deviceInfoList_.get(i);
    }

    @Override // com.heytap.health.linkage.proto.LinkageDeviceProto$DeviceInfoListOrBuilder
    public int getDeviceInfoListCount() {
        return this.deviceInfoList_.size();
    }

    @Override // com.heytap.health.linkage.proto.LinkageDeviceProto$DeviceInfoListOrBuilder
    public List<LinkageDeviceProto$LinkageDeviceInfo> getDeviceInfoListList() {
        return this.deviceInfoList_;
    }

    public LinkageDeviceProto$LinkageDeviceInfoOrBuilder getDeviceInfoListOrBuilder(int i) {
        return this.deviceInfoList_.get(i);
    }

    public List<? extends LinkageDeviceProto$LinkageDeviceInfoOrBuilder> getDeviceInfoListOrBuilderList() {
        return this.deviceInfoList_;
    }

    public static Builder newBuilder(LinkageDeviceProto$DeviceInfoList linkageDeviceProto$DeviceInfoList) {
        return DEFAULT_INSTANCE.createBuilder(linkageDeviceProto$DeviceInfoList);
    }

    public static LinkageDeviceProto$DeviceInfoList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LinkageDeviceProto$DeviceInfoList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LinkageDeviceProto$DeviceInfoList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LinkageDeviceProto$DeviceInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static LinkageDeviceProto$DeviceInfoList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LinkageDeviceProto$DeviceInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDeviceInfoList(int i, LinkageDeviceProto$LinkageDeviceInfo linkageDeviceProto$LinkageDeviceInfo) {
        linkageDeviceProto$LinkageDeviceInfo.getClass();
        ensureDeviceInfoListIsMutable();
        this.deviceInfoList_.add(i, linkageDeviceProto$LinkageDeviceInfo);
    }

    public static LinkageDeviceProto$DeviceInfoList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LinkageDeviceProto$DeviceInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LinkageDeviceProto$DeviceInfoList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LinkageDeviceProto$DeviceInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LinkageDeviceProto$DeviceInfoList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LinkageDeviceProto$DeviceInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LinkageDeviceProto$DeviceInfoList parseFrom(InputStream inputStream) throws IOException {
        return (LinkageDeviceProto$DeviceInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LinkageDeviceProto$DeviceInfoList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LinkageDeviceProto$DeviceInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LinkageDeviceProto$DeviceInfoList parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LinkageDeviceProto$DeviceInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LinkageDeviceProto$DeviceInfoList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LinkageDeviceProto$DeviceInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
