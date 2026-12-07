package com.heytap.health.device.protocol.emergency;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyContactInfo;
import com.oplus.aiunit.vision.tv6;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class EmergencySettingProto$EmergencyContactInfoList extends GeneratedMessageLite<EmergencySettingProto$EmergencyContactInfoList, Builder> implements EmergencySettingProto$EmergencyContactInfoListOrBuilder {
    private static final EmergencySettingProto$EmergencyContactInfoList DEFAULT_INSTANCE;
    public static final int EMERGENCYCONTACTINFOLIST_FIELD_NUMBER = 1;
    private static volatile Parser<EmergencySettingProto$EmergencyContactInfoList> PARSER;
    private Internal.ProtobufList<EmergencySettingProto$EmergencyContactInfo> emergencyContactInfoList_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<EmergencySettingProto$EmergencyContactInfoList, Builder> implements EmergencySettingProto$EmergencyContactInfoListOrBuilder {
        public Builder addAllEmergencyContactInfoList(Iterable<? extends EmergencySettingProto$EmergencyContactInfo> iterable) {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyContactInfoList) this.instance).addAllEmergencyContactInfoList(iterable);
            return this;
        }

        public Builder addEmergencyContactInfoList(EmergencySettingProto$EmergencyContactInfo emergencySettingProto$EmergencyContactInfo) {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyContactInfoList) this.instance).addEmergencyContactInfoList(emergencySettingProto$EmergencyContactInfo);
            return this;
        }

        public Builder clearEmergencyContactInfoList() {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyContactInfoList) this.instance).clearEmergencyContactInfoList();
            return this;
        }

        @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyContactInfoListOrBuilder
        public EmergencySettingProto$EmergencyContactInfo getEmergencyContactInfoList(int i) {
            return ((EmergencySettingProto$EmergencyContactInfoList) this.instance).getEmergencyContactInfoList(i);
        }

        @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyContactInfoListOrBuilder
        public int getEmergencyContactInfoListCount() {
            return ((EmergencySettingProto$EmergencyContactInfoList) this.instance).getEmergencyContactInfoListCount();
        }

        @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyContactInfoListOrBuilder
        public List<EmergencySettingProto$EmergencyContactInfo> getEmergencyContactInfoListList() {
            return Collections.unmodifiableList(((EmergencySettingProto$EmergencyContactInfoList) this.instance).getEmergencyContactInfoListList());
        }

        public Builder removeEmergencyContactInfoList(int i) {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyContactInfoList) this.instance).removeEmergencyContactInfoList(i);
            return this;
        }

        public Builder setEmergencyContactInfoList(int i, EmergencySettingProto$EmergencyContactInfo emergencySettingProto$EmergencyContactInfo) {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyContactInfoList) this.instance).setEmergencyContactInfoList(i, emergencySettingProto$EmergencyContactInfo);
            return this;
        }

        private Builder() {
            super(EmergencySettingProto$EmergencyContactInfoList.DEFAULT_INSTANCE);
        }

        public Builder addEmergencyContactInfoList(int i, EmergencySettingProto$EmergencyContactInfo emergencySettingProto$EmergencyContactInfo) {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyContactInfoList) this.instance).addEmergencyContactInfoList(i, emergencySettingProto$EmergencyContactInfo);
            return this;
        }

        public Builder setEmergencyContactInfoList(int i, EmergencySettingProto$EmergencyContactInfo.Builder builder) {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyContactInfoList) this.instance).setEmergencyContactInfoList(i, builder.build());
            return this;
        }

        public Builder addEmergencyContactInfoList(EmergencySettingProto$EmergencyContactInfo.Builder builder) {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyContactInfoList) this.instance).addEmergencyContactInfoList(builder.build());
            return this;
        }

        public Builder addEmergencyContactInfoList(int i, EmergencySettingProto$EmergencyContactInfo.Builder builder) {
            copyOnWrite();
            ((EmergencySettingProto$EmergencyContactInfoList) this.instance).addEmergencyContactInfoList(i, builder.build());
            return this;
        }
    }

    static {
        EmergencySettingProto$EmergencyContactInfoList emergencySettingProto$EmergencyContactInfoList = new EmergencySettingProto$EmergencyContactInfoList();
        DEFAULT_INSTANCE = emergencySettingProto$EmergencyContactInfoList;
        GeneratedMessageLite.registerDefaultInstance(EmergencySettingProto$EmergencyContactInfoList.class, emergencySettingProto$EmergencyContactInfoList);
    }

    private EmergencySettingProto$EmergencyContactInfoList() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllEmergencyContactInfoList(Iterable<? extends EmergencySettingProto$EmergencyContactInfo> iterable) {
        ensureEmergencyContactInfoListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.emergencyContactInfoList_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEmergencyContactInfoList(EmergencySettingProto$EmergencyContactInfo emergencySettingProto$EmergencyContactInfo) {
        emergencySettingProto$EmergencyContactInfo.getClass();
        ensureEmergencyContactInfoListIsMutable();
        this.emergencyContactInfoList_.add(emergencySettingProto$EmergencyContactInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEmergencyContactInfoList() {
        this.emergencyContactInfoList_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureEmergencyContactInfoListIsMutable() {
        Internal.ProtobufList<EmergencySettingProto$EmergencyContactInfo> protobufList = this.emergencyContactInfoList_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.emergencyContactInfoList_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static EmergencySettingProto$EmergencyContactInfoList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static EmergencySettingProto$EmergencyContactInfoList parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (EmergencySettingProto$EmergencyContactInfoList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static EmergencySettingProto$EmergencyContactInfoList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (EmergencySettingProto$EmergencyContactInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<EmergencySettingProto$EmergencyContactInfoList> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeEmergencyContactInfoList(int i) {
        ensureEmergencyContactInfoListIsMutable();
        this.emergencyContactInfoList_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEmergencyContactInfoList(int i, EmergencySettingProto$EmergencyContactInfo emergencySettingProto$EmergencyContactInfo) {
        emergencySettingProto$EmergencyContactInfo.getClass();
        ensureEmergencyContactInfoListIsMutable();
        this.emergencyContactInfoList_.set(i, emergencySettingProto$EmergencyContactInfo);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = tv6.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new EmergencySettingProto$EmergencyContactInfoList();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"emergencyContactInfoList_", EmergencySettingProto$EmergencyContactInfo.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<EmergencySettingProto$EmergencyContactInfoList> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (EmergencySettingProto$EmergencyContactInfoList.class) {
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

    @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyContactInfoListOrBuilder
    public EmergencySettingProto$EmergencyContactInfo getEmergencyContactInfoList(int i) {
        return this.emergencyContactInfoList_.get(i);
    }

    @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyContactInfoListOrBuilder
    public int getEmergencyContactInfoListCount() {
        return this.emergencyContactInfoList_.size();
    }

    @Override // com.heytap.health.device.protocol.emergency.EmergencySettingProto$EmergencyContactInfoListOrBuilder
    public List<EmergencySettingProto$EmergencyContactInfo> getEmergencyContactInfoListList() {
        return this.emergencyContactInfoList_;
    }

    public EmergencySettingProto$EmergencyContactInfoOrBuilder getEmergencyContactInfoListOrBuilder(int i) {
        return this.emergencyContactInfoList_.get(i);
    }

    public List<? extends EmergencySettingProto$EmergencyContactInfoOrBuilder> getEmergencyContactInfoListOrBuilderList() {
        return this.emergencyContactInfoList_;
    }

    public static Builder newBuilder(EmergencySettingProto$EmergencyContactInfoList emergencySettingProto$EmergencyContactInfoList) {
        return DEFAULT_INSTANCE.createBuilder(emergencySettingProto$EmergencyContactInfoList);
    }

    public static EmergencySettingProto$EmergencyContactInfoList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EmergencySettingProto$EmergencyContactInfoList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static EmergencySettingProto$EmergencyContactInfoList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EmergencySettingProto$EmergencyContactInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static EmergencySettingProto$EmergencyContactInfoList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (EmergencySettingProto$EmergencyContactInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEmergencyContactInfoList(int i, EmergencySettingProto$EmergencyContactInfo emergencySettingProto$EmergencyContactInfo) {
        emergencySettingProto$EmergencyContactInfo.getClass();
        ensureEmergencyContactInfoListIsMutable();
        this.emergencyContactInfoList_.add(i, emergencySettingProto$EmergencyContactInfo);
    }

    public static EmergencySettingProto$EmergencyContactInfoList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EmergencySettingProto$EmergencyContactInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static EmergencySettingProto$EmergencyContactInfoList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (EmergencySettingProto$EmergencyContactInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static EmergencySettingProto$EmergencyContactInfoList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EmergencySettingProto$EmergencyContactInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static EmergencySettingProto$EmergencyContactInfoList parseFrom(InputStream inputStream) throws IOException {
        return (EmergencySettingProto$EmergencyContactInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static EmergencySettingProto$EmergencyContactInfoList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EmergencySettingProto$EmergencyContactInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static EmergencySettingProto$EmergencyContactInfoList parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (EmergencySettingProto$EmergencyContactInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static EmergencySettingProto$EmergencyContactInfoList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EmergencySettingProto$EmergencyContactInfoList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
