package com.heytap.health.band.data;

import androidx.room.util.TableInfo;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public final class PressTestProto {

    /* renamed from: com.heytap.health.band.data.PressTestProto$1, reason: invalid class name */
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

    public enum DIRECTION implements Internal.EnumLite {
        REQUEST(0),
        RESPONSE(1),
        UNRECOGNIZED(-1);

        public static final int REQUEST_VALUE = 0;
        public static final int RESPONSE_VALUE = 1;
        private static final Internal.EnumLiteMap<DIRECTION> internalValueMap = new Internal.EnumLiteMap<DIRECTION>() { // from class: com.heytap.health.band.data.PressTestProto.DIRECTION.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public DIRECTION findValueByNumber(int i) {
                return DIRECTION.forNumber(i);
            }
        };
        private final int value;

        public static final class DIRECTIONVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new DIRECTIONVerifier();

            private DIRECTIONVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return DIRECTION.forNumber(i) != null;
            }
        }

        DIRECTION(int i) {
            this.value = i;
        }

        public static DIRECTION forNumber(int i) {
            if (i == 0) {
                return REQUEST;
            }
            if (i != 1) {
                return null;
            }
            return RESPONSE;
        }

        public static Internal.EnumLiteMap<DIRECTION> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return DIRECTIONVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static DIRECTION valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum DataType implements Internal.EnumLite {
        UNDEFINE(0),
        RANDOM(1),
        CUSTOM(2),
        UNRECOGNIZED(-1);

        public static final int CUSTOM_VALUE = 2;
        public static final int RANDOM_VALUE = 1;
        public static final int UNDEFINE_VALUE = 0;
        private static final Internal.EnumLiteMap<DataType> internalValueMap = new Internal.EnumLiteMap<DataType>() { // from class: com.heytap.health.band.data.PressTestProto.DataType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public DataType findValueByNumber(int i) {
                return DataType.forNumber(i);
            }
        };
        private final int value;

        public static final class DataTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new DataTypeVerifier();

            private DataTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return DataType.forNumber(i) != null;
            }
        }

        DataType(int i) {
            this.value = i;
        }

        public static DataType forNumber(int i) {
            if (i == 0) {
                return UNDEFINE;
            }
            if (i == 1) {
                return RANDOM;
            }
            if (i != 2) {
                return null;
            }
            return CUSTOM;
        }

        public static Internal.EnumLiteMap<DataType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return DataTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static DataType valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class PressRequest extends GeneratedMessageLite<PressRequest, Builder> implements PressRequestOrBuilder {
        public static final int DATATYPE_FIELD_NUMBER = 3;
        public static final int DATA_FIELD_NUMBER = 5;
        private static final PressRequest DEFAULT_INSTANCE;
        public static final int DIRECTION_FIELD_NUMBER = 2;
        public static final int INDEX_FIELD_NUMBER = 1;
        private static volatile Parser<PressRequest> PARSER = null;
        public static final int SENDTIME_FIELD_NUMBER = 4;
        private int dataType_;
        private ByteString data_ = ByteString.EMPTY;
        private int direction_;
        private int index_;
        private long sendTime_;

        public static final class Builder extends GeneratedMessageLite.Builder<PressRequest, Builder> implements PressRequestOrBuilder {
            public Builder clearData() {
                copyOnWrite();
                ((PressRequest) this.instance).clearData();
                return this;
            }

            public Builder clearDataType() {
                copyOnWrite();
                ((PressRequest) this.instance).clearDataType();
                return this;
            }

            public Builder clearDirection() {
                copyOnWrite();
                ((PressRequest) this.instance).clearDirection();
                return this;
            }

            public Builder clearIndex() {
                copyOnWrite();
                ((PressRequest) this.instance).clearIndex();
                return this;
            }

            public Builder clearSendTime() {
                copyOnWrite();
                ((PressRequest) this.instance).clearSendTime();
                return this;
            }

            @Override // com.heytap.health.band.data.PressTestProto.PressRequestOrBuilder
            public ByteString getData() {
                return ((PressRequest) this.instance).getData();
            }

            @Override // com.heytap.health.band.data.PressTestProto.PressRequestOrBuilder
            public DataType getDataType() {
                return ((PressRequest) this.instance).getDataType();
            }

            @Override // com.heytap.health.band.data.PressTestProto.PressRequestOrBuilder
            public int getDataTypeValue() {
                return ((PressRequest) this.instance).getDataTypeValue();
            }

            @Override // com.heytap.health.band.data.PressTestProto.PressRequestOrBuilder
            public DIRECTION getDirection() {
                return ((PressRequest) this.instance).getDirection();
            }

            @Override // com.heytap.health.band.data.PressTestProto.PressRequestOrBuilder
            public int getDirectionValue() {
                return ((PressRequest) this.instance).getDirectionValue();
            }

            @Override // com.heytap.health.band.data.PressTestProto.PressRequestOrBuilder
            public int getIndex() {
                return ((PressRequest) this.instance).getIndex();
            }

            @Override // com.heytap.health.band.data.PressTestProto.PressRequestOrBuilder
            public long getSendTime() {
                return ((PressRequest) this.instance).getSendTime();
            }

            public Builder setData(ByteString byteString) {
                copyOnWrite();
                ((PressRequest) this.instance).setData(byteString);
                return this;
            }

            public Builder setDataType(DataType dataType) {
                copyOnWrite();
                ((PressRequest) this.instance).setDataType(dataType);
                return this;
            }

            public Builder setDataTypeValue(int i) {
                copyOnWrite();
                ((PressRequest) this.instance).setDataTypeValue(i);
                return this;
            }

            public Builder setDirection(DIRECTION direction) {
                copyOnWrite();
                ((PressRequest) this.instance).setDirection(direction);
                return this;
            }

            public Builder setDirectionValue(int i) {
                copyOnWrite();
                ((PressRequest) this.instance).setDirectionValue(i);
                return this;
            }

            public Builder setIndex(int i) {
                copyOnWrite();
                ((PressRequest) this.instance).setIndex(i);
                return this;
            }

            public Builder setSendTime(long j) {
                copyOnWrite();
                ((PressRequest) this.instance).setSendTime(j);
                return this;
            }

            private Builder() {
                super(PressRequest.DEFAULT_INSTANCE);
            }
        }

        static {
            PressRequest pressRequest = new PressRequest();
            DEFAULT_INSTANCE = pressRequest;
            GeneratedMessageLite.registerDefaultInstance(PressRequest.class, pressRequest);
        }

        private PressRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = getDefaultInstance().getData();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDataType() {
            this.dataType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDirection() {
            this.direction_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIndex() {
            this.index_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSendTime() {
            this.sendTime_ = 0L;
        }

        public static PressRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static PressRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PressRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PressRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PressRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<PressRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(ByteString byteString) {
            byteString.getClass();
            this.data_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDataType(DataType dataType) {
            this.dataType_ = dataType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDataTypeValue(int i) {
            this.dataType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDirection(DIRECTION direction) {
            this.direction_ = direction.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDirectionValue(int i) {
            this.direction_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIndex(int i) {
            this.index_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSendTime(long j) {
            this.sendTime_ = j;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new PressRequest();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u000b\u0002\f\u0003\f\u0004\u0003\u0005\n", new Object[]{TableInfo.Index.DEFAULT_PREFIX, "direction_", "dataType_", "sendTime_", "data_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PressRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (PressRequest.class) {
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

        @Override // com.heytap.health.band.data.PressTestProto.PressRequestOrBuilder
        public ByteString getData() {
            return this.data_;
        }

        @Override // com.heytap.health.band.data.PressTestProto.PressRequestOrBuilder
        public DataType getDataType() {
            DataType dataTypeForNumber = DataType.forNumber(this.dataType_);
            return dataTypeForNumber == null ? DataType.UNRECOGNIZED : dataTypeForNumber;
        }

        @Override // com.heytap.health.band.data.PressTestProto.PressRequestOrBuilder
        public int getDataTypeValue() {
            return this.dataType_;
        }

        @Override // com.heytap.health.band.data.PressTestProto.PressRequestOrBuilder
        public DIRECTION getDirection() {
            DIRECTION directionForNumber = DIRECTION.forNumber(this.direction_);
            return directionForNumber == null ? DIRECTION.UNRECOGNIZED : directionForNumber;
        }

        @Override // com.heytap.health.band.data.PressTestProto.PressRequestOrBuilder
        public int getDirectionValue() {
            return this.direction_;
        }

        @Override // com.heytap.health.band.data.PressTestProto.PressRequestOrBuilder
        public int getIndex() {
            return this.index_;
        }

        @Override // com.heytap.health.band.data.PressTestProto.PressRequestOrBuilder
        public long getSendTime() {
            return this.sendTime_;
        }

        public static Builder newBuilder(PressRequest pressRequest) {
            return DEFAULT_INSTANCE.createBuilder(pressRequest);
        }

        public static PressRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PressRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PressRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PressRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PressRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PressRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PressRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PressRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PressRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PressRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PressRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PressRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PressRequest parseFrom(InputStream inputStream) throws IOException {
            return (PressRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PressRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PressRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PressRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PressRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PressRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PressRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface PressRequestOrBuilder extends MessageLiteOrBuilder {
        ByteString getData();

        DataType getDataType();

        int getDataTypeValue();

        DIRECTION getDirection();

        int getDirectionValue();

        int getIndex();

        long getSendTime();
    }

    private PressTestProto() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
