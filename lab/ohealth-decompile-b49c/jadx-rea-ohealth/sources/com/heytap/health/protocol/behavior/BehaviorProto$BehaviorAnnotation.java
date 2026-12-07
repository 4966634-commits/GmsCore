package com.heytap.health.protocol.behavior;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.uj1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class BehaviorProto$BehaviorAnnotation extends GeneratedMessageLite<BehaviorProto$BehaviorAnnotation, Builder> implements BehaviorProto$BehaviorAnnotationOrBuilder {
    public static final int CODE_FIELD_NUMBER = 6;
    private static final BehaviorProto$BehaviorAnnotation DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 2;
    private static volatile Parser<BehaviorProto$BehaviorAnnotation> PARSER = null;
    public static final int SAMPLEFREQUENCY_FIELD_NUMBER = 4;
    public static final int SENSORS_FIELD_NUMBER = 3;
    public static final int SID_FIELD_NUMBER = 1;
    public static final int STATUS_FIELD_NUMBER = 5;
    private int code_;
    private int status_;
    private String sid_ = "";
    private String name_ = "";
    private String sensors_ = "";
    private String sampleFrequency_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<BehaviorProto$BehaviorAnnotation, Builder> implements BehaviorProto$BehaviorAnnotationOrBuilder {
        public Builder clearCode() {
            copyOnWrite();
            ((BehaviorProto$BehaviorAnnotation) this.instance).clearCode();
            return this;
        }

        public Builder clearName() {
            copyOnWrite();
            ((BehaviorProto$BehaviorAnnotation) this.instance).clearName();
            return this;
        }

        public Builder clearSampleFrequency() {
            copyOnWrite();
            ((BehaviorProto$BehaviorAnnotation) this.instance).clearSampleFrequency();
            return this;
        }

        public Builder clearSensors() {
            copyOnWrite();
            ((BehaviorProto$BehaviorAnnotation) this.instance).clearSensors();
            return this;
        }

        public Builder clearSid() {
            copyOnWrite();
            ((BehaviorProto$BehaviorAnnotation) this.instance).clearSid();
            return this;
        }

        public Builder clearStatus() {
            copyOnWrite();
            ((BehaviorProto$BehaviorAnnotation) this.instance).clearStatus();
            return this;
        }

        @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
        public int getCode() {
            return ((BehaviorProto$BehaviorAnnotation) this.instance).getCode();
        }

        @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
        public String getName() {
            return ((BehaviorProto$BehaviorAnnotation) this.instance).getName();
        }

        @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
        public ByteString getNameBytes() {
            return ((BehaviorProto$BehaviorAnnotation) this.instance).getNameBytes();
        }

        @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
        public String getSampleFrequency() {
            return ((BehaviorProto$BehaviorAnnotation) this.instance).getSampleFrequency();
        }

        @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
        public ByteString getSampleFrequencyBytes() {
            return ((BehaviorProto$BehaviorAnnotation) this.instance).getSampleFrequencyBytes();
        }

        @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
        public String getSensors() {
            return ((BehaviorProto$BehaviorAnnotation) this.instance).getSensors();
        }

        @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
        public ByteString getSensorsBytes() {
            return ((BehaviorProto$BehaviorAnnotation) this.instance).getSensorsBytes();
        }

        @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
        public String getSid() {
            return ((BehaviorProto$BehaviorAnnotation) this.instance).getSid();
        }

        @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
        public ByteString getSidBytes() {
            return ((BehaviorProto$BehaviorAnnotation) this.instance).getSidBytes();
        }

        @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
        public int getStatus() {
            return ((BehaviorProto$BehaviorAnnotation) this.instance).getStatus();
        }

        public Builder setCode(int i) {
            copyOnWrite();
            ((BehaviorProto$BehaviorAnnotation) this.instance).setCode(i);
            return this;
        }

        public Builder setName(String str) {
            copyOnWrite();
            ((BehaviorProto$BehaviorAnnotation) this.instance).setName(str);
            return this;
        }

        public Builder setNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BehaviorProto$BehaviorAnnotation) this.instance).setNameBytes(byteString);
            return this;
        }

        public Builder setSampleFrequency(String str) {
            copyOnWrite();
            ((BehaviorProto$BehaviorAnnotation) this.instance).setSampleFrequency(str);
            return this;
        }

        public Builder setSampleFrequencyBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BehaviorProto$BehaviorAnnotation) this.instance).setSampleFrequencyBytes(byteString);
            return this;
        }

        public Builder setSensors(String str) {
            copyOnWrite();
            ((BehaviorProto$BehaviorAnnotation) this.instance).setSensors(str);
            return this;
        }

        public Builder setSensorsBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BehaviorProto$BehaviorAnnotation) this.instance).setSensorsBytes(byteString);
            return this;
        }

        public Builder setSid(String str) {
            copyOnWrite();
            ((BehaviorProto$BehaviorAnnotation) this.instance).setSid(str);
            return this;
        }

        public Builder setSidBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((BehaviorProto$BehaviorAnnotation) this.instance).setSidBytes(byteString);
            return this;
        }

        public Builder setStatus(int i) {
            copyOnWrite();
            ((BehaviorProto$BehaviorAnnotation) this.instance).setStatus(i);
            return this;
        }

        private Builder() {
            super(BehaviorProto$BehaviorAnnotation.DEFAULT_INSTANCE);
        }
    }

    static {
        BehaviorProto$BehaviorAnnotation behaviorProto$BehaviorAnnotation = new BehaviorProto$BehaviorAnnotation();
        DEFAULT_INSTANCE = behaviorProto$BehaviorAnnotation;
        GeneratedMessageLite.registerDefaultInstance(BehaviorProto$BehaviorAnnotation.class, behaviorProto$BehaviorAnnotation);
    }

    private BehaviorProto$BehaviorAnnotation() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCode() {
        this.code_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSampleFrequency() {
        this.sampleFrequency_ = getDefaultInstance().getSampleFrequency();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSensors() {
        this.sensors_ = getDefaultInstance().getSensors();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSid() {
        this.sid_ = getDefaultInstance().getSid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStatus() {
        this.status_ = 0;
    }

    public static BehaviorProto$BehaviorAnnotation getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static BehaviorProto$BehaviorAnnotation parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BehaviorProto$BehaviorAnnotation) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BehaviorProto$BehaviorAnnotation parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BehaviorProto$BehaviorAnnotation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BehaviorProto$BehaviorAnnotation> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCode(int i) {
        this.code_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSampleFrequency(String str) {
        str.getClass();
        this.sampleFrequency_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSampleFrequencyBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.sampleFrequency_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSensors(String str) {
        str.getClass();
        this.sensors_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSensorsBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.sensors_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSid(String str) {
        str.getClass();
        this.sid_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSidBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.sid_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStatus(int i) {
        this.status_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uj1.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new BehaviorProto$BehaviorAnnotation();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005\u0004\u0006\u0004", new Object[]{"sid_", "name_", "sensors_", "sampleFrequency_", "status_", "code_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BehaviorProto$BehaviorAnnotation> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BehaviorProto$BehaviorAnnotation.class) {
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

    @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
    public String getName() {
        return this.name_;
    }

    @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
    public String getSampleFrequency() {
        return this.sampleFrequency_;
    }

    @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
    public ByteString getSampleFrequencyBytes() {
        return ByteString.copyFromUtf8(this.sampleFrequency_);
    }

    @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
    public String getSensors() {
        return this.sensors_;
    }

    @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
    public ByteString getSensorsBytes() {
        return ByteString.copyFromUtf8(this.sensors_);
    }

    @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
    public String getSid() {
        return this.sid_;
    }

    @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
    public ByteString getSidBytes() {
        return ByteString.copyFromUtf8(this.sid_);
    }

    @Override // com.heytap.health.protocol.behavior.BehaviorProto$BehaviorAnnotationOrBuilder
    public int getStatus() {
        return this.status_;
    }

    public static Builder newBuilder(BehaviorProto$BehaviorAnnotation behaviorProto$BehaviorAnnotation) {
        return DEFAULT_INSTANCE.createBuilder(behaviorProto$BehaviorAnnotation);
    }

    public static BehaviorProto$BehaviorAnnotation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BehaviorProto$BehaviorAnnotation) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BehaviorProto$BehaviorAnnotation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BehaviorProto$BehaviorAnnotation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BehaviorProto$BehaviorAnnotation parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BehaviorProto$BehaviorAnnotation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BehaviorProto$BehaviorAnnotation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BehaviorProto$BehaviorAnnotation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BehaviorProto$BehaviorAnnotation parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BehaviorProto$BehaviorAnnotation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BehaviorProto$BehaviorAnnotation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BehaviorProto$BehaviorAnnotation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BehaviorProto$BehaviorAnnotation parseFrom(InputStream inputStream) throws IOException {
        return (BehaviorProto$BehaviorAnnotation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BehaviorProto$BehaviorAnnotation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BehaviorProto$BehaviorAnnotation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BehaviorProto$BehaviorAnnotation parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BehaviorProto$BehaviorAnnotation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BehaviorProto$BehaviorAnnotation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BehaviorProto$BehaviorAnnotation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
