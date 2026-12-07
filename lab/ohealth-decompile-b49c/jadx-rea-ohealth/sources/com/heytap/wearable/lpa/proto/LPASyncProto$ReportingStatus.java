package com.heytap.wearable.lpa.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.rpa;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class LPASyncProto$ReportingStatus extends GeneratedMessageLite<LPASyncProto$ReportingStatus, Builder> implements LPASyncProto$ReportingStatusOrBuilder {
    public static final int ACTIVE_ICCID_FIELD_NUMBER = 1;
    private static final LPASyncProto$ReportingStatus DEFAULT_INSTANCE;
    private static volatile Parser<LPASyncProto$ReportingStatus> PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 2;
    private String activeIccid_ = "";
    private int status_;

    public static final class Builder extends GeneratedMessageLite.Builder<LPASyncProto$ReportingStatus, Builder> implements LPASyncProto$ReportingStatusOrBuilder {
        public Builder clearActiveIccid() {
            copyOnWrite();
            ((LPASyncProto$ReportingStatus) this.instance).clearActiveIccid();
            return this;
        }

        public Builder clearStatus() {
            copyOnWrite();
            ((LPASyncProto$ReportingStatus) this.instance).clearStatus();
            return this;
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$ReportingStatusOrBuilder
        public String getActiveIccid() {
            return ((LPASyncProto$ReportingStatus) this.instance).getActiveIccid();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$ReportingStatusOrBuilder
        public ByteString getActiveIccidBytes() {
            return ((LPASyncProto$ReportingStatus) this.instance).getActiveIccidBytes();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$ReportingStatusOrBuilder
        public int getStatus() {
            return ((LPASyncProto$ReportingStatus) this.instance).getStatus();
        }

        public Builder setActiveIccid(String str) {
            copyOnWrite();
            ((LPASyncProto$ReportingStatus) this.instance).setActiveIccid(str);
            return this;
        }

        public Builder setActiveIccidBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LPASyncProto$ReportingStatus) this.instance).setActiveIccidBytes(byteString);
            return this;
        }

        public Builder setStatus(int i) {
            copyOnWrite();
            ((LPASyncProto$ReportingStatus) this.instance).setStatus(i);
            return this;
        }

        private Builder() {
            super(LPASyncProto$ReportingStatus.DEFAULT_INSTANCE);
        }
    }

    static {
        LPASyncProto$ReportingStatus lPASyncProto$ReportingStatus = new LPASyncProto$ReportingStatus();
        DEFAULT_INSTANCE = lPASyncProto$ReportingStatus;
        GeneratedMessageLite.registerDefaultInstance(LPASyncProto$ReportingStatus.class, lPASyncProto$ReportingStatus);
    }

    private LPASyncProto$ReportingStatus() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearActiveIccid() {
        this.activeIccid_ = getDefaultInstance().getActiveIccid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStatus() {
        this.status_ = 0;
    }

    public static LPASyncProto$ReportingStatus getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static LPASyncProto$ReportingStatus parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$ReportingStatus) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$ReportingStatus parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LPASyncProto$ReportingStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<LPASyncProto$ReportingStatus> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActiveIccid(String str) {
        str.getClass();
        this.activeIccid_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActiveIccidBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.activeIccid_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStatus(int i) {
        this.status_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = rpa.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new LPASyncProto$ReportingStatus();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0004", new Object[]{"activeIccid_", "status_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LPASyncProto$ReportingStatus> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (LPASyncProto$ReportingStatus.class) {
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

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$ReportingStatusOrBuilder
    public String getActiveIccid() {
        return this.activeIccid_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$ReportingStatusOrBuilder
    public ByteString getActiveIccidBytes() {
        return ByteString.copyFromUtf8(this.activeIccid_);
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$ReportingStatusOrBuilder
    public int getStatus() {
        return this.status_;
    }

    public static Builder newBuilder(LPASyncProto$ReportingStatus lPASyncProto$ReportingStatus) {
        return DEFAULT_INSTANCE.createBuilder(lPASyncProto$ReportingStatus);
    }

    public static LPASyncProto$ReportingStatus parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$ReportingStatus) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$ReportingStatus parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$ReportingStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static LPASyncProto$ReportingStatus parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LPASyncProto$ReportingStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static LPASyncProto$ReportingStatus parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$ReportingStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LPASyncProto$ReportingStatus parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LPASyncProto$ReportingStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LPASyncProto$ReportingStatus parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$ReportingStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LPASyncProto$ReportingStatus parseFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$ReportingStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$ReportingStatus parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$ReportingStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$ReportingStatus parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LPASyncProto$ReportingStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LPASyncProto$ReportingStatus parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$ReportingStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
