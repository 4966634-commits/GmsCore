package com.heytap.wearable.btnet.proto;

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

/* loaded from: classes7.dex */
public final class TimeProto extends GeneratedMessageLite<TimeProto, Builder> implements TimeProtoOrBuilder {
    public static final int DAY_FIELD_NUMBER = 3;
    private static final TimeProto DEFAULT_INSTANCE;
    public static final int HOUR_FIELD_NUMBER = 4;
    public static final int MINUTE_FIELD_NUMBER = 5;
    public static final int MONTH_FIELD_NUMBER = 2;
    private static volatile Parser<TimeProto> PARSER = null;
    public static final int SEC_FIELD_NUMBER = 6;
    public static final int TIMEZONE_FIELD_NUMBER = 7;
    public static final int YEAR_FIELD_NUMBER = 1;
    private int day_;
    private int hour_;
    private int minute_;
    private int month_;
    private int sec_;
    private String timezone_ = "";
    private int year_;

    /* renamed from: com.heytap.wearable.btnet.proto.TimeProto$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<TimeProto, Builder> implements TimeProtoOrBuilder {
        public Builder clearDay() {
            copyOnWrite();
            ((TimeProto) this.instance).clearDay();
            return this;
        }

        public Builder clearHour() {
            copyOnWrite();
            ((TimeProto) this.instance).clearHour();
            return this;
        }

        public Builder clearMinute() {
            copyOnWrite();
            ((TimeProto) this.instance).clearMinute();
            return this;
        }

        public Builder clearMonth() {
            copyOnWrite();
            ((TimeProto) this.instance).clearMonth();
            return this;
        }

        public Builder clearSec() {
            copyOnWrite();
            ((TimeProto) this.instance).clearSec();
            return this;
        }

        public Builder clearTimezone() {
            copyOnWrite();
            ((TimeProto) this.instance).clearTimezone();
            return this;
        }

        public Builder clearYear() {
            copyOnWrite();
            ((TimeProto) this.instance).clearYear();
            return this;
        }

        @Override // com.heytap.wearable.btnet.proto.TimeProtoOrBuilder
        public int getDay() {
            return ((TimeProto) this.instance).getDay();
        }

        @Override // com.heytap.wearable.btnet.proto.TimeProtoOrBuilder
        public int getHour() {
            return ((TimeProto) this.instance).getHour();
        }

        @Override // com.heytap.wearable.btnet.proto.TimeProtoOrBuilder
        public int getMinute() {
            return ((TimeProto) this.instance).getMinute();
        }

        @Override // com.heytap.wearable.btnet.proto.TimeProtoOrBuilder
        public int getMonth() {
            return ((TimeProto) this.instance).getMonth();
        }

        @Override // com.heytap.wearable.btnet.proto.TimeProtoOrBuilder
        public int getSec() {
            return ((TimeProto) this.instance).getSec();
        }

        @Override // com.heytap.wearable.btnet.proto.TimeProtoOrBuilder
        public String getTimezone() {
            return ((TimeProto) this.instance).getTimezone();
        }

        @Override // com.heytap.wearable.btnet.proto.TimeProtoOrBuilder
        public ByteString getTimezoneBytes() {
            return ((TimeProto) this.instance).getTimezoneBytes();
        }

        @Override // com.heytap.wearable.btnet.proto.TimeProtoOrBuilder
        public int getYear() {
            return ((TimeProto) this.instance).getYear();
        }

        public Builder setDay(int i) {
            copyOnWrite();
            ((TimeProto) this.instance).setDay(i);
            return this;
        }

        public Builder setHour(int i) {
            copyOnWrite();
            ((TimeProto) this.instance).setHour(i);
            return this;
        }

        public Builder setMinute(int i) {
            copyOnWrite();
            ((TimeProto) this.instance).setMinute(i);
            return this;
        }

        public Builder setMonth(int i) {
            copyOnWrite();
            ((TimeProto) this.instance).setMonth(i);
            return this;
        }

        public Builder setSec(int i) {
            copyOnWrite();
            ((TimeProto) this.instance).setSec(i);
            return this;
        }

        public Builder setTimezone(String str) {
            copyOnWrite();
            ((TimeProto) this.instance).setTimezone(str);
            return this;
        }

        public Builder setTimezoneBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((TimeProto) this.instance).setTimezoneBytes(byteString);
            return this;
        }

        public Builder setYear(int i) {
            copyOnWrite();
            ((TimeProto) this.instance).setYear(i);
            return this;
        }

        private Builder() {
            super(TimeProto.DEFAULT_INSTANCE);
        }
    }

    static {
        TimeProto timeProto = new TimeProto();
        DEFAULT_INSTANCE = timeProto;
        GeneratedMessageLite.registerDefaultInstance(TimeProto.class, timeProto);
    }

    private TimeProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDay() {
        this.day_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHour() {
        this.hour_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMinute() {
        this.minute_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMonth() {
        this.month_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSec() {
        this.sec_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimezone() {
        this.timezone_ = getDefaultInstance().getTimezone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearYear() {
        this.year_ = 0;
    }

    public static TimeProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static TimeProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (TimeProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static TimeProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (TimeProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<TimeProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDay(int i) {
        this.day_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHour(int i) {
        this.hour_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMinute(int i) {
        this.minute_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMonth(int i) {
        this.month_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSec(int i) {
        this.sec_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimezone(String str) {
        str.getClass();
        this.timezone_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimezoneBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.timezone_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setYear(int i) {
        this.year_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new TimeProto();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\u000b\u0004\u000b\u0005\u000b\u0006\u000b\u0007Ȉ", new Object[]{"year_", "month_", "day_", "hour_", "minute_", "sec_", "timezone_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<TimeProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (TimeProto.class) {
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

    @Override // com.heytap.wearable.btnet.proto.TimeProtoOrBuilder
    public int getDay() {
        return this.day_;
    }

    @Override // com.heytap.wearable.btnet.proto.TimeProtoOrBuilder
    public int getHour() {
        return this.hour_;
    }

    @Override // com.heytap.wearable.btnet.proto.TimeProtoOrBuilder
    public int getMinute() {
        return this.minute_;
    }

    @Override // com.heytap.wearable.btnet.proto.TimeProtoOrBuilder
    public int getMonth() {
        return this.month_;
    }

    @Override // com.heytap.wearable.btnet.proto.TimeProtoOrBuilder
    public int getSec() {
        return this.sec_;
    }

    @Override // com.heytap.wearable.btnet.proto.TimeProtoOrBuilder
    public String getTimezone() {
        return this.timezone_;
    }

    @Override // com.heytap.wearable.btnet.proto.TimeProtoOrBuilder
    public ByteString getTimezoneBytes() {
        return ByteString.copyFromUtf8(this.timezone_);
    }

    @Override // com.heytap.wearable.btnet.proto.TimeProtoOrBuilder
    public int getYear() {
        return this.year_;
    }

    public static Builder newBuilder(TimeProto timeProto) {
        return DEFAULT_INSTANCE.createBuilder(timeProto);
    }

    public static TimeProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TimeProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static TimeProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TimeProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static TimeProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (TimeProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static TimeProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TimeProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static TimeProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (TimeProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static TimeProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TimeProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static TimeProto parseFrom(InputStream inputStream) throws IOException {
        return (TimeProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static TimeProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TimeProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static TimeProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (TimeProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static TimeProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TimeProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
