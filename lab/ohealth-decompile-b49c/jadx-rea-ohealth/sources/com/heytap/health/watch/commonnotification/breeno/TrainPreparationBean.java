package com.heytap.health.watch.commonnotification.breeno;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class TrainPreparationBean extends GeneratedMessageLite<TrainPreparationBean, Builder> implements TrainPreparationBeanOrBuilder {
    private static final TrainPreparationBean DEFAULT_INSTANCE;
    public static final int ENDPLACE_FIELD_NUMBER = 5;
    private static volatile Parser<TrainPreparationBean> PARSER = null;
    public static final int STARTPLACE_FIELD_NUMBER = 4;
    public static final int TAKEOFFDATE_FIELD_NUMBER = 2;
    public static final int TAKEOFFTIME_FIELD_NUMBER = 3;
    public static final int TRAINNUMBER_FIELD_NUMBER = 1;
    private String trainNumber_ = "";
    private String takeOffDate_ = "";
    private String takeOffTime_ = "";
    private String startPlace_ = "";
    private String endPlace_ = "";

    /* renamed from: com.heytap.health.watch.commonnotification.breeno.TrainPreparationBean$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class Builder extends GeneratedMessageLite.Builder<TrainPreparationBean, Builder> implements TrainPreparationBeanOrBuilder {
        public Builder clearEndPlace() {
            copyOnWrite();
            ((TrainPreparationBean) this.instance).clearEndPlace();
            return this;
        }

        public Builder clearStartPlace() {
            copyOnWrite();
            ((TrainPreparationBean) this.instance).clearStartPlace();
            return this;
        }

        public Builder clearTakeOffDate() {
            copyOnWrite();
            ((TrainPreparationBean) this.instance).clearTakeOffDate();
            return this;
        }

        public Builder clearTakeOffTime() {
            copyOnWrite();
            ((TrainPreparationBean) this.instance).clearTakeOffTime();
            return this;
        }

        public Builder clearTrainNumber() {
            copyOnWrite();
            ((TrainPreparationBean) this.instance).clearTrainNumber();
            return this;
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
        public String getEndPlace() {
            return ((TrainPreparationBean) this.instance).getEndPlace();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
        public ByteString getEndPlaceBytes() {
            return ((TrainPreparationBean) this.instance).getEndPlaceBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
        public String getStartPlace() {
            return ((TrainPreparationBean) this.instance).getStartPlace();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
        public ByteString getStartPlaceBytes() {
            return ((TrainPreparationBean) this.instance).getStartPlaceBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
        public String getTakeOffDate() {
            return ((TrainPreparationBean) this.instance).getTakeOffDate();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
        public ByteString getTakeOffDateBytes() {
            return ((TrainPreparationBean) this.instance).getTakeOffDateBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
        public String getTakeOffTime() {
            return ((TrainPreparationBean) this.instance).getTakeOffTime();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
        public ByteString getTakeOffTimeBytes() {
            return ((TrainPreparationBean) this.instance).getTakeOffTimeBytes();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
        public String getTrainNumber() {
            return ((TrainPreparationBean) this.instance).getTrainNumber();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
        public ByteString getTrainNumberBytes() {
            return ((TrainPreparationBean) this.instance).getTrainNumberBytes();
        }

        public Builder setEndPlace(String str) {
            copyOnWrite();
            ((TrainPreparationBean) this.instance).setEndPlace(str);
            return this;
        }

        public Builder setEndPlaceBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((TrainPreparationBean) this.instance).setEndPlaceBytes(byteString);
            return this;
        }

        public Builder setStartPlace(String str) {
            copyOnWrite();
            ((TrainPreparationBean) this.instance).setStartPlace(str);
            return this;
        }

        public Builder setStartPlaceBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((TrainPreparationBean) this.instance).setStartPlaceBytes(byteString);
            return this;
        }

        public Builder setTakeOffDate(String str) {
            copyOnWrite();
            ((TrainPreparationBean) this.instance).setTakeOffDate(str);
            return this;
        }

        public Builder setTakeOffDateBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((TrainPreparationBean) this.instance).setTakeOffDateBytes(byteString);
            return this;
        }

        public Builder setTakeOffTime(String str) {
            copyOnWrite();
            ((TrainPreparationBean) this.instance).setTakeOffTime(str);
            return this;
        }

        public Builder setTakeOffTimeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((TrainPreparationBean) this.instance).setTakeOffTimeBytes(byteString);
            return this;
        }

        public Builder setTrainNumber(String str) {
            copyOnWrite();
            ((TrainPreparationBean) this.instance).setTrainNumber(str);
            return this;
        }

        public Builder setTrainNumberBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((TrainPreparationBean) this.instance).setTrainNumberBytes(byteString);
            return this;
        }

        private Builder() {
            super(TrainPreparationBean.DEFAULT_INSTANCE);
        }
    }

    static {
        TrainPreparationBean trainPreparationBean = new TrainPreparationBean();
        DEFAULT_INSTANCE = trainPreparationBean;
        GeneratedMessageLite.registerDefaultInstance(TrainPreparationBean.class, trainPreparationBean);
    }

    private TrainPreparationBean() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEndPlace() {
        this.endPlace_ = getDefaultInstance().getEndPlace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartPlace() {
        this.startPlace_ = getDefaultInstance().getStartPlace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTakeOffDate() {
        this.takeOffDate_ = getDefaultInstance().getTakeOffDate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTakeOffTime() {
        this.takeOffTime_ = getDefaultInstance().getTakeOffTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTrainNumber() {
        this.trainNumber_ = getDefaultInstance().getTrainNumber();
    }

    public static TrainPreparationBean getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static TrainPreparationBean parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (TrainPreparationBean) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static TrainPreparationBean parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (TrainPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<TrainPreparationBean> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndPlace(String str) {
        str.getClass();
        this.endPlace_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndPlaceBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.endPlace_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartPlace(String str) {
        str.getClass();
        this.startPlace_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartPlaceBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.startPlace_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTakeOffDate(String str) {
        str.getClass();
        this.takeOffDate_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTakeOffDateBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.takeOffDate_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTakeOffTime(String str) {
        str.getClass();
        this.takeOffTime_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTakeOffTimeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.takeOffTime_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainNumber(String str) {
        str.getClass();
        this.trainNumber_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrainNumberBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.trainNumber_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new TrainPreparationBean();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ", new Object[]{"trainNumber_", "takeOffDate_", "takeOffTime_", "startPlace_", "endPlace_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<TrainPreparationBean> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (TrainPreparationBean.class) {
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

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
    public String getEndPlace() {
        return this.endPlace_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
    public ByteString getEndPlaceBytes() {
        return ByteString.copyFromUtf8(this.endPlace_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
    public String getStartPlace() {
        return this.startPlace_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
    public ByteString getStartPlaceBytes() {
        return ByteString.copyFromUtf8(this.startPlace_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
    public String getTakeOffDate() {
        return this.takeOffDate_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
    public ByteString getTakeOffDateBytes() {
        return ByteString.copyFromUtf8(this.takeOffDate_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
    public String getTakeOffTime() {
        return this.takeOffTime_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
    public ByteString getTakeOffTimeBytes() {
        return ByteString.copyFromUtf8(this.takeOffTime_);
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
    public String getTrainNumber() {
        return this.trainNumber_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.TrainPreparationBeanOrBuilder
    public ByteString getTrainNumberBytes() {
        return ByteString.copyFromUtf8(this.trainNumber_);
    }

    public static Builder newBuilder(TrainPreparationBean trainPreparationBean) {
        return DEFAULT_INSTANCE.createBuilder(trainPreparationBean);
    }

    public static TrainPreparationBean parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TrainPreparationBean) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static TrainPreparationBean parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TrainPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static TrainPreparationBean parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (TrainPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static TrainPreparationBean parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TrainPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static TrainPreparationBean parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (TrainPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static TrainPreparationBean parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TrainPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static TrainPreparationBean parseFrom(InputStream inputStream) throws IOException {
        return (TrainPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static TrainPreparationBean parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TrainPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static TrainPreparationBean parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (TrainPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static TrainPreparationBean parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TrainPreparationBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
