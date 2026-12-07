package com.heytap.sportwatch.proto;

import androidx.room.util.TableInfo;
import com.google.protobuf.AbstractMessageLite;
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
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class ScreenMirrorSportProto {

    /* renamed from: com.heytap.sportwatch.proto.ScreenMirrorSportProto$1, reason: invalid class name */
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

    public static final class AppCapability extends GeneratedMessageLite<AppCapability, Builder> implements AppCapabilityOrBuilder {
        public static final int APP_CAPABILITIES_FIELD_NUMBER = 3;
        public static final int APP_OS_TYPE_FIELD_NUMBER = 1;
        public static final int APP_VERSION_FIELD_NUMBER = 2;
        private static final AppCapability DEFAULT_INSTANCE;
        private static volatile Parser<AppCapability> PARSER;
        private static final Internal.ListAdapter.Converter<Integer, Capability> appCapabilities_converter_ = new Internal.ListAdapter.Converter<Integer, Capability>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.AppCapability.1
            @Override // com.google.protobuf.Internal.ListAdapter.Converter
            public Capability convert(Integer num) {
                Capability capabilityForNumber = Capability.forNumber(num.intValue());
                return capabilityForNumber == null ? Capability.UNRECOGNIZED : capabilityForNumber;
            }
        };
        private int appCapabilitiesMemoizedSerializedSize;
        private int appOsType_;
        private String appVersion_ = "";
        private Internal.IntList appCapabilities_ = GeneratedMessageLite.emptyIntList();

        public static final class Builder extends GeneratedMessageLite.Builder<AppCapability, Builder> implements AppCapabilityOrBuilder {
            public Builder addAllAppCapabilities(Iterable<? extends Capability> iterable) {
                copyOnWrite();
                ((AppCapability) this.instance).addAllAppCapabilities(iterable);
                return this;
            }

            public Builder addAllAppCapabilitiesValue(Iterable<Integer> iterable) {
                copyOnWrite();
                ((AppCapability) this.instance).addAllAppCapabilitiesValue(iterable);
                return this;
            }

            public Builder addAppCapabilities(Capability capability) {
                copyOnWrite();
                ((AppCapability) this.instance).addAppCapabilities(capability);
                return this;
            }

            public Builder addAppCapabilitiesValue(int i) {
                copyOnWrite();
                ((AppCapability) this.instance).addAppCapabilitiesValue(i);
                return this;
            }

            public Builder clearAppCapabilities() {
                copyOnWrite();
                ((AppCapability) this.instance).clearAppCapabilities();
                return this;
            }

            public Builder clearAppOsType() {
                copyOnWrite();
                ((AppCapability) this.instance).clearAppOsType();
                return this;
            }

            public Builder clearAppVersion() {
                copyOnWrite();
                ((AppCapability) this.instance).clearAppVersion();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.AppCapabilityOrBuilder
            public Capability getAppCapabilities(int i) {
                return ((AppCapability) this.instance).getAppCapabilities(i);
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.AppCapabilityOrBuilder
            public int getAppCapabilitiesCount() {
                return ((AppCapability) this.instance).getAppCapabilitiesCount();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.AppCapabilityOrBuilder
            public List<Capability> getAppCapabilitiesList() {
                return ((AppCapability) this.instance).getAppCapabilitiesList();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.AppCapabilityOrBuilder
            public int getAppCapabilitiesValue(int i) {
                return ((AppCapability) this.instance).getAppCapabilitiesValue(i);
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.AppCapabilityOrBuilder
            public List<Integer> getAppCapabilitiesValueList() {
                return Collections.unmodifiableList(((AppCapability) this.instance).getAppCapabilitiesValueList());
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.AppCapabilityOrBuilder
            public int getAppOsType() {
                return ((AppCapability) this.instance).getAppOsType();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.AppCapabilityOrBuilder
            public String getAppVersion() {
                return ((AppCapability) this.instance).getAppVersion();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.AppCapabilityOrBuilder
            public ByteString getAppVersionBytes() {
                return ((AppCapability) this.instance).getAppVersionBytes();
            }

            public Builder setAppCapabilities(int i, Capability capability) {
                copyOnWrite();
                ((AppCapability) this.instance).setAppCapabilities(i, capability);
                return this;
            }

            public Builder setAppCapabilitiesValue(int i, int i2) {
                copyOnWrite();
                ((AppCapability) this.instance).setAppCapabilitiesValue(i, i2);
                return this;
            }

            public Builder setAppOsType(int i) {
                copyOnWrite();
                ((AppCapability) this.instance).setAppOsType(i);
                return this;
            }

            public Builder setAppVersion(String str) {
                copyOnWrite();
                ((AppCapability) this.instance).setAppVersion(str);
                return this;
            }

            public Builder setAppVersionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((AppCapability) this.instance).setAppVersionBytes(byteString);
                return this;
            }

            private Builder() {
                super(AppCapability.DEFAULT_INSTANCE);
            }
        }

        static {
            AppCapability appCapability = new AppCapability();
            DEFAULT_INSTANCE = appCapability;
            GeneratedMessageLite.registerDefaultInstance(AppCapability.class, appCapability);
        }

        private AppCapability() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllAppCapabilities(Iterable<? extends Capability> iterable) {
            ensureAppCapabilitiesIsMutable();
            Iterator<? extends Capability> it = iterable.iterator();
            while (it.hasNext()) {
                this.appCapabilities_.addInt(it.next().getNumber());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllAppCapabilitiesValue(Iterable<Integer> iterable) {
            ensureAppCapabilitiesIsMutable();
            Iterator<Integer> it = iterable.iterator();
            while (it.hasNext()) {
                this.appCapabilities_.addInt(it.next().intValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAppCapabilities(Capability capability) {
            capability.getClass();
            ensureAppCapabilitiesIsMutable();
            this.appCapabilities_.addInt(capability.getNumber());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAppCapabilitiesValue(int i) {
            ensureAppCapabilitiesIsMutable();
            this.appCapabilities_.addInt(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAppCapabilities() {
            this.appCapabilities_ = GeneratedMessageLite.emptyIntList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAppOsType() {
            this.appOsType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAppVersion() {
            this.appVersion_ = getDefaultInstance().getAppVersion();
        }

        private void ensureAppCapabilitiesIsMutable() {
            Internal.IntList intList = this.appCapabilities_;
            if (intList.isModifiable()) {
                return;
            }
            this.appCapabilities_ = GeneratedMessageLite.mutableCopy(intList);
        }

        public static AppCapability getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static AppCapability parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AppCapability) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AppCapability parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (AppCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<AppCapability> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppCapabilities(int i, Capability capability) {
            capability.getClass();
            ensureAppCapabilitiesIsMutable();
            this.appCapabilities_.setInt(i, capability.getNumber());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppCapabilitiesValue(int i, int i2) {
            ensureAppCapabilitiesIsMutable();
            this.appCapabilities_.setInt(i, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppOsType(int i) {
            this.appOsType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppVersion(String str) {
            str.getClass();
            this.appVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppVersionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.appVersion_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new AppCapability();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002Ȉ\u0003,", new Object[]{"appOsType_", "appVersion_", "appCapabilities_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AppCapability> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (AppCapability.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.AppCapabilityOrBuilder
        public Capability getAppCapabilities(int i) {
            Capability capabilityForNumber = Capability.forNumber(this.appCapabilities_.getInt(i));
            return capabilityForNumber == null ? Capability.UNRECOGNIZED : capabilityForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.AppCapabilityOrBuilder
        public int getAppCapabilitiesCount() {
            return this.appCapabilities_.size();
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.AppCapabilityOrBuilder
        public List<Capability> getAppCapabilitiesList() {
            return new Internal.ListAdapter(this.appCapabilities_, appCapabilities_converter_);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.AppCapabilityOrBuilder
        public int getAppCapabilitiesValue(int i) {
            return this.appCapabilities_.getInt(i);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.AppCapabilityOrBuilder
        public List<Integer> getAppCapabilitiesValueList() {
            return this.appCapabilities_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.AppCapabilityOrBuilder
        public int getAppOsType() {
            return this.appOsType_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.AppCapabilityOrBuilder
        public String getAppVersion() {
            return this.appVersion_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.AppCapabilityOrBuilder
        public ByteString getAppVersionBytes() {
            return ByteString.copyFromUtf8(this.appVersion_);
        }

        public static Builder newBuilder(AppCapability appCapability) {
            return DEFAULT_INSTANCE.createBuilder(appCapability);
        }

        public static AppCapability parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AppCapability) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AppCapability parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AppCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static AppCapability parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (AppCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static AppCapability parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AppCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static AppCapability parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (AppCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static AppCapability parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AppCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static AppCapability parseFrom(InputStream inputStream) throws IOException {
            return (AppCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AppCapability parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AppCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AppCapability parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AppCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static AppCapability parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AppCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface AppCapabilityOrBuilder extends MessageLiteOrBuilder {
        Capability getAppCapabilities(int i);

        int getAppCapabilitiesCount();

        List<Capability> getAppCapabilitiesList();

        int getAppCapabilitiesValue(int i);

        List<Integer> getAppCapabilitiesValueList();

        int getAppOsType();

        String getAppVersion();

        ByteString getAppVersionBytes();
    }

    public enum Capability implements Internal.EnumLite {
        UNDEF_TYPE(0),
        FEATURE_SPORTS_CAST_V1(1),
        UNRECOGNIZED(-1);

        public static final int FEATURE_SPORTS_CAST_V1_VALUE = 1;
        public static final int UNDEF_TYPE_VALUE = 0;
        private static final Internal.EnumLiteMap<Capability> internalValueMap = new Internal.EnumLiteMap<Capability>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.Capability.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public Capability findValueByNumber(int i) {
                return Capability.forNumber(i);
            }
        };
        private final int value;

        public static final class CapabilityVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new CapabilityVerifier();

            private CapabilityVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return Capability.forNumber(i) != null;
            }
        }

        Capability(int i) {
            this.value = i;
        }

        public static Capability forNumber(int i) {
            if (i == 0) {
                return UNDEF_TYPE;
            }
            if (i != 1) {
                return null;
            }
            return FEATURE_SPORTS_CAST_V1;
        }

        public static Internal.EnumLiteMap<Capability> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return CapabilityVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static Capability valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum ComparisonType implements Internal.EnumLite {
        COMPARISON_TYPE_UNKNOWN(0),
        COMPARISON_TYPE_GREATER_THAN(1),
        COMPARISON_TYPE_GREATER_THAN_OR_EQUAL(2),
        COMPARISON_TYPE_LESS_THAN(3),
        COMPARISON_TYPE_LESS_THAN_OR_EQUAL(4),
        UNRECOGNIZED(-1);

        public static final int COMPARISON_TYPE_GREATER_THAN_OR_EQUAL_VALUE = 2;
        public static final int COMPARISON_TYPE_GREATER_THAN_VALUE = 1;
        public static final int COMPARISON_TYPE_LESS_THAN_OR_EQUAL_VALUE = 4;
        public static final int COMPARISON_TYPE_LESS_THAN_VALUE = 3;
        public static final int COMPARISON_TYPE_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<ComparisonType> internalValueMap = new Internal.EnumLiteMap<ComparisonType>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ComparisonType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ComparisonType findValueByNumber(int i) {
                return ComparisonType.forNumber(i);
            }
        };
        private final int value;

        public static final class ComparisonTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ComparisonTypeVerifier();

            private ComparisonTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ComparisonType.forNumber(i) != null;
            }
        }

        ComparisonType(int i) {
            this.value = i;
        }

        public static ComparisonType forNumber(int i) {
            if (i == 0) {
                return COMPARISON_TYPE_UNKNOWN;
            }
            if (i == 1) {
                return COMPARISON_TYPE_GREATER_THAN;
            }
            if (i == 2) {
                return COMPARISON_TYPE_GREATER_THAN_OR_EQUAL;
            }
            if (i == 3) {
                return COMPARISON_TYPE_LESS_THAN;
            }
            if (i != 4) {
                return null;
            }
            return COMPARISON_TYPE_LESS_THAN_OR_EQUAL;
        }

        public static Internal.EnumLiteMap<ComparisonType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ComparisonTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ComparisonType valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class DataCell extends GeneratedMessageLite<DataCell, Builder> implements DataCellOrBuilder {
        public static final int DATA_TYPE_FIELD_NUMBER = 1;
        private static final DataCell DEFAULT_INSTANCE;
        private static volatile Parser<DataCell> PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 2;
        private int dataType_;
        private int value_;

        public static final class Builder extends GeneratedMessageLite.Builder<DataCell, Builder> implements DataCellOrBuilder {
            public Builder clearDataType() {
                copyOnWrite();
                ((DataCell) this.instance).clearDataType();
                return this;
            }

            public Builder clearValue() {
                copyOnWrite();
                ((DataCell) this.instance).clearValue();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataCellOrBuilder
            public DataType getDataType() {
                return ((DataCell) this.instance).getDataType();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataCellOrBuilder
            public int getDataTypeValue() {
                return ((DataCell) this.instance).getDataTypeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataCellOrBuilder
            public int getValue() {
                return ((DataCell) this.instance).getValue();
            }

            public Builder setDataType(DataType dataType) {
                copyOnWrite();
                ((DataCell) this.instance).setDataType(dataType);
                return this;
            }

            public Builder setDataTypeValue(int i) {
                copyOnWrite();
                ((DataCell) this.instance).setDataTypeValue(i);
                return this;
            }

            public Builder setValue(int i) {
                copyOnWrite();
                ((DataCell) this.instance).setValue(i);
                return this;
            }

            private Builder() {
                super(DataCell.DEFAULT_INSTANCE);
            }
        }

        static {
            DataCell dataCell = new DataCell();
            DEFAULT_INSTANCE = dataCell;
            GeneratedMessageLite.registerDefaultInstance(DataCell.class, dataCell);
        }

        private DataCell() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDataType() {
            this.dataType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = 0;
        }

        public static DataCell getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DataCell parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DataCell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DataCell parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DataCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<DataCell> parser() {
            return DEFAULT_INSTANCE.getParserForType();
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
        public void setValue(int i) {
            this.value_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new DataCell();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u0004", new Object[]{"dataType_", "value_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DataCell> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (DataCell.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataCellOrBuilder
        public DataType getDataType() {
            DataType dataTypeForNumber = DataType.forNumber(this.dataType_);
            return dataTypeForNumber == null ? DataType.UNRECOGNIZED : dataTypeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataCellOrBuilder
        public int getDataTypeValue() {
            return this.dataType_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataCellOrBuilder
        public int getValue() {
            return this.value_;
        }

        public static Builder newBuilder(DataCell dataCell) {
            return DEFAULT_INSTANCE.createBuilder(dataCell);
        }

        public static DataCell parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DataCell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DataCell parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DataCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static DataCell parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DataCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static DataCell parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DataCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static DataCell parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DataCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DataCell parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DataCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static DataCell parseFrom(InputStream inputStream) throws IOException {
            return (DataCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DataCell parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DataCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DataCell parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (DataCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static DataCell parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DataCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class DataCellArr extends GeneratedMessageLite<DataCellArr, Builder> implements DataCellArrOrBuilder {
        public static final int DATA_FIELD_NUMBER = 1;
        private static final DataCellArr DEFAULT_INSTANCE;
        private static volatile Parser<DataCellArr> PARSER;
        private Internal.ProtobufList<DataCell> data_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<DataCellArr, Builder> implements DataCellArrOrBuilder {
            public Builder addAllData(Iterable<? extends DataCell> iterable) {
                copyOnWrite();
                ((DataCellArr) this.instance).addAllData(iterable);
                return this;
            }

            public Builder addData(DataCell dataCell) {
                copyOnWrite();
                ((DataCellArr) this.instance).addData(dataCell);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((DataCellArr) this.instance).clearData();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataCellArrOrBuilder
            public DataCell getData(int i) {
                return ((DataCellArr) this.instance).getData(i);
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataCellArrOrBuilder
            public int getDataCount() {
                return ((DataCellArr) this.instance).getDataCount();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataCellArrOrBuilder
            public List<DataCell> getDataList() {
                return Collections.unmodifiableList(((DataCellArr) this.instance).getDataList());
            }

            public Builder removeData(int i) {
                copyOnWrite();
                ((DataCellArr) this.instance).removeData(i);
                return this;
            }

            public Builder setData(int i, DataCell dataCell) {
                copyOnWrite();
                ((DataCellArr) this.instance).setData(i, dataCell);
                return this;
            }

            private Builder() {
                super(DataCellArr.DEFAULT_INSTANCE);
            }

            public Builder addData(int i, DataCell dataCell) {
                copyOnWrite();
                ((DataCellArr) this.instance).addData(i, dataCell);
                return this;
            }

            public Builder setData(int i, DataCell.Builder builder) {
                copyOnWrite();
                ((DataCellArr) this.instance).setData(i, builder.build());
                return this;
            }

            public Builder addData(DataCell.Builder builder) {
                copyOnWrite();
                ((DataCellArr) this.instance).addData(builder.build());
                return this;
            }

            public Builder addData(int i, DataCell.Builder builder) {
                copyOnWrite();
                ((DataCellArr) this.instance).addData(i, builder.build());
                return this;
            }
        }

        static {
            DataCellArr dataCellArr = new DataCellArr();
            DEFAULT_INSTANCE = dataCellArr;
            GeneratedMessageLite.registerDefaultInstance(DataCellArr.class, dataCellArr);
        }

        private DataCellArr() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllData(Iterable<? extends DataCell> iterable) {
            ensureDataIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addData(DataCell dataCell) {
            dataCell.getClass();
            ensureDataIsMutable();
            this.data_.add(dataCell);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureDataIsMutable() {
            Internal.ProtobufList<DataCell> protobufList = this.data_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static DataCellArr getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DataCellArr parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DataCellArr) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DataCellArr parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DataCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<DataCellArr> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeData(int i) {
            ensureDataIsMutable();
            this.data_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(int i, DataCell dataCell) {
            dataCell.getClass();
            ensureDataIsMutable();
            this.data_.set(i, dataCell);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new DataCellArr();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", DataCell.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DataCellArr> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (DataCellArr.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataCellArrOrBuilder
        public DataCell getData(int i) {
            return this.data_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataCellArrOrBuilder
        public int getDataCount() {
            return this.data_.size();
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataCellArrOrBuilder
        public List<DataCell> getDataList() {
            return this.data_;
        }

        public DataCellOrBuilder getDataOrBuilder(int i) {
            return this.data_.get(i);
        }

        public List<? extends DataCellOrBuilder> getDataOrBuilderList() {
            return this.data_;
        }

        public static Builder newBuilder(DataCellArr dataCellArr) {
            return DEFAULT_INSTANCE.createBuilder(dataCellArr);
        }

        public static DataCellArr parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DataCellArr) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DataCellArr parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DataCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static DataCellArr parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DataCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addData(int i, DataCell dataCell) {
            dataCell.getClass();
            ensureDataIsMutable();
            this.data_.add(i, dataCell);
        }

        public static DataCellArr parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DataCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static DataCellArr parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DataCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DataCellArr parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DataCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static DataCellArr parseFrom(InputStream inputStream) throws IOException {
            return (DataCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DataCellArr parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DataCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DataCellArr parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (DataCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static DataCellArr parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DataCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface DataCellArrOrBuilder extends MessageLiteOrBuilder {
        DataCell getData(int i);

        int getDataCount();

        List<DataCell> getDataList();
    }

    public interface DataCellOrBuilder extends MessageLiteOrBuilder {
        DataType getDataType();

        int getDataTypeValue();

        int getValue();
    }

    public static final class DataMultiCell extends GeneratedMessageLite<DataMultiCell, Builder> implements DataMultiCellOrBuilder {
        public static final int DATA_TYPE_FIELD_NUMBER = 1;
        private static final DataMultiCell DEFAULT_INSTANCE;
        private static volatile Parser<DataMultiCell> PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 2;
        private int dataType_;
        private int valueMemoizedSerializedSize = -1;
        private Internal.IntList value_ = GeneratedMessageLite.emptyIntList();

        public static final class Builder extends GeneratedMessageLite.Builder<DataMultiCell, Builder> implements DataMultiCellOrBuilder {
            public Builder addAllValue(Iterable<? extends Integer> iterable) {
                copyOnWrite();
                ((DataMultiCell) this.instance).addAllValue(iterable);
                return this;
            }

            public Builder addValue(int i) {
                copyOnWrite();
                ((DataMultiCell) this.instance).addValue(i);
                return this;
            }

            public Builder clearDataType() {
                copyOnWrite();
                ((DataMultiCell) this.instance).clearDataType();
                return this;
            }

            public Builder clearValue() {
                copyOnWrite();
                ((DataMultiCell) this.instance).clearValue();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataMultiCellOrBuilder
            public DataType getDataType() {
                return ((DataMultiCell) this.instance).getDataType();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataMultiCellOrBuilder
            public int getDataTypeValue() {
                return ((DataMultiCell) this.instance).getDataTypeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataMultiCellOrBuilder
            public int getValue(int i) {
                return ((DataMultiCell) this.instance).getValue(i);
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataMultiCellOrBuilder
            public int getValueCount() {
                return ((DataMultiCell) this.instance).getValueCount();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataMultiCellOrBuilder
            public List<Integer> getValueList() {
                return Collections.unmodifiableList(((DataMultiCell) this.instance).getValueList());
            }

            public Builder setDataType(DataType dataType) {
                copyOnWrite();
                ((DataMultiCell) this.instance).setDataType(dataType);
                return this;
            }

            public Builder setDataTypeValue(int i) {
                copyOnWrite();
                ((DataMultiCell) this.instance).setDataTypeValue(i);
                return this;
            }

            public Builder setValue(int i, int i2) {
                copyOnWrite();
                ((DataMultiCell) this.instance).setValue(i, i2);
                return this;
            }

            private Builder() {
                super(DataMultiCell.DEFAULT_INSTANCE);
            }
        }

        static {
            DataMultiCell dataMultiCell = new DataMultiCell();
            DEFAULT_INSTANCE = dataMultiCell;
            GeneratedMessageLite.registerDefaultInstance(DataMultiCell.class, dataMultiCell);
        }

        private DataMultiCell() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllValue(Iterable<? extends Integer> iterable) {
            ensureValueIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.value_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addValue(int i) {
            ensureValueIsMutable();
            this.value_.addInt(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDataType() {
            this.dataType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = GeneratedMessageLite.emptyIntList();
        }

        private void ensureValueIsMutable() {
            Internal.IntList intList = this.value_;
            if (intList.isModifiable()) {
                return;
            }
            this.value_ = GeneratedMessageLite.mutableCopy(intList);
        }

        public static DataMultiCell getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DataMultiCell parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DataMultiCell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DataMultiCell parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DataMultiCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<DataMultiCell> parser() {
            return DEFAULT_INSTANCE.getParserForType();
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
        public void setValue(int i, int i2) {
            ensureValueIsMutable();
            this.value_.setInt(i, i2);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new DataMultiCell();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0002'", new Object[]{"dataType_", "value_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DataMultiCell> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (DataMultiCell.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataMultiCellOrBuilder
        public DataType getDataType() {
            DataType dataTypeForNumber = DataType.forNumber(this.dataType_);
            return dataTypeForNumber == null ? DataType.UNRECOGNIZED : dataTypeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataMultiCellOrBuilder
        public int getDataTypeValue() {
            return this.dataType_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataMultiCellOrBuilder
        public int getValue(int i) {
            return this.value_.getInt(i);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataMultiCellOrBuilder
        public int getValueCount() {
            return this.value_.size();
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataMultiCellOrBuilder
        public List<Integer> getValueList() {
            return this.value_;
        }

        public static Builder newBuilder(DataMultiCell dataMultiCell) {
            return DEFAULT_INSTANCE.createBuilder(dataMultiCell);
        }

        public static DataMultiCell parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DataMultiCell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DataMultiCell parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DataMultiCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static DataMultiCell parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DataMultiCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static DataMultiCell parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DataMultiCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static DataMultiCell parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DataMultiCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DataMultiCell parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DataMultiCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static DataMultiCell parseFrom(InputStream inputStream) throws IOException {
            return (DataMultiCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DataMultiCell parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DataMultiCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DataMultiCell parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (DataMultiCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static DataMultiCell parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DataMultiCell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class DataMultiCellArr extends GeneratedMessageLite<DataMultiCellArr, Builder> implements DataMultiCellArrOrBuilder {
        public static final int DATA_FIELD_NUMBER = 1;
        private static final DataMultiCellArr DEFAULT_INSTANCE;
        private static volatile Parser<DataMultiCellArr> PARSER;
        private Internal.ProtobufList<DataMultiCell> data_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<DataMultiCellArr, Builder> implements DataMultiCellArrOrBuilder {
            public Builder addAllData(Iterable<? extends DataMultiCell> iterable) {
                copyOnWrite();
                ((DataMultiCellArr) this.instance).addAllData(iterable);
                return this;
            }

            public Builder addData(DataMultiCell dataMultiCell) {
                copyOnWrite();
                ((DataMultiCellArr) this.instance).addData(dataMultiCell);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((DataMultiCellArr) this.instance).clearData();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataMultiCellArrOrBuilder
            public DataMultiCell getData(int i) {
                return ((DataMultiCellArr) this.instance).getData(i);
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataMultiCellArrOrBuilder
            public int getDataCount() {
                return ((DataMultiCellArr) this.instance).getDataCount();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataMultiCellArrOrBuilder
            public List<DataMultiCell> getDataList() {
                return Collections.unmodifiableList(((DataMultiCellArr) this.instance).getDataList());
            }

            public Builder removeData(int i) {
                copyOnWrite();
                ((DataMultiCellArr) this.instance).removeData(i);
                return this;
            }

            public Builder setData(int i, DataMultiCell dataMultiCell) {
                copyOnWrite();
                ((DataMultiCellArr) this.instance).setData(i, dataMultiCell);
                return this;
            }

            private Builder() {
                super(DataMultiCellArr.DEFAULT_INSTANCE);
            }

            public Builder addData(int i, DataMultiCell dataMultiCell) {
                copyOnWrite();
                ((DataMultiCellArr) this.instance).addData(i, dataMultiCell);
                return this;
            }

            public Builder setData(int i, DataMultiCell.Builder builder) {
                copyOnWrite();
                ((DataMultiCellArr) this.instance).setData(i, builder.build());
                return this;
            }

            public Builder addData(DataMultiCell.Builder builder) {
                copyOnWrite();
                ((DataMultiCellArr) this.instance).addData(builder.build());
                return this;
            }

            public Builder addData(int i, DataMultiCell.Builder builder) {
                copyOnWrite();
                ((DataMultiCellArr) this.instance).addData(i, builder.build());
                return this;
            }
        }

        static {
            DataMultiCellArr dataMultiCellArr = new DataMultiCellArr();
            DEFAULT_INSTANCE = dataMultiCellArr;
            GeneratedMessageLite.registerDefaultInstance(DataMultiCellArr.class, dataMultiCellArr);
        }

        private DataMultiCellArr() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllData(Iterable<? extends DataMultiCell> iterable) {
            ensureDataIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addData(DataMultiCell dataMultiCell) {
            dataMultiCell.getClass();
            ensureDataIsMutable();
            this.data_.add(dataMultiCell);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureDataIsMutable() {
            Internal.ProtobufList<DataMultiCell> protobufList = this.data_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static DataMultiCellArr getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DataMultiCellArr parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DataMultiCellArr) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DataMultiCellArr parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DataMultiCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<DataMultiCellArr> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeData(int i) {
            ensureDataIsMutable();
            this.data_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(int i, DataMultiCell dataMultiCell) {
            dataMultiCell.getClass();
            ensureDataIsMutable();
            this.data_.set(i, dataMultiCell);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new DataMultiCellArr();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", DataMultiCell.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DataMultiCellArr> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (DataMultiCellArr.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataMultiCellArrOrBuilder
        public DataMultiCell getData(int i) {
            return this.data_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataMultiCellArrOrBuilder
        public int getDataCount() {
            return this.data_.size();
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataMultiCellArrOrBuilder
        public List<DataMultiCell> getDataList() {
            return this.data_;
        }

        public DataMultiCellOrBuilder getDataOrBuilder(int i) {
            return this.data_.get(i);
        }

        public List<? extends DataMultiCellOrBuilder> getDataOrBuilderList() {
            return this.data_;
        }

        public static Builder newBuilder(DataMultiCellArr dataMultiCellArr) {
            return DEFAULT_INSTANCE.createBuilder(dataMultiCellArr);
        }

        public static DataMultiCellArr parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DataMultiCellArr) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DataMultiCellArr parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DataMultiCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static DataMultiCellArr parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DataMultiCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addData(int i, DataMultiCell dataMultiCell) {
            dataMultiCell.getClass();
            ensureDataIsMutable();
            this.data_.add(i, dataMultiCell);
        }

        public static DataMultiCellArr parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DataMultiCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static DataMultiCellArr parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DataMultiCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DataMultiCellArr parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DataMultiCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static DataMultiCellArr parseFrom(InputStream inputStream) throws IOException {
            return (DataMultiCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DataMultiCellArr parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DataMultiCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DataMultiCellArr parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (DataMultiCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static DataMultiCellArr parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DataMultiCellArr) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface DataMultiCellArrOrBuilder extends MessageLiteOrBuilder {
        DataMultiCell getData(int i);

        int getDataCount();

        List<DataMultiCell> getDataList();
    }

    public interface DataMultiCellOrBuilder extends MessageLiteOrBuilder {
        DataType getDataType();

        int getDataTypeValue();

        int getValue(int i);

        int getValueCount();

        List<Integer> getValueList();
    }

    public enum DataType implements Internal.EnumLite {
        TYPE_UNKNOWN(0),
        DETAIL_TIMESTAMP(1),
        DETAIL_HEARTRATE(3),
        DETAIL_SPORT_STATUS(4),
        DETAIL_ELEVATION(5),
        DETAIL_SPEED(6),
        DETAIL_FREQUENCY(7),
        DETAIL_DISTANCE(8),
        DETAIL_STRIDE(9),
        DETAIL_RATE_SKIPPING(10),
        DETAIL_SWING_SPEED(11),
        DETAIL_SHOT_TYPE_TENNIS(12),
        DETAIL_STANCE_TIME(13),
        DETAIL_VERTICAL_OSCILLATION(14),
        DETAIL_STANCE_BLANCE(15),
        DETAIL_VERTICAL_RATIO(16),
        DETAIL_POWER(17),
        DETAIL_BADMINTON_FREQ(18),
        DETAIL_ROWING_FREQ(19),
        DETAIL_ELLIPTICAL_FREQ(20),
        DETAIL_STEPS(22),
        DETAIL_CAL(25),
        DETAIL_DYNAMIC_CAL(26),
        DETAIL_STATIC_CAL(27),
        DETAIL_SKI_DROPS(28),
        DETAIL_SKI_SLOPE(29),
        DETAIL_TRIPS_COUNT(30),
        DETAIL_SHOTS(32),
        DETAIL_SKIPPING_COUNT(33),
        DETAIL_STROKES_COUNT(34),
        DETAIL_FAT_BURNED(35),
        DETAIL_SUGAR_BURNED(36),
        DETAIL_PACE(37),
        DETAIL_STROKE_FREQ(38),
        DETAIL_FLOORS(39),
        DETAIL_CLIMB_SPEED(40),
        DETAIL_SINGLE_SKI_DISTANCE(110),
        DETAIL_SINGLE_SKI_DURATION(111),
        DETAIL_SINGLE_SKI_MAX_SPEED(112),
        DETAIL_SINGLE_SKI_DROPS(113),
        DETAIL_SINGLE_SKI_MAX_SLOPE(114),
        DETAIL_LONGEST_CONTINUOUS(120),
        DETAIL_FOREHAND_SHOTS(121),
        DETAIL_BACKHAND_SHOTS(122),
        DETAIL_BADMINTON_UP_SHOTS(123),
        DETAIL_BADMINTON_DOWN_SHOTS(124),
        DETAIL_BADMINTON_OTHER_SHOTS(125),
        DETAIL_TENNIS_SERVE_COUNT(126),
        DETAIL_TENNIS_FOREHAND_TOPSPIN(127),
        DETAIL_TENNIS_FOREHAND_SLICE(128),
        DETAIL_TENNIS_BACKHAND_TOPSPIN(129),
        DETAIL_TENNIS_BACKHAND_SLICE(130),
        DETAIL_AVG_PACE(501),
        DETAIL_BEST_PACE(502),
        DETAIL_AVG_SPEED(503),
        DETAIL_MAX_SPEED(504),
        DETAIL_CUMULATIVE_ASCENT(505),
        DETAIL_CUMULATIVE_DESCENT(506),
        DETAIL_MAX_ALTITUDE(507),
        DETAIL_ALL_DURATION(508),
        DETAIL_SPORTS_DURATION(509),
        DETAIL_ALL_AVG_SPEED(510),
        DETAIL_MAX_SWING_SPEED(511),
        DETAIL_SKIPPING_MAX_SPEED(512),
        DETAIL_AVG_GROUND_CONTACT_TIME(513),
        DETAIL_AVG_VERTICAL_OSCILLATION(DETAIL_AVG_VERTICAL_OSCILLATION_VALUE),
        DETAIL_SKI_MAX_SLOPE(DETAIL_SKI_MAX_SLOPE_VALUE),
        DETAIL_AVG_STROKES_PER_MINUTE(DETAIL_AVG_STROKES_PER_MINUTE_VALUE),
        DETAIL_MAX_STROKES_PER_MINUTE(DETAIL_MAX_STROKES_PER_MINUTE_VALUE),
        DETAIL_AVG_ROTATIONS_PER_MINUTE(DETAIL_AVG_ROTATIONS_PER_MINUTE_VALUE),
        DETAIL_MAX_ROTATIONS_PER_MINUTE(DETAIL_MAX_ROTATIONS_PER_MINUTE_VALUE),
        DETAIL_AVG_POWER(DETAIL_AVG_POWER_VALUE),
        DETAIL_MAX_POWER(DETAIL_MAX_POWER_VALUE),
        DETAIL_SPORT_MODE(900),
        DETAIL_CUR_HR_SECTION(901),
        DETAIL_CUR_FAT_BURN_HR_SECTION(908),
        DETAIL_SEQUENCE(999),
        GPS_LOCATION(1000),
        GPS_TIMESTAMP(1001),
        GPS_STATUS(1003),
        GPS_LATITUDE(1004),
        GPS_LONGTITUDE(1005),
        GPS_SPEED(1006),
        GPS_COG(1007),
        GPS_ACC_VEL_H(1008),
        GPS_ACC_POS_N(1009),
        GPS_ACC_POS_E(1010),
        GPS_ACC_COG(1011),
        GPS_ALITITUDE(1012),
        GPS_ACC_ALITITUDE(1013),
        GPS_NUM_OF_STAR(1014),
        GPS_POSTYPE(1015),
        GPS_ACC(1016),
        GPS_ORI_STATUS(1017),
        GPS_DRAW_STATUS(1018),
        UNRECOGNIZED(-1);

        public static final int DETAIL_ALL_AVG_SPEED_VALUE = 510;
        public static final int DETAIL_ALL_DURATION_VALUE = 508;
        public static final int DETAIL_AVG_GROUND_CONTACT_TIME_VALUE = 513;
        public static final int DETAIL_AVG_PACE_VALUE = 501;
        public static final int DETAIL_AVG_POWER_VALUE = 530;
        public static final int DETAIL_AVG_ROTATIONS_PER_MINUTE_VALUE = 520;
        public static final int DETAIL_AVG_SPEED_VALUE = 503;
        public static final int DETAIL_AVG_STROKES_PER_MINUTE_VALUE = 518;
        public static final int DETAIL_AVG_VERTICAL_OSCILLATION_VALUE = 514;
        public static final int DETAIL_BACKHAND_SHOTS_VALUE = 122;
        public static final int DETAIL_BADMINTON_DOWN_SHOTS_VALUE = 124;
        public static final int DETAIL_BADMINTON_FREQ_VALUE = 18;
        public static final int DETAIL_BADMINTON_OTHER_SHOTS_VALUE = 125;
        public static final int DETAIL_BADMINTON_UP_SHOTS_VALUE = 123;
        public static final int DETAIL_BEST_PACE_VALUE = 502;
        public static final int DETAIL_CAL_VALUE = 25;
        public static final int DETAIL_CLIMB_SPEED_VALUE = 40;
        public static final int DETAIL_CUMULATIVE_ASCENT_VALUE = 505;
        public static final int DETAIL_CUMULATIVE_DESCENT_VALUE = 506;
        public static final int DETAIL_CUR_FAT_BURN_HR_SECTION_VALUE = 908;
        public static final int DETAIL_CUR_HR_SECTION_VALUE = 901;
        public static final int DETAIL_DISTANCE_VALUE = 8;
        public static final int DETAIL_DYNAMIC_CAL_VALUE = 26;
        public static final int DETAIL_ELEVATION_VALUE = 5;
        public static final int DETAIL_ELLIPTICAL_FREQ_VALUE = 20;
        public static final int DETAIL_FAT_BURNED_VALUE = 35;
        public static final int DETAIL_FLOORS_VALUE = 39;
        public static final int DETAIL_FOREHAND_SHOTS_VALUE = 121;
        public static final int DETAIL_FREQUENCY_VALUE = 7;
        public static final int DETAIL_HEARTRATE_VALUE = 3;
        public static final int DETAIL_LONGEST_CONTINUOUS_VALUE = 120;
        public static final int DETAIL_MAX_ALTITUDE_VALUE = 507;
        public static final int DETAIL_MAX_POWER_VALUE = 531;
        public static final int DETAIL_MAX_ROTATIONS_PER_MINUTE_VALUE = 521;
        public static final int DETAIL_MAX_SPEED_VALUE = 504;
        public static final int DETAIL_MAX_STROKES_PER_MINUTE_VALUE = 519;
        public static final int DETAIL_MAX_SWING_SPEED_VALUE = 511;
        public static final int DETAIL_PACE_VALUE = 37;
        public static final int DETAIL_POWER_VALUE = 17;
        public static final int DETAIL_RATE_SKIPPING_VALUE = 10;
        public static final int DETAIL_ROWING_FREQ_VALUE = 19;
        public static final int DETAIL_SEQUENCE_VALUE = 999;
        public static final int DETAIL_SHOTS_VALUE = 32;
        public static final int DETAIL_SHOT_TYPE_TENNIS_VALUE = 12;
        public static final int DETAIL_SINGLE_SKI_DISTANCE_VALUE = 110;
        public static final int DETAIL_SINGLE_SKI_DROPS_VALUE = 113;
        public static final int DETAIL_SINGLE_SKI_DURATION_VALUE = 111;
        public static final int DETAIL_SINGLE_SKI_MAX_SLOPE_VALUE = 114;
        public static final int DETAIL_SINGLE_SKI_MAX_SPEED_VALUE = 112;
        public static final int DETAIL_SKIPPING_COUNT_VALUE = 33;
        public static final int DETAIL_SKIPPING_MAX_SPEED_VALUE = 512;
        public static final int DETAIL_SKI_DROPS_VALUE = 28;
        public static final int DETAIL_SKI_MAX_SLOPE_VALUE = 517;
        public static final int DETAIL_SKI_SLOPE_VALUE = 29;
        public static final int DETAIL_SPEED_VALUE = 6;
        public static final int DETAIL_SPORTS_DURATION_VALUE = 509;
        public static final int DETAIL_SPORT_MODE_VALUE = 900;
        public static final int DETAIL_SPORT_STATUS_VALUE = 4;
        public static final int DETAIL_STANCE_BLANCE_VALUE = 15;
        public static final int DETAIL_STANCE_TIME_VALUE = 13;
        public static final int DETAIL_STATIC_CAL_VALUE = 27;
        public static final int DETAIL_STEPS_VALUE = 22;
        public static final int DETAIL_STRIDE_VALUE = 9;
        public static final int DETAIL_STROKES_COUNT_VALUE = 34;
        public static final int DETAIL_STROKE_FREQ_VALUE = 38;
        public static final int DETAIL_SUGAR_BURNED_VALUE = 36;
        public static final int DETAIL_SWING_SPEED_VALUE = 11;
        public static final int DETAIL_TENNIS_BACKHAND_SLICE_VALUE = 130;
        public static final int DETAIL_TENNIS_BACKHAND_TOPSPIN_VALUE = 129;
        public static final int DETAIL_TENNIS_FOREHAND_SLICE_VALUE = 128;
        public static final int DETAIL_TENNIS_FOREHAND_TOPSPIN_VALUE = 127;
        public static final int DETAIL_TENNIS_SERVE_COUNT_VALUE = 126;
        public static final int DETAIL_TIMESTAMP_VALUE = 1;
        public static final int DETAIL_TRIPS_COUNT_VALUE = 30;
        public static final int DETAIL_VERTICAL_OSCILLATION_VALUE = 14;
        public static final int DETAIL_VERTICAL_RATIO_VALUE = 16;
        public static final int GPS_ACC_ALITITUDE_VALUE = 1013;
        public static final int GPS_ACC_COG_VALUE = 1011;
        public static final int GPS_ACC_POS_E_VALUE = 1010;
        public static final int GPS_ACC_POS_N_VALUE = 1009;
        public static final int GPS_ACC_VALUE = 1016;
        public static final int GPS_ACC_VEL_H_VALUE = 1008;
        public static final int GPS_ALITITUDE_VALUE = 1012;
        public static final int GPS_COG_VALUE = 1007;
        public static final int GPS_DRAW_STATUS_VALUE = 1018;
        public static final int GPS_LATITUDE_VALUE = 1004;
        public static final int GPS_LOCATION_VALUE = 1000;
        public static final int GPS_LONGTITUDE_VALUE = 1005;
        public static final int GPS_NUM_OF_STAR_VALUE = 1014;
        public static final int GPS_ORI_STATUS_VALUE = 1017;
        public static final int GPS_POSTYPE_VALUE = 1015;
        public static final int GPS_SPEED_VALUE = 1006;
        public static final int GPS_STATUS_VALUE = 1003;
        public static final int GPS_TIMESTAMP_VALUE = 1001;
        public static final int TYPE_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<DataType> internalValueMap = new Internal.EnumLiteMap<DataType>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataType.1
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
                return TYPE_UNKNOWN;
            }
            if (i == 1) {
                return DETAIL_TIMESTAMP;
            }
            if (i == 3) {
                return DETAIL_HEARTRATE;
            }
            if (i == 4) {
                return DETAIL_SPORT_STATUS;
            }
            if (i == 5) {
                return DETAIL_ELEVATION;
            }
            if (i == 6) {
                return DETAIL_SPEED;
            }
            if (i != 7) {
                if (i == 530) {
                    return DETAIL_AVG_POWER;
                }
                if (i == 531) {
                    return DETAIL_MAX_POWER;
                }
                if (i == 900) {
                    return DETAIL_SPORT_MODE;
                }
                if (i == 901) {
                    return DETAIL_CUR_HR_SECTION;
                }
                switch (i) {
                    case 7:
                        break;
                    case 8:
                        return DETAIL_DISTANCE;
                    case 9:
                        return DETAIL_STRIDE;
                    case 10:
                        return DETAIL_RATE_SKIPPING;
                    case 11:
                        return DETAIL_SWING_SPEED;
                    case 12:
                        return DETAIL_SHOT_TYPE_TENNIS;
                    case 13:
                        return DETAIL_STANCE_TIME;
                    case 14:
                        return DETAIL_VERTICAL_OSCILLATION;
                    case 15:
                        return DETAIL_STANCE_BLANCE;
                    case 16:
                        return DETAIL_VERTICAL_RATIO;
                    case 17:
                        return DETAIL_POWER;
                    case 18:
                        return DETAIL_BADMINTON_FREQ;
                    case 19:
                        return DETAIL_ROWING_FREQ;
                    case 20:
                        return DETAIL_ELLIPTICAL_FREQ;
                    case 22:
                        return DETAIL_STEPS;
                    case 908:
                        return DETAIL_CUR_FAT_BURN_HR_SECTION;
                    case 999:
                        return DETAIL_SEQUENCE;
                    case 1000:
                        return GPS_LOCATION;
                    case 1001:
                        return GPS_TIMESTAMP;
                    case 1003:
                        return GPS_STATUS;
                    case 1004:
                        return GPS_LATITUDE;
                    case 1005:
                        return GPS_LONGTITUDE;
                    case 1006:
                        return GPS_SPEED;
                    case 1007:
                        return GPS_COG;
                    case 1008:
                        return GPS_ACC_VEL_H;
                    case 1009:
                        return GPS_ACC_POS_N;
                    case 1010:
                        return GPS_ACC_POS_E;
                    case 1011:
                        return GPS_ACC_COG;
                    case 1012:
                        return GPS_ALITITUDE;
                    case 1013:
                        return GPS_ACC_ALITITUDE;
                    case 1014:
                        return GPS_NUM_OF_STAR;
                    case 1015:
                        return GPS_POSTYPE;
                    case 1016:
                        return GPS_ACC;
                    case 1017:
                        return GPS_ORI_STATUS;
                    case 1018:
                        return GPS_DRAW_STATUS;
                    default:
                        switch (i) {
                            case 25:
                                return DETAIL_CAL;
                            case 26:
                                return DETAIL_DYNAMIC_CAL;
                            case 27:
                                return DETAIL_STATIC_CAL;
                            case 28:
                                return DETAIL_SKI_DROPS;
                            case 29:
                                return DETAIL_SKI_SLOPE;
                            case 30:
                                return DETAIL_TRIPS_COUNT;
                            default:
                                switch (i) {
                                    case 32:
                                        return DETAIL_SHOTS;
                                    case 33:
                                        return DETAIL_SKIPPING_COUNT;
                                    case 34:
                                        return DETAIL_STROKES_COUNT;
                                    case 35:
                                        return DETAIL_FAT_BURNED;
                                    case 36:
                                        return DETAIL_SUGAR_BURNED;
                                    case 37:
                                        return DETAIL_PACE;
                                    case 38:
                                        return DETAIL_STROKE_FREQ;
                                    case 39:
                                        return DETAIL_FLOORS;
                                    case 40:
                                        return DETAIL_CLIMB_SPEED;
                                    default:
                                        switch (i) {
                                            case 110:
                                                return DETAIL_SINGLE_SKI_DISTANCE;
                                            case 111:
                                                return DETAIL_SINGLE_SKI_DURATION;
                                            case 112:
                                                return DETAIL_SINGLE_SKI_MAX_SPEED;
                                            case 113:
                                                return DETAIL_SINGLE_SKI_DROPS;
                                            case 114:
                                                return DETAIL_SINGLE_SKI_MAX_SLOPE;
                                            default:
                                                switch (i) {
                                                    case 120:
                                                        return DETAIL_LONGEST_CONTINUOUS;
                                                    case 121:
                                                        return DETAIL_FOREHAND_SHOTS;
                                                    case 122:
                                                        return DETAIL_BACKHAND_SHOTS;
                                                    case 123:
                                                        return DETAIL_BADMINTON_UP_SHOTS;
                                                    case 124:
                                                        return DETAIL_BADMINTON_DOWN_SHOTS;
                                                    case 125:
                                                        return DETAIL_BADMINTON_OTHER_SHOTS;
                                                    case 126:
                                                        return DETAIL_TENNIS_SERVE_COUNT;
                                                    case 127:
                                                        return DETAIL_TENNIS_FOREHAND_TOPSPIN;
                                                    case 128:
                                                        return DETAIL_TENNIS_FOREHAND_SLICE;
                                                    case 129:
                                                        return DETAIL_TENNIS_BACKHAND_TOPSPIN;
                                                    case 130:
                                                        return DETAIL_TENNIS_BACKHAND_SLICE;
                                                    default:
                                                        switch (i) {
                                                            case 501:
                                                                return DETAIL_AVG_PACE;
                                                            case 502:
                                                                return DETAIL_BEST_PACE;
                                                            case 503:
                                                                return DETAIL_AVG_SPEED;
                                                            case 504:
                                                                return DETAIL_MAX_SPEED;
                                                            case 505:
                                                                return DETAIL_CUMULATIVE_ASCENT;
                                                            case 506:
                                                                return DETAIL_CUMULATIVE_DESCENT;
                                                            case 507:
                                                                return DETAIL_MAX_ALTITUDE;
                                                            case 508:
                                                                return DETAIL_ALL_DURATION;
                                                            case 509:
                                                                return DETAIL_SPORTS_DURATION;
                                                            case 510:
                                                                return DETAIL_ALL_AVG_SPEED;
                                                            case 511:
                                                                return DETAIL_MAX_SWING_SPEED;
                                                            case 512:
                                                                return DETAIL_SKIPPING_MAX_SPEED;
                                                            case 513:
                                                                return DETAIL_AVG_GROUND_CONTACT_TIME;
                                                            case DETAIL_AVG_VERTICAL_OSCILLATION_VALUE:
                                                                return DETAIL_AVG_VERTICAL_OSCILLATION;
                                                            default:
                                                                switch (i) {
                                                                    case DETAIL_SKI_MAX_SLOPE_VALUE:
                                                                        return DETAIL_SKI_MAX_SLOPE;
                                                                    case DETAIL_AVG_STROKES_PER_MINUTE_VALUE:
                                                                        return DETAIL_AVG_STROKES_PER_MINUTE;
                                                                    case DETAIL_MAX_STROKES_PER_MINUTE_VALUE:
                                                                        return DETAIL_MAX_STROKES_PER_MINUTE;
                                                                    case DETAIL_AVG_ROTATIONS_PER_MINUTE_VALUE:
                                                                        return DETAIL_AVG_ROTATIONS_PER_MINUTE;
                                                                    case DETAIL_MAX_ROTATIONS_PER_MINUTE_VALUE:
                                                                        return DETAIL_MAX_ROTATIONS_PER_MINUTE;
                                                                    default:
                                                                        return null;
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
            }
            return DETAIL_FREQUENCY;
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

    public static final class DataTypeCondition extends GeneratedMessageLite<DataTypeCondition, Builder> implements DataTypeConditionOrBuilder {
        public static final int COMPARISON_TYPE_FIELD_NUMBER = 3;
        public static final int DATA_TYPE_FIELD_NUMBER = 1;
        private static final DataTypeCondition DEFAULT_INSTANCE;
        private static volatile Parser<DataTypeCondition> PARSER = null;
        public static final int THRESHOLD_FIELD_NUMBER = 2;
        private int comparisonType_;
        private int dataType_;
        private int threshold_;

        public static final class Builder extends GeneratedMessageLite.Builder<DataTypeCondition, Builder> implements DataTypeConditionOrBuilder {
            public Builder clearComparisonType() {
                copyOnWrite();
                ((DataTypeCondition) this.instance).clearComparisonType();
                return this;
            }

            public Builder clearDataType() {
                copyOnWrite();
                ((DataTypeCondition) this.instance).clearDataType();
                return this;
            }

            public Builder clearThreshold() {
                copyOnWrite();
                ((DataTypeCondition) this.instance).clearThreshold();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeConditionOrBuilder
            public ComparisonType getComparisonType() {
                return ((DataTypeCondition) this.instance).getComparisonType();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeConditionOrBuilder
            public int getComparisonTypeValue() {
                return ((DataTypeCondition) this.instance).getComparisonTypeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeConditionOrBuilder
            public DataType getDataType() {
                return ((DataTypeCondition) this.instance).getDataType();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeConditionOrBuilder
            public int getDataTypeValue() {
                return ((DataTypeCondition) this.instance).getDataTypeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeConditionOrBuilder
            public int getThreshold() {
                return ((DataTypeCondition) this.instance).getThreshold();
            }

            public Builder setComparisonType(ComparisonType comparisonType) {
                copyOnWrite();
                ((DataTypeCondition) this.instance).setComparisonType(comparisonType);
                return this;
            }

            public Builder setComparisonTypeValue(int i) {
                copyOnWrite();
                ((DataTypeCondition) this.instance).setComparisonTypeValue(i);
                return this;
            }

            public Builder setDataType(DataType dataType) {
                copyOnWrite();
                ((DataTypeCondition) this.instance).setDataType(dataType);
                return this;
            }

            public Builder setDataTypeValue(int i) {
                copyOnWrite();
                ((DataTypeCondition) this.instance).setDataTypeValue(i);
                return this;
            }

            public Builder setThreshold(int i) {
                copyOnWrite();
                ((DataTypeCondition) this.instance).setThreshold(i);
                return this;
            }

            private Builder() {
                super(DataTypeCondition.DEFAULT_INSTANCE);
            }
        }

        static {
            DataTypeCondition dataTypeCondition = new DataTypeCondition();
            DEFAULT_INSTANCE = dataTypeCondition;
            GeneratedMessageLite.registerDefaultInstance(DataTypeCondition.class, dataTypeCondition);
        }

        private DataTypeCondition() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearComparisonType() {
            this.comparisonType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDataType() {
            this.dataType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearThreshold() {
            this.threshold_ = 0;
        }

        public static DataTypeCondition getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DataTypeCondition parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DataTypeCondition) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DataTypeCondition parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DataTypeCondition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<DataTypeCondition> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setComparisonType(ComparisonType comparisonType) {
            this.comparisonType_ = comparisonType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setComparisonTypeValue(int i) {
            this.comparisonType_ = i;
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
        public void setThreshold(int i) {
            this.threshold_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new DataTypeCondition();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\u0004\u0003\f", new Object[]{"dataType_", "threshold_", "comparisonType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DataTypeCondition> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (DataTypeCondition.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeConditionOrBuilder
        public ComparisonType getComparisonType() {
            ComparisonType comparisonTypeForNumber = ComparisonType.forNumber(this.comparisonType_);
            return comparisonTypeForNumber == null ? ComparisonType.UNRECOGNIZED : comparisonTypeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeConditionOrBuilder
        public int getComparisonTypeValue() {
            return this.comparisonType_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeConditionOrBuilder
        public DataType getDataType() {
            DataType dataTypeForNumber = DataType.forNumber(this.dataType_);
            return dataTypeForNumber == null ? DataType.UNRECOGNIZED : dataTypeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeConditionOrBuilder
        public int getDataTypeValue() {
            return this.dataType_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeConditionOrBuilder
        public int getThreshold() {
            return this.threshold_;
        }

        public static Builder newBuilder(DataTypeCondition dataTypeCondition) {
            return DEFAULT_INSTANCE.createBuilder(dataTypeCondition);
        }

        public static DataTypeCondition parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DataTypeCondition) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DataTypeCondition parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DataTypeCondition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static DataTypeCondition parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DataTypeCondition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static DataTypeCondition parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DataTypeCondition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static DataTypeCondition parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DataTypeCondition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DataTypeCondition parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DataTypeCondition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static DataTypeCondition parseFrom(InputStream inputStream) throws IOException {
            return (DataTypeCondition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DataTypeCondition parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DataTypeCondition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DataTypeCondition parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (DataTypeCondition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static DataTypeCondition parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DataTypeCondition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface DataTypeConditionOrBuilder extends MessageLiteOrBuilder {
        ComparisonType getComparisonType();

        int getComparisonTypeValue();

        DataType getDataType();

        int getDataTypeValue();

        int getThreshold();
    }

    public static final class DataTypeList extends GeneratedMessageLite<DataTypeList, Builder> implements DataTypeListOrBuilder {
        public static final int DATA_TYPE_FIELD_NUMBER = 1;
        private static final DataTypeList DEFAULT_INSTANCE;
        private static volatile Parser<DataTypeList> PARSER;
        private static final Internal.ListAdapter.Converter<Integer, DataType> dataType_converter_ = new Internal.ListAdapter.Converter<Integer, DataType>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeList.1
            @Override // com.google.protobuf.Internal.ListAdapter.Converter
            public DataType convert(Integer num) {
                DataType dataTypeForNumber = DataType.forNumber(num.intValue());
                return dataTypeForNumber == null ? DataType.UNRECOGNIZED : dataTypeForNumber;
            }
        };
        private int dataTypeMemoizedSerializedSize;
        private Internal.IntList dataType_ = GeneratedMessageLite.emptyIntList();

        public static final class Builder extends GeneratedMessageLite.Builder<DataTypeList, Builder> implements DataTypeListOrBuilder {
            public Builder addAllDataType(Iterable<? extends DataType> iterable) {
                copyOnWrite();
                ((DataTypeList) this.instance).addAllDataType(iterable);
                return this;
            }

            public Builder addAllDataTypeValue(Iterable<Integer> iterable) {
                copyOnWrite();
                ((DataTypeList) this.instance).addAllDataTypeValue(iterable);
                return this;
            }

            public Builder addDataType(DataType dataType) {
                copyOnWrite();
                ((DataTypeList) this.instance).addDataType(dataType);
                return this;
            }

            public Builder addDataTypeValue(int i) {
                copyOnWrite();
                ((DataTypeList) this.instance).addDataTypeValue(i);
                return this;
            }

            public Builder clearDataType() {
                copyOnWrite();
                ((DataTypeList) this.instance).clearDataType();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeListOrBuilder
            public DataType getDataType(int i) {
                return ((DataTypeList) this.instance).getDataType(i);
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeListOrBuilder
            public int getDataTypeCount() {
                return ((DataTypeList) this.instance).getDataTypeCount();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeListOrBuilder
            public List<DataType> getDataTypeList() {
                return ((DataTypeList) this.instance).getDataTypeList();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeListOrBuilder
            public int getDataTypeValue(int i) {
                return ((DataTypeList) this.instance).getDataTypeValue(i);
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeListOrBuilder
            public List<Integer> getDataTypeValueList() {
                return Collections.unmodifiableList(((DataTypeList) this.instance).getDataTypeValueList());
            }

            public Builder setDataType(int i, DataType dataType) {
                copyOnWrite();
                ((DataTypeList) this.instance).setDataType(i, dataType);
                return this;
            }

            public Builder setDataTypeValue(int i, int i2) {
                copyOnWrite();
                ((DataTypeList) this.instance).setDataTypeValue(i, i2);
                return this;
            }

            private Builder() {
                super(DataTypeList.DEFAULT_INSTANCE);
            }
        }

        static {
            DataTypeList dataTypeList = new DataTypeList();
            DEFAULT_INSTANCE = dataTypeList;
            GeneratedMessageLite.registerDefaultInstance(DataTypeList.class, dataTypeList);
        }

        private DataTypeList() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllDataType(Iterable<? extends DataType> iterable) {
            ensureDataTypeIsMutable();
            Iterator<? extends DataType> it = iterable.iterator();
            while (it.hasNext()) {
                this.dataType_.addInt(it.next().getNumber());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllDataTypeValue(Iterable<Integer> iterable) {
            ensureDataTypeIsMutable();
            Iterator<Integer> it = iterable.iterator();
            while (it.hasNext()) {
                this.dataType_.addInt(it.next().intValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addDataType(DataType dataType) {
            dataType.getClass();
            ensureDataTypeIsMutable();
            this.dataType_.addInt(dataType.getNumber());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addDataTypeValue(int i) {
            ensureDataTypeIsMutable();
            this.dataType_.addInt(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDataType() {
            this.dataType_ = GeneratedMessageLite.emptyIntList();
        }

        private void ensureDataTypeIsMutable() {
            Internal.IntList intList = this.dataType_;
            if (intList.isModifiable()) {
                return;
            }
            this.dataType_ = GeneratedMessageLite.mutableCopy(intList);
        }

        public static DataTypeList getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DataTypeList parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DataTypeList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DataTypeList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DataTypeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<DataTypeList> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDataType(int i, DataType dataType) {
            dataType.getClass();
            ensureDataTypeIsMutable();
            this.dataType_.setInt(i, dataType.getNumber());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDataTypeValue(int i, int i2) {
            ensureDataTypeIsMutable();
            this.dataType_.setInt(i, i2);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new DataTypeList();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001,", new Object[]{"dataType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DataTypeList> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (DataTypeList.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeListOrBuilder
        public DataType getDataType(int i) {
            DataType dataTypeForNumber = DataType.forNumber(this.dataType_.getInt(i));
            return dataTypeForNumber == null ? DataType.UNRECOGNIZED : dataTypeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeListOrBuilder
        public int getDataTypeCount() {
            return this.dataType_.size();
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeListOrBuilder
        public List<DataType> getDataTypeList() {
            return new Internal.ListAdapter(this.dataType_, dataType_converter_);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeListOrBuilder
        public int getDataTypeValue(int i) {
            return this.dataType_.getInt(i);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DataTypeListOrBuilder
        public List<Integer> getDataTypeValueList() {
            return this.dataType_;
        }

        public static Builder newBuilder(DataTypeList dataTypeList) {
            return DEFAULT_INSTANCE.createBuilder(dataTypeList);
        }

        public static DataTypeList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DataTypeList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DataTypeList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DataTypeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static DataTypeList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DataTypeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static DataTypeList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DataTypeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static DataTypeList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DataTypeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DataTypeList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DataTypeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static DataTypeList parseFrom(InputStream inputStream) throws IOException {
            return (DataTypeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DataTypeList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DataTypeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DataTypeList parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (DataTypeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static DataTypeList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DataTypeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface DataTypeListOrBuilder extends MessageLiteOrBuilder {
        DataType getDataType(int i);

        int getDataTypeCount();

        List<DataType> getDataTypeList();

        int getDataTypeValue(int i);

        List<Integer> getDataTypeValueList();
    }

    public static final class DetailReasonCode extends GeneratedMessageLite<DetailReasonCode, Builder> implements DetailReasonCodeOrBuilder {
        public static final int CURRENT_DATA_FIELD_NUMBER = 2;
        private static final DetailReasonCode DEFAULT_INSTANCE;
        public static final int END_TINT_MESSAGE_FIELD_NUMBER = 4;
        public static final int ERROR_CODE_FIELD_NUMBER = 1;
        public static final int MIN_SAVE_DATA_FIELD_NUMBER = 3;
        private static volatile Parser<DetailReasonCode> PARSER;
        private int bitField0_;
        private DataCell currentData_;
        private String endTintMessage_ = "";
        private int errorCode_;
        private DataCell minSaveData_;

        public static final class Builder extends GeneratedMessageLite.Builder<DetailReasonCode, Builder> implements DetailReasonCodeOrBuilder {
            public Builder clearCurrentData() {
                copyOnWrite();
                ((DetailReasonCode) this.instance).clearCurrentData();
                return this;
            }

            public Builder clearEndTintMessage() {
                copyOnWrite();
                ((DetailReasonCode) this.instance).clearEndTintMessage();
                return this;
            }

            public Builder clearErrorCode() {
                copyOnWrite();
                ((DetailReasonCode) this.instance).clearErrorCode();
                return this;
            }

            public Builder clearMinSaveData() {
                copyOnWrite();
                ((DetailReasonCode) this.instance).clearMinSaveData();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DetailReasonCodeOrBuilder
            public DataCell getCurrentData() {
                return ((DetailReasonCode) this.instance).getCurrentData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DetailReasonCodeOrBuilder
            public String getEndTintMessage() {
                return ((DetailReasonCode) this.instance).getEndTintMessage();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DetailReasonCodeOrBuilder
            public ByteString getEndTintMessageBytes() {
                return ((DetailReasonCode) this.instance).getEndTintMessageBytes();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DetailReasonCodeOrBuilder
            public DetailReasonErrorCode getErrorCode() {
                return ((DetailReasonCode) this.instance).getErrorCode();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DetailReasonCodeOrBuilder
            public int getErrorCodeValue() {
                return ((DetailReasonCode) this.instance).getErrorCodeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DetailReasonCodeOrBuilder
            public DataCell getMinSaveData() {
                return ((DetailReasonCode) this.instance).getMinSaveData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DetailReasonCodeOrBuilder
            public boolean hasCurrentData() {
                return ((DetailReasonCode) this.instance).hasCurrentData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DetailReasonCodeOrBuilder
            public boolean hasMinSaveData() {
                return ((DetailReasonCode) this.instance).hasMinSaveData();
            }

            public Builder mergeCurrentData(DataCell dataCell) {
                copyOnWrite();
                ((DetailReasonCode) this.instance).mergeCurrentData(dataCell);
                return this;
            }

            public Builder mergeMinSaveData(DataCell dataCell) {
                copyOnWrite();
                ((DetailReasonCode) this.instance).mergeMinSaveData(dataCell);
                return this;
            }

            public Builder setCurrentData(DataCell dataCell) {
                copyOnWrite();
                ((DetailReasonCode) this.instance).setCurrentData(dataCell);
                return this;
            }

            public Builder setEndTintMessage(String str) {
                copyOnWrite();
                ((DetailReasonCode) this.instance).setEndTintMessage(str);
                return this;
            }

            public Builder setEndTintMessageBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((DetailReasonCode) this.instance).setEndTintMessageBytes(byteString);
                return this;
            }

            public Builder setErrorCode(DetailReasonErrorCode detailReasonErrorCode) {
                copyOnWrite();
                ((DetailReasonCode) this.instance).setErrorCode(detailReasonErrorCode);
                return this;
            }

            public Builder setErrorCodeValue(int i) {
                copyOnWrite();
                ((DetailReasonCode) this.instance).setErrorCodeValue(i);
                return this;
            }

            public Builder setMinSaveData(DataCell dataCell) {
                copyOnWrite();
                ((DetailReasonCode) this.instance).setMinSaveData(dataCell);
                return this;
            }

            private Builder() {
                super(DetailReasonCode.DEFAULT_INSTANCE);
            }

            public Builder setCurrentData(DataCell.Builder builder) {
                copyOnWrite();
                ((DetailReasonCode) this.instance).setCurrentData(builder.build());
                return this;
            }

            public Builder setMinSaveData(DataCell.Builder builder) {
                copyOnWrite();
                ((DetailReasonCode) this.instance).setMinSaveData(builder.build());
                return this;
            }
        }

        static {
            DetailReasonCode detailReasonCode = new DetailReasonCode();
            DEFAULT_INSTANCE = detailReasonCode;
            GeneratedMessageLite.registerDefaultInstance(DetailReasonCode.class, detailReasonCode);
        }

        private DetailReasonCode() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCurrentData() {
            this.currentData_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEndTintMessage() {
            this.endTintMessage_ = getDefaultInstance().getEndTintMessage();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearErrorCode() {
            this.errorCode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMinSaveData() {
            this.minSaveData_ = null;
            this.bitField0_ &= -3;
        }

        public static DetailReasonCode getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeCurrentData(DataCell dataCell) {
            dataCell.getClass();
            DataCell dataCell2 = this.currentData_;
            if (dataCell2 == null || dataCell2 == DataCell.getDefaultInstance()) {
                this.currentData_ = dataCell;
            } else {
                this.currentData_ = DataCell.newBuilder(this.currentData_).mergeFrom((DataCell.Builder) dataCell).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeMinSaveData(DataCell dataCell) {
            dataCell.getClass();
            DataCell dataCell2 = this.minSaveData_;
            if (dataCell2 == null || dataCell2 == DataCell.getDefaultInstance()) {
                this.minSaveData_ = dataCell;
            } else {
                this.minSaveData_ = DataCell.newBuilder(this.minSaveData_).mergeFrom((DataCell.Builder) dataCell).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DetailReasonCode parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DetailReasonCode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DetailReasonCode parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DetailReasonCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<DetailReasonCode> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCurrentData(DataCell dataCell) {
            dataCell.getClass();
            this.currentData_ = dataCell;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEndTintMessage(String str) {
            str.getClass();
            this.endTintMessage_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEndTintMessageBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.endTintMessage_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setErrorCode(DetailReasonErrorCode detailReasonErrorCode) {
            this.errorCode_ = detailReasonErrorCode.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setErrorCodeValue(int i) {
            this.errorCode_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMinSaveData(DataCell dataCell) {
            dataCell.getClass();
            this.minSaveData_ = dataCell;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new DetailReasonCode();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002ဉ\u0000\u0003ဉ\u0001\u0004Ȉ", new Object[]{"bitField0_", "errorCode_", "currentData_", "minSaveData_", "endTintMessage_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DetailReasonCode> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (DetailReasonCode.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DetailReasonCodeOrBuilder
        public DataCell getCurrentData() {
            DataCell dataCell = this.currentData_;
            return dataCell == null ? DataCell.getDefaultInstance() : dataCell;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DetailReasonCodeOrBuilder
        public String getEndTintMessage() {
            return this.endTintMessage_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DetailReasonCodeOrBuilder
        public ByteString getEndTintMessageBytes() {
            return ByteString.copyFromUtf8(this.endTintMessage_);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DetailReasonCodeOrBuilder
        public DetailReasonErrorCode getErrorCode() {
            DetailReasonErrorCode detailReasonErrorCodeForNumber = DetailReasonErrorCode.forNumber(this.errorCode_);
            return detailReasonErrorCodeForNumber == null ? DetailReasonErrorCode.UNRECOGNIZED : detailReasonErrorCodeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DetailReasonCodeOrBuilder
        public int getErrorCodeValue() {
            return this.errorCode_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DetailReasonCodeOrBuilder
        public DataCell getMinSaveData() {
            DataCell dataCell = this.minSaveData_;
            return dataCell == null ? DataCell.getDefaultInstance() : dataCell;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DetailReasonCodeOrBuilder
        public boolean hasCurrentData() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DetailReasonCodeOrBuilder
        public boolean hasMinSaveData() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(DetailReasonCode detailReasonCode) {
            return DEFAULT_INSTANCE.createBuilder(detailReasonCode);
        }

        public static DetailReasonCode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DetailReasonCode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DetailReasonCode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DetailReasonCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static DetailReasonCode parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DetailReasonCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static DetailReasonCode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DetailReasonCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static DetailReasonCode parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DetailReasonCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DetailReasonCode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DetailReasonCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static DetailReasonCode parseFrom(InputStream inputStream) throws IOException {
            return (DetailReasonCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DetailReasonCode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DetailReasonCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DetailReasonCode parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (DetailReasonCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static DetailReasonCode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DetailReasonCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface DetailReasonCodeOrBuilder extends MessageLiteOrBuilder {
        DataCell getCurrentData();

        String getEndTintMessage();

        ByteString getEndTintMessageBytes();

        DetailReasonErrorCode getErrorCode();

        int getErrorCodeValue();

        DataCell getMinSaveData();

        boolean hasCurrentData();

        boolean hasMinSaveData();
    }

    public enum DetailReasonErrorCode implements Internal.EnumLite {
        DETAIL_REASON_ERROR_NONE(0),
        DETAIL_REASON_ERROR_NOT_SATISFY_SAVE_CONDITION(1),
        DETAIL_REASON_ERROR_DISTANCE_TOO_SHORT(2),
        DETAIL_REASON_ERROR_DURATION_TOO_SHORT(3),
        DETAIL_REASON_ERROR_NO_VALID_DATA(4),
        UNRECOGNIZED(-1);

        public static final int DETAIL_REASON_ERROR_DISTANCE_TOO_SHORT_VALUE = 2;
        public static final int DETAIL_REASON_ERROR_DURATION_TOO_SHORT_VALUE = 3;
        public static final int DETAIL_REASON_ERROR_NONE_VALUE = 0;
        public static final int DETAIL_REASON_ERROR_NOT_SATISFY_SAVE_CONDITION_VALUE = 1;
        public static final int DETAIL_REASON_ERROR_NO_VALID_DATA_VALUE = 4;
        private static final Internal.EnumLiteMap<DetailReasonErrorCode> internalValueMap = new Internal.EnumLiteMap<DetailReasonErrorCode>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.DetailReasonErrorCode.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public DetailReasonErrorCode findValueByNumber(int i) {
                return DetailReasonErrorCode.forNumber(i);
            }
        };
        private final int value;

        public static final class DetailReasonErrorCodeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new DetailReasonErrorCodeVerifier();

            private DetailReasonErrorCodeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return DetailReasonErrorCode.forNumber(i) != null;
            }
        }

        DetailReasonErrorCode(int i) {
            this.value = i;
        }

        public static DetailReasonErrorCode forNumber(int i) {
            if (i == 0) {
                return DETAIL_REASON_ERROR_NONE;
            }
            if (i == 1) {
                return DETAIL_REASON_ERROR_NOT_SATISFY_SAVE_CONDITION;
            }
            if (i == 2) {
                return DETAIL_REASON_ERROR_DISTANCE_TOO_SHORT;
            }
            if (i == 3) {
                return DETAIL_REASON_ERROR_DURATION_TOO_SHORT;
            }
            if (i != 4) {
                return null;
            }
            return DETAIL_REASON_ERROR_NO_VALID_DATA;
        }

        public static Internal.EnumLiteMap<DetailReasonErrorCode> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return DetailReasonErrorCodeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static DetailReasonErrorCode valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class DeviceCapability extends GeneratedMessageLite<DeviceCapability, Builder> implements DeviceCapabilityOrBuilder {
        private static final DeviceCapability DEFAULT_INSTANCE;
        public static final int DEVICE_CAPABILITIES_FIELD_NUMBER = 2;
        public static final int INFO_FIELD_NUMBER = 1;
        private static volatile Parser<DeviceCapability> PARSER;
        private static final Internal.ListAdapter.Converter<Integer, Capability> deviceCapabilities_converter_ = new Internal.ListAdapter.Converter<Integer, Capability>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceCapability.1
            @Override // com.google.protobuf.Internal.ListAdapter.Converter
            public Capability convert(Integer num) {
                Capability capabilityForNumber = Capability.forNumber(num.intValue());
                return capabilityForNumber == null ? Capability.UNRECOGNIZED : capabilityForNumber;
            }
        };
        private int bitField0_;
        private int deviceCapabilitiesMemoizedSerializedSize;
        private Internal.IntList deviceCapabilities_ = GeneratedMessageLite.emptyIntList();
        private DeviceInfo info_;

        public static final class Builder extends GeneratedMessageLite.Builder<DeviceCapability, Builder> implements DeviceCapabilityOrBuilder {
            public Builder addAllDeviceCapabilities(Iterable<? extends Capability> iterable) {
                copyOnWrite();
                ((DeviceCapability) this.instance).addAllDeviceCapabilities(iterable);
                return this;
            }

            public Builder addAllDeviceCapabilitiesValue(Iterable<Integer> iterable) {
                copyOnWrite();
                ((DeviceCapability) this.instance).addAllDeviceCapabilitiesValue(iterable);
                return this;
            }

            public Builder addDeviceCapabilities(Capability capability) {
                copyOnWrite();
                ((DeviceCapability) this.instance).addDeviceCapabilities(capability);
                return this;
            }

            public Builder addDeviceCapabilitiesValue(int i) {
                copyOnWrite();
                ((DeviceCapability) this.instance).addDeviceCapabilitiesValue(i);
                return this;
            }

            public Builder clearDeviceCapabilities() {
                copyOnWrite();
                ((DeviceCapability) this.instance).clearDeviceCapabilities();
                return this;
            }

            public Builder clearInfo() {
                copyOnWrite();
                ((DeviceCapability) this.instance).clearInfo();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceCapabilityOrBuilder
            public Capability getDeviceCapabilities(int i) {
                return ((DeviceCapability) this.instance).getDeviceCapabilities(i);
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceCapabilityOrBuilder
            public int getDeviceCapabilitiesCount() {
                return ((DeviceCapability) this.instance).getDeviceCapabilitiesCount();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceCapabilityOrBuilder
            public List<Capability> getDeviceCapabilitiesList() {
                return ((DeviceCapability) this.instance).getDeviceCapabilitiesList();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceCapabilityOrBuilder
            public int getDeviceCapabilitiesValue(int i) {
                return ((DeviceCapability) this.instance).getDeviceCapabilitiesValue(i);
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceCapabilityOrBuilder
            public List<Integer> getDeviceCapabilitiesValueList() {
                return Collections.unmodifiableList(((DeviceCapability) this.instance).getDeviceCapabilitiesValueList());
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceCapabilityOrBuilder
            public DeviceInfo getInfo() {
                return ((DeviceCapability) this.instance).getInfo();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceCapabilityOrBuilder
            public boolean hasInfo() {
                return ((DeviceCapability) this.instance).hasInfo();
            }

            public Builder mergeInfo(DeviceInfo deviceInfo) {
                copyOnWrite();
                ((DeviceCapability) this.instance).mergeInfo(deviceInfo);
                return this;
            }

            public Builder setDeviceCapabilities(int i, Capability capability) {
                copyOnWrite();
                ((DeviceCapability) this.instance).setDeviceCapabilities(i, capability);
                return this;
            }

            public Builder setDeviceCapabilitiesValue(int i, int i2) {
                copyOnWrite();
                ((DeviceCapability) this.instance).setDeviceCapabilitiesValue(i, i2);
                return this;
            }

            public Builder setInfo(DeviceInfo deviceInfo) {
                copyOnWrite();
                ((DeviceCapability) this.instance).setInfo(deviceInfo);
                return this;
            }

            private Builder() {
                super(DeviceCapability.DEFAULT_INSTANCE);
            }

            public Builder setInfo(DeviceInfo.Builder builder) {
                copyOnWrite();
                ((DeviceCapability) this.instance).setInfo(builder.build());
                return this;
            }
        }

        static {
            DeviceCapability deviceCapability = new DeviceCapability();
            DEFAULT_INSTANCE = deviceCapability;
            GeneratedMessageLite.registerDefaultInstance(DeviceCapability.class, deviceCapability);
        }

        private DeviceCapability() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllDeviceCapabilities(Iterable<? extends Capability> iterable) {
            ensureDeviceCapabilitiesIsMutable();
            Iterator<? extends Capability> it = iterable.iterator();
            while (it.hasNext()) {
                this.deviceCapabilities_.addInt(it.next().getNumber());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllDeviceCapabilitiesValue(Iterable<Integer> iterable) {
            ensureDeviceCapabilitiesIsMutable();
            Iterator<Integer> it = iterable.iterator();
            while (it.hasNext()) {
                this.deviceCapabilities_.addInt(it.next().intValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addDeviceCapabilities(Capability capability) {
            capability.getClass();
            ensureDeviceCapabilitiesIsMutable();
            this.deviceCapabilities_.addInt(capability.getNumber());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addDeviceCapabilitiesValue(int i) {
            ensureDeviceCapabilitiesIsMutable();
            this.deviceCapabilities_.addInt(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeviceCapabilities() {
            this.deviceCapabilities_ = GeneratedMessageLite.emptyIntList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInfo() {
            this.info_ = null;
            this.bitField0_ &= -2;
        }

        private void ensureDeviceCapabilitiesIsMutable() {
            Internal.IntList intList = this.deviceCapabilities_;
            if (intList.isModifiable()) {
                return;
            }
            this.deviceCapabilities_ = GeneratedMessageLite.mutableCopy(intList);
        }

        public static DeviceCapability getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeInfo(DeviceInfo deviceInfo) {
            deviceInfo.getClass();
            DeviceInfo deviceInfo2 = this.info_;
            if (deviceInfo2 == null || deviceInfo2 == DeviceInfo.getDefaultInstance()) {
                this.info_ = deviceInfo;
            } else {
                this.info_ = DeviceInfo.newBuilder(this.info_).mergeFrom((DeviceInfo.Builder) deviceInfo).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DeviceCapability parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DeviceCapability) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DeviceCapability parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DeviceCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<DeviceCapability> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceCapabilities(int i, Capability capability) {
            capability.getClass();
            ensureDeviceCapabilitiesIsMutable();
            this.deviceCapabilities_.setInt(i, capability.getNumber());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceCapabilitiesValue(int i, int i2) {
            ensureDeviceCapabilitiesIsMutable();
            this.deviceCapabilities_.setInt(i, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInfo(DeviceInfo deviceInfo) {
            deviceInfo.getClass();
            this.info_ = deviceInfo;
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new DeviceCapability();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002,", new Object[]{"bitField0_", "info_", "deviceCapabilities_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DeviceCapability> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (DeviceCapability.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceCapabilityOrBuilder
        public Capability getDeviceCapabilities(int i) {
            Capability capabilityForNumber = Capability.forNumber(this.deviceCapabilities_.getInt(i));
            return capabilityForNumber == null ? Capability.UNRECOGNIZED : capabilityForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceCapabilityOrBuilder
        public int getDeviceCapabilitiesCount() {
            return this.deviceCapabilities_.size();
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceCapabilityOrBuilder
        public List<Capability> getDeviceCapabilitiesList() {
            return new Internal.ListAdapter(this.deviceCapabilities_, deviceCapabilities_converter_);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceCapabilityOrBuilder
        public int getDeviceCapabilitiesValue(int i) {
            return this.deviceCapabilities_.getInt(i);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceCapabilityOrBuilder
        public List<Integer> getDeviceCapabilitiesValueList() {
            return this.deviceCapabilities_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceCapabilityOrBuilder
        public DeviceInfo getInfo() {
            DeviceInfo deviceInfo = this.info_;
            return deviceInfo == null ? DeviceInfo.getDefaultInstance() : deviceInfo;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceCapabilityOrBuilder
        public boolean hasInfo() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(DeviceCapability deviceCapability) {
            return DEFAULT_INSTANCE.createBuilder(deviceCapability);
        }

        public static DeviceCapability parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DeviceCapability) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DeviceCapability parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static DeviceCapability parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DeviceCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static DeviceCapability parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static DeviceCapability parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DeviceCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DeviceCapability parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static DeviceCapability parseFrom(InputStream inputStream) throws IOException {
            return (DeviceCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DeviceCapability parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DeviceCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DeviceCapability parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (DeviceCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static DeviceCapability parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DeviceCapability) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface DeviceCapabilityOrBuilder extends MessageLiteOrBuilder {
        Capability getDeviceCapabilities(int i);

        int getDeviceCapabilitiesCount();

        List<Capability> getDeviceCapabilitiesList();

        int getDeviceCapabilitiesValue(int i);

        List<Integer> getDeviceCapabilitiesValueList();

        DeviceInfo getInfo();

        boolean hasInfo();
    }

    public static final class DeviceInfo extends GeneratedMessageLite<DeviceInfo, Builder> implements DeviceInfoOrBuilder {
        private static final DeviceInfo DEFAULT_INSTANCE;
        public static final int DEVICE_MODEL_FIELD_NUMBER = 2;
        public static final int DEVICE_NAME_FIELD_NUMBER = 1;
        public static final int DEVICE_SKU_FIELD_NUMBER = 3;
        private static volatile Parser<DeviceInfo> PARSER = null;
        public static final int SOFTWEAR_VERSION_FIELD_NUMBER = 4;
        private String deviceName_ = "";
        private String deviceModel_ = "";
        private String deviceSku_ = "";
        private String softwearVersion_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<DeviceInfo, Builder> implements DeviceInfoOrBuilder {
            public Builder clearDeviceModel() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearDeviceModel();
                return this;
            }

            public Builder clearDeviceName() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearDeviceName();
                return this;
            }

            public Builder clearDeviceSku() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearDeviceSku();
                return this;
            }

            public Builder clearSoftwearVersion() {
                copyOnWrite();
                ((DeviceInfo) this.instance).clearSoftwearVersion();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceInfoOrBuilder
            public String getDeviceModel() {
                return ((DeviceInfo) this.instance).getDeviceModel();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceInfoOrBuilder
            public ByteString getDeviceModelBytes() {
                return ((DeviceInfo) this.instance).getDeviceModelBytes();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceInfoOrBuilder
            public String getDeviceName() {
                return ((DeviceInfo) this.instance).getDeviceName();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceInfoOrBuilder
            public ByteString getDeviceNameBytes() {
                return ((DeviceInfo) this.instance).getDeviceNameBytes();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceInfoOrBuilder
            public String getDeviceSku() {
                return ((DeviceInfo) this.instance).getDeviceSku();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceInfoOrBuilder
            public ByteString getDeviceSkuBytes() {
                return ((DeviceInfo) this.instance).getDeviceSkuBytes();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceInfoOrBuilder
            public String getSoftwearVersion() {
                return ((DeviceInfo) this.instance).getSoftwearVersion();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceInfoOrBuilder
            public ByteString getSoftwearVersionBytes() {
                return ((DeviceInfo) this.instance).getSoftwearVersionBytes();
            }

            public Builder setDeviceModel(String str) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setDeviceModel(str);
                return this;
            }

            public Builder setDeviceModelBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((DeviceInfo) this.instance).setDeviceModelBytes(byteString);
                return this;
            }

            public Builder setDeviceName(String str) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setDeviceName(str);
                return this;
            }

            public Builder setDeviceNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((DeviceInfo) this.instance).setDeviceNameBytes(byteString);
                return this;
            }

            public Builder setDeviceSku(String str) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setDeviceSku(str);
                return this;
            }

            public Builder setDeviceSkuBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((DeviceInfo) this.instance).setDeviceSkuBytes(byteString);
                return this;
            }

            public Builder setSoftwearVersion(String str) {
                copyOnWrite();
                ((DeviceInfo) this.instance).setSoftwearVersion(str);
                return this;
            }

            public Builder setSoftwearVersionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((DeviceInfo) this.instance).setSoftwearVersionBytes(byteString);
                return this;
            }

            private Builder() {
                super(DeviceInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            DeviceInfo deviceInfo = new DeviceInfo();
            DEFAULT_INSTANCE = deviceInfo;
            GeneratedMessageLite.registerDefaultInstance(DeviceInfo.class, deviceInfo);
        }

        private DeviceInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeviceModel() {
            this.deviceModel_ = getDefaultInstance().getDeviceModel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeviceName() {
            this.deviceName_ = getDefaultInstance().getDeviceName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeviceSku() {
            this.deviceSku_ = getDefaultInstance().getDeviceSku();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSoftwearVersion() {
            this.softwearVersion_ = getDefaultInstance().getSoftwearVersion();
        }

        public static DeviceInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DeviceInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DeviceInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DeviceInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<DeviceInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceModel(String str) {
            str.getClass();
            this.deviceModel_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceModelBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.deviceModel_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceName(String str) {
            str.getClass();
            this.deviceName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.deviceName_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceSku(String str) {
            str.getClass();
            this.deviceSku_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceSkuBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.deviceSku_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSoftwearVersion(String str) {
            str.getClass();
            this.softwearVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSoftwearVersionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.softwearVersion_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new DeviceInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ", new Object[]{"deviceName_", "deviceModel_", "deviceSku_", "softwearVersion_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DeviceInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (DeviceInfo.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceInfoOrBuilder
        public String getDeviceModel() {
            return this.deviceModel_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceInfoOrBuilder
        public ByteString getDeviceModelBytes() {
            return ByteString.copyFromUtf8(this.deviceModel_);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceInfoOrBuilder
        public String getDeviceName() {
            return this.deviceName_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceInfoOrBuilder
        public ByteString getDeviceNameBytes() {
            return ByteString.copyFromUtf8(this.deviceName_);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceInfoOrBuilder
        public String getDeviceSku() {
            return this.deviceSku_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceInfoOrBuilder
        public ByteString getDeviceSkuBytes() {
            return ByteString.copyFromUtf8(this.deviceSku_);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceInfoOrBuilder
        public String getSoftwearVersion() {
            return this.softwearVersion_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.DeviceInfoOrBuilder
        public ByteString getSoftwearVersionBytes() {
            return ByteString.copyFromUtf8(this.softwearVersion_);
        }

        public static Builder newBuilder(DeviceInfo deviceInfo) {
            return DEFAULT_INSTANCE.createBuilder(deviceInfo);
        }

        public static DeviceInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DeviceInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DeviceInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static DeviceInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static DeviceInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static DeviceInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DeviceInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static DeviceInfo parseFrom(InputStream inputStream) throws IOException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DeviceInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DeviceInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static DeviceInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface DeviceInfoOrBuilder extends MessageLiteOrBuilder {
        String getDeviceModel();

        ByteString getDeviceModelBytes();

        String getDeviceName();

        ByteString getDeviceNameBytes();

        String getDeviceSku();

        ByteString getDeviceSkuBytes();

        String getSoftwearVersion();

        ByteString getSoftwearVersionBytes();
    }

    public enum ExerciseControlAction implements Internal.EnumLite {
        EXERCISE_CONTROL_ACTION_UNKNOWN(0),
        EXERCISE_CONTROL_ACTION_PAUSE(1),
        EXERCISE_CONTROL_ACTION_RESUME(2),
        EXERCISE_CONTROL_ACTION_SEGMENT(3),
        UNRECOGNIZED(-1);

        public static final int EXERCISE_CONTROL_ACTION_PAUSE_VALUE = 1;
        public static final int EXERCISE_CONTROL_ACTION_RESUME_VALUE = 2;
        public static final int EXERCISE_CONTROL_ACTION_SEGMENT_VALUE = 3;
        public static final int EXERCISE_CONTROL_ACTION_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<ExerciseControlAction> internalValueMap = new Internal.EnumLiteMap<ExerciseControlAction>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlAction.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ExerciseControlAction findValueByNumber(int i) {
                return ExerciseControlAction.forNumber(i);
            }
        };
        private final int value;

        public static final class ExerciseControlActionVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ExerciseControlActionVerifier();

            private ExerciseControlActionVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ExerciseControlAction.forNumber(i) != null;
            }
        }

        ExerciseControlAction(int i) {
            this.value = i;
        }

        public static ExerciseControlAction forNumber(int i) {
            if (i == 0) {
                return EXERCISE_CONTROL_ACTION_UNKNOWN;
            }
            if (i == 1) {
                return EXERCISE_CONTROL_ACTION_PAUSE;
            }
            if (i == 2) {
                return EXERCISE_CONTROL_ACTION_RESUME;
            }
            if (i != 3) {
                return null;
            }
            return EXERCISE_CONTROL_ACTION_SEGMENT;
        }

        public static Internal.EnumLiteMap<ExerciseControlAction> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ExerciseControlActionVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ExerciseControlAction valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class ExerciseControlRequest extends GeneratedMessageLite<ExerciseControlRequest, Builder> implements ExerciseControlRequestOrBuilder {
        public static final int ACTION_FIELD_NUMBER = 2;
        public static final int ACTION_TIMESTAMP_FIELD_NUMBER = 4;
        private static final ExerciseControlRequest DEFAULT_INSTANCE;
        public static final int HEADER_FIELD_NUMBER = 1;
        private static volatile Parser<ExerciseControlRequest> PARSER = null;
        public static final int SOURCE_FIELD_NUMBER = 5;
        public static final int SPORT_FIELD_NUMBER = 3;
        private int actionTimestamp_;
        private int action_;
        private int bitField0_;
        private ScreenMirrorHeader header_;
        private int source_;
        private ScreenMirrorSportInfo sport_;

        public static final class Builder extends GeneratedMessageLite.Builder<ExerciseControlRequest, Builder> implements ExerciseControlRequestOrBuilder {
            public Builder clearAction() {
                copyOnWrite();
                ((ExerciseControlRequest) this.instance).clearAction();
                return this;
            }

            public Builder clearActionTimestamp() {
                copyOnWrite();
                ((ExerciseControlRequest) this.instance).clearActionTimestamp();
                return this;
            }

            public Builder clearHeader() {
                copyOnWrite();
                ((ExerciseControlRequest) this.instance).clearHeader();
                return this;
            }

            public Builder clearSource() {
                copyOnWrite();
                ((ExerciseControlRequest) this.instance).clearSource();
                return this;
            }

            public Builder clearSport() {
                copyOnWrite();
                ((ExerciseControlRequest) this.instance).clearSport();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlRequestOrBuilder
            public ExerciseControlAction getAction() {
                return ((ExerciseControlRequest) this.instance).getAction();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlRequestOrBuilder
            public int getActionTimestamp() {
                return ((ExerciseControlRequest) this.instance).getActionTimestamp();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlRequestOrBuilder
            public int getActionValue() {
                return ((ExerciseControlRequest) this.instance).getActionValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlRequestOrBuilder
            public ScreenMirrorHeader getHeader() {
                return ((ExerciseControlRequest) this.instance).getHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlRequestOrBuilder
            public ScreenMirrorOperateSource getSource() {
                return ((ExerciseControlRequest) this.instance).getSource();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlRequestOrBuilder
            public int getSourceValue() {
                return ((ExerciseControlRequest) this.instance).getSourceValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlRequestOrBuilder
            public ScreenMirrorSportInfo getSport() {
                return ((ExerciseControlRequest) this.instance).getSport();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlRequestOrBuilder
            public boolean hasHeader() {
                return ((ExerciseControlRequest) this.instance).hasHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlRequestOrBuilder
            public boolean hasSport() {
                return ((ExerciseControlRequest) this.instance).hasSport();
            }

            public Builder mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ExerciseControlRequest) this.instance).mergeHeader(screenMirrorHeader);
                return this;
            }

            public Builder mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ExerciseControlRequest) this.instance).mergeSport(screenMirrorSportInfo);
                return this;
            }

            public Builder setAction(ExerciseControlAction exerciseControlAction) {
                copyOnWrite();
                ((ExerciseControlRequest) this.instance).setAction(exerciseControlAction);
                return this;
            }

            public Builder setActionTimestamp(int i) {
                copyOnWrite();
                ((ExerciseControlRequest) this.instance).setActionTimestamp(i);
                return this;
            }

            public Builder setActionValue(int i) {
                copyOnWrite();
                ((ExerciseControlRequest) this.instance).setActionValue(i);
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ExerciseControlRequest) this.instance).setHeader(screenMirrorHeader);
                return this;
            }

            public Builder setSource(ScreenMirrorOperateSource screenMirrorOperateSource) {
                copyOnWrite();
                ((ExerciseControlRequest) this.instance).setSource(screenMirrorOperateSource);
                return this;
            }

            public Builder setSourceValue(int i) {
                copyOnWrite();
                ((ExerciseControlRequest) this.instance).setSourceValue(i);
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ExerciseControlRequest) this.instance).setSport(screenMirrorSportInfo);
                return this;
            }

            private Builder() {
                super(ExerciseControlRequest.DEFAULT_INSTANCE);
            }

            public Builder setHeader(ScreenMirrorHeader.Builder builder) {
                copyOnWrite();
                ((ExerciseControlRequest) this.instance).setHeader(builder.build());
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo.Builder builder) {
                copyOnWrite();
                ((ExerciseControlRequest) this.instance).setSport(builder.build());
                return this;
            }
        }

        static {
            ExerciseControlRequest exerciseControlRequest = new ExerciseControlRequest();
            DEFAULT_INSTANCE = exerciseControlRequest;
            GeneratedMessageLite.registerDefaultInstance(ExerciseControlRequest.class, exerciseControlRequest);
        }

        private ExerciseControlRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAction() {
            this.action_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearActionTimestamp() {
            this.actionTimestamp_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSource() {
            this.source_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSport() {
            this.sport_ = null;
            this.bitField0_ &= -3;
        }

        public static ExerciseControlRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            ScreenMirrorHeader screenMirrorHeader2 = this.header_;
            if (screenMirrorHeader2 == null || screenMirrorHeader2 == ScreenMirrorHeader.getDefaultInstance()) {
                this.header_ = screenMirrorHeader;
            } else {
                this.header_ = ScreenMirrorHeader.newBuilder(this.header_).mergeFrom((ScreenMirrorHeader.Builder) screenMirrorHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            ScreenMirrorSportInfo screenMirrorSportInfo2 = this.sport_;
            if (screenMirrorSportInfo2 == null || screenMirrorSportInfo2 == ScreenMirrorSportInfo.getDefaultInstance()) {
                this.sport_ = screenMirrorSportInfo;
            } else {
                this.sport_ = ScreenMirrorSportInfo.newBuilder(this.sport_).mergeFrom((ScreenMirrorSportInfo.Builder) screenMirrorSportInfo).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ExerciseControlRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ExerciseControlRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseControlRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ExerciseControlRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ExerciseControlRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAction(ExerciseControlAction exerciseControlAction) {
            this.action_ = exerciseControlAction.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActionTimestamp(int i) {
            this.actionTimestamp_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActionValue(int i) {
            this.action_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            this.header_ = screenMirrorHeader;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSource(ScreenMirrorOperateSource screenMirrorOperateSource) {
            this.source_ = screenMirrorOperateSource.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSourceValue(int i) {
            this.source_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            this.sport_ = screenMirrorSportInfo;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ExerciseControlRequest();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001\u0004\u000b\u0005\f", new Object[]{"bitField0_", "header_", "action_", "sport_", "actionTimestamp_", "source_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ExerciseControlRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ExerciseControlRequest.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlRequestOrBuilder
        public ExerciseControlAction getAction() {
            ExerciseControlAction exerciseControlActionForNumber = ExerciseControlAction.forNumber(this.action_);
            return exerciseControlActionForNumber == null ? ExerciseControlAction.UNRECOGNIZED : exerciseControlActionForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlRequestOrBuilder
        public int getActionTimestamp() {
            return this.actionTimestamp_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlRequestOrBuilder
        public int getActionValue() {
            return this.action_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlRequestOrBuilder
        public ScreenMirrorHeader getHeader() {
            ScreenMirrorHeader screenMirrorHeader = this.header_;
            return screenMirrorHeader == null ? ScreenMirrorHeader.getDefaultInstance() : screenMirrorHeader;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlRequestOrBuilder
        public ScreenMirrorOperateSource getSource() {
            ScreenMirrorOperateSource screenMirrorOperateSourceForNumber = ScreenMirrorOperateSource.forNumber(this.source_);
            return screenMirrorOperateSourceForNumber == null ? ScreenMirrorOperateSource.UNRECOGNIZED : screenMirrorOperateSourceForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlRequestOrBuilder
        public int getSourceValue() {
            return this.source_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlRequestOrBuilder
        public ScreenMirrorSportInfo getSport() {
            ScreenMirrorSportInfo screenMirrorSportInfo = this.sport_;
            return screenMirrorSportInfo == null ? ScreenMirrorSportInfo.getDefaultInstance() : screenMirrorSportInfo;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlRequestOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlRequestOrBuilder
        public boolean hasSport() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(ExerciseControlRequest exerciseControlRequest) {
            return DEFAULT_INSTANCE.createBuilder(exerciseControlRequest);
        }

        public static ExerciseControlRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseControlRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseControlRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseControlRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ExerciseControlRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ExerciseControlRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ExerciseControlRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseControlRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ExerciseControlRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ExerciseControlRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ExerciseControlRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseControlRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ExerciseControlRequest parseFrom(InputStream inputStream) throws IOException {
            return (ExerciseControlRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseControlRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseControlRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseControlRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ExerciseControlRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ExerciseControlRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseControlRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ExerciseControlRequestOrBuilder extends MessageLiteOrBuilder {
        ExerciseControlAction getAction();

        int getActionTimestamp();

        int getActionValue();

        ScreenMirrorHeader getHeader();

        ScreenMirrorOperateSource getSource();

        int getSourceValue();

        ScreenMirrorSportInfo getSport();

        boolean hasHeader();

        boolean hasSport();
    }

    public static final class ExerciseControlResponse extends GeneratedMessageLite<ExerciseControlResponse, Builder> implements ExerciseControlResponseOrBuilder {
        public static final int ACTION_FIELD_NUMBER = 3;
        private static final ExerciseControlResponse DEFAULT_INSTANCE;
        public static final int HEADER_FIELD_NUMBER = 1;
        private static volatile Parser<ExerciseControlResponse> PARSER = null;
        public static final int RESULT_CODE_FIELD_NUMBER = 2;
        public static final int SPORT_FIELD_NUMBER = 4;
        private int action_;
        private int bitField0_;
        private ScreenMirrorHeader header_;
        private int resultCode_;
        private ScreenMirrorSportInfo sport_;

        public static final class Builder extends GeneratedMessageLite.Builder<ExerciseControlResponse, Builder> implements ExerciseControlResponseOrBuilder {
            public Builder clearAction() {
                copyOnWrite();
                ((ExerciseControlResponse) this.instance).clearAction();
                return this;
            }

            public Builder clearHeader() {
                copyOnWrite();
                ((ExerciseControlResponse) this.instance).clearHeader();
                return this;
            }

            public Builder clearResultCode() {
                copyOnWrite();
                ((ExerciseControlResponse) this.instance).clearResultCode();
                return this;
            }

            public Builder clearSport() {
                copyOnWrite();
                ((ExerciseControlResponse) this.instance).clearSport();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlResponseOrBuilder
            public ExerciseControlAction getAction() {
                return ((ExerciseControlResponse) this.instance).getAction();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlResponseOrBuilder
            public int getActionValue() {
                return ((ExerciseControlResponse) this.instance).getActionValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlResponseOrBuilder
            public ScreenMirrorHeader getHeader() {
                return ((ExerciseControlResponse) this.instance).getHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlResponseOrBuilder
            public ScreenMirrorResultCode getResultCode() {
                return ((ExerciseControlResponse) this.instance).getResultCode();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlResponseOrBuilder
            public int getResultCodeValue() {
                return ((ExerciseControlResponse) this.instance).getResultCodeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlResponseOrBuilder
            public ScreenMirrorSportInfo getSport() {
                return ((ExerciseControlResponse) this.instance).getSport();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlResponseOrBuilder
            public boolean hasHeader() {
                return ((ExerciseControlResponse) this.instance).hasHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlResponseOrBuilder
            public boolean hasSport() {
                return ((ExerciseControlResponse) this.instance).hasSport();
            }

            public Builder mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ExerciseControlResponse) this.instance).mergeHeader(screenMirrorHeader);
                return this;
            }

            public Builder mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ExerciseControlResponse) this.instance).mergeSport(screenMirrorSportInfo);
                return this;
            }

            public Builder setAction(ExerciseControlAction exerciseControlAction) {
                copyOnWrite();
                ((ExerciseControlResponse) this.instance).setAction(exerciseControlAction);
                return this;
            }

            public Builder setActionValue(int i) {
                copyOnWrite();
                ((ExerciseControlResponse) this.instance).setActionValue(i);
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ExerciseControlResponse) this.instance).setHeader(screenMirrorHeader);
                return this;
            }

            public Builder setResultCode(ScreenMirrorResultCode screenMirrorResultCode) {
                copyOnWrite();
                ((ExerciseControlResponse) this.instance).setResultCode(screenMirrorResultCode);
                return this;
            }

            public Builder setResultCodeValue(int i) {
                copyOnWrite();
                ((ExerciseControlResponse) this.instance).setResultCodeValue(i);
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ExerciseControlResponse) this.instance).setSport(screenMirrorSportInfo);
                return this;
            }

            private Builder() {
                super(ExerciseControlResponse.DEFAULT_INSTANCE);
            }

            public Builder setHeader(ScreenMirrorHeader.Builder builder) {
                copyOnWrite();
                ((ExerciseControlResponse) this.instance).setHeader(builder.build());
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo.Builder builder) {
                copyOnWrite();
                ((ExerciseControlResponse) this.instance).setSport(builder.build());
                return this;
            }
        }

        static {
            ExerciseControlResponse exerciseControlResponse = new ExerciseControlResponse();
            DEFAULT_INSTANCE = exerciseControlResponse;
            GeneratedMessageLite.registerDefaultInstance(ExerciseControlResponse.class, exerciseControlResponse);
        }

        private ExerciseControlResponse() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAction() {
            this.action_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResultCode() {
            this.resultCode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSport() {
            this.sport_ = null;
            this.bitField0_ &= -3;
        }

        public static ExerciseControlResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            ScreenMirrorHeader screenMirrorHeader2 = this.header_;
            if (screenMirrorHeader2 == null || screenMirrorHeader2 == ScreenMirrorHeader.getDefaultInstance()) {
                this.header_ = screenMirrorHeader;
            } else {
                this.header_ = ScreenMirrorHeader.newBuilder(this.header_).mergeFrom((ScreenMirrorHeader.Builder) screenMirrorHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            ScreenMirrorSportInfo screenMirrorSportInfo2 = this.sport_;
            if (screenMirrorSportInfo2 == null || screenMirrorSportInfo2 == ScreenMirrorSportInfo.getDefaultInstance()) {
                this.sport_ = screenMirrorSportInfo;
            } else {
                this.sport_ = ScreenMirrorSportInfo.newBuilder(this.sport_).mergeFrom((ScreenMirrorSportInfo.Builder) screenMirrorSportInfo).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ExerciseControlResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ExerciseControlResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseControlResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ExerciseControlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ExerciseControlResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAction(ExerciseControlAction exerciseControlAction) {
            this.action_ = exerciseControlAction.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActionValue(int i) {
            this.action_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            this.header_ = screenMirrorHeader;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResultCode(ScreenMirrorResultCode screenMirrorResultCode) {
            this.resultCode_ = screenMirrorResultCode.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResultCodeValue(int i) {
            this.resultCode_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            this.sport_ = screenMirrorSportInfo;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ExerciseControlResponse();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\f\u0004ဉ\u0001", new Object[]{"bitField0_", "header_", "resultCode_", "action_", "sport_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ExerciseControlResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ExerciseControlResponse.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlResponseOrBuilder
        public ExerciseControlAction getAction() {
            ExerciseControlAction exerciseControlActionForNumber = ExerciseControlAction.forNumber(this.action_);
            return exerciseControlActionForNumber == null ? ExerciseControlAction.UNRECOGNIZED : exerciseControlActionForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlResponseOrBuilder
        public int getActionValue() {
            return this.action_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlResponseOrBuilder
        public ScreenMirrorHeader getHeader() {
            ScreenMirrorHeader screenMirrorHeader = this.header_;
            return screenMirrorHeader == null ? ScreenMirrorHeader.getDefaultInstance() : screenMirrorHeader;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlResponseOrBuilder
        public ScreenMirrorResultCode getResultCode() {
            ScreenMirrorResultCode screenMirrorResultCodeForNumber = ScreenMirrorResultCode.forNumber(this.resultCode_);
            return screenMirrorResultCodeForNumber == null ? ScreenMirrorResultCode.UNRECOGNIZED : screenMirrorResultCodeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlResponseOrBuilder
        public int getResultCodeValue() {
            return this.resultCode_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlResponseOrBuilder
        public ScreenMirrorSportInfo getSport() {
            ScreenMirrorSportInfo screenMirrorSportInfo = this.sport_;
            return screenMirrorSportInfo == null ? ScreenMirrorSportInfo.getDefaultInstance() : screenMirrorSportInfo;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlResponseOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseControlResponseOrBuilder
        public boolean hasSport() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(ExerciseControlResponse exerciseControlResponse) {
            return DEFAULT_INSTANCE.createBuilder(exerciseControlResponse);
        }

        public static ExerciseControlResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseControlResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseControlResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseControlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ExerciseControlResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ExerciseControlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ExerciseControlResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseControlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ExerciseControlResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ExerciseControlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ExerciseControlResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseControlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ExerciseControlResponse parseFrom(InputStream inputStream) throws IOException {
            return (ExerciseControlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseControlResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseControlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseControlResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ExerciseControlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ExerciseControlResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseControlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ExerciseControlResponseOrBuilder extends MessageLiteOrBuilder {
        ExerciseControlAction getAction();

        int getActionValue();

        ScreenMirrorHeader getHeader();

        ScreenMirrorResultCode getResultCode();

        int getResultCodeValue();

        ScreenMirrorSportInfo getSport();

        boolean hasHeader();

        boolean hasSport();
    }

    public enum ExerciseEndAction implements Internal.EnumLite {
        EXERCISE_END_ACTION_UNKNOWN(0),
        EXERCISE_END_ACTION_PRE_END(1),
        EXERCISE_END_ACTION_END(2),
        EXERCISE_END_ACTION_CANCEL_END(3),
        UNRECOGNIZED(-1);

        public static final int EXERCISE_END_ACTION_CANCEL_END_VALUE = 3;
        public static final int EXERCISE_END_ACTION_END_VALUE = 2;
        public static final int EXERCISE_END_ACTION_PRE_END_VALUE = 1;
        public static final int EXERCISE_END_ACTION_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<ExerciseEndAction> internalValueMap = new Internal.EnumLiteMap<ExerciseEndAction>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndAction.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ExerciseEndAction findValueByNumber(int i) {
                return ExerciseEndAction.forNumber(i);
            }
        };
        private final int value;

        public static final class ExerciseEndActionVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ExerciseEndActionVerifier();

            private ExerciseEndActionVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ExerciseEndAction.forNumber(i) != null;
            }
        }

        ExerciseEndAction(int i) {
            this.value = i;
        }

        public static ExerciseEndAction forNumber(int i) {
            if (i == 0) {
                return EXERCISE_END_ACTION_UNKNOWN;
            }
            if (i == 1) {
                return EXERCISE_END_ACTION_PRE_END;
            }
            if (i == 2) {
                return EXERCISE_END_ACTION_END;
            }
            if (i != 3) {
                return null;
            }
            return EXERCISE_END_ACTION_CANCEL_END;
        }

        public static Internal.EnumLiteMap<ExerciseEndAction> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ExerciseEndActionVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ExerciseEndAction valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum ExerciseEndConfirmDecision implements Internal.EnumLite {
        EXERCISE_END_CONFIRM_DECISION_UNKNOWN(0),
        EXERCISE_END_CONFIRM_DECISION_CONTINUE(1),
        EXERCISE_END_CONFIRM_DECISION_END_WITHOUT_SAVE(2),
        UNRECOGNIZED(-1);

        public static final int EXERCISE_END_CONFIRM_DECISION_CONTINUE_VALUE = 1;
        public static final int EXERCISE_END_CONFIRM_DECISION_END_WITHOUT_SAVE_VALUE = 2;
        public static final int EXERCISE_END_CONFIRM_DECISION_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<ExerciseEndConfirmDecision> internalValueMap = new Internal.EnumLiteMap<ExerciseEndConfirmDecision>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndConfirmDecision.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ExerciseEndConfirmDecision findValueByNumber(int i) {
                return ExerciseEndConfirmDecision.forNumber(i);
            }
        };
        private final int value;

        public static final class ExerciseEndConfirmDecisionVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ExerciseEndConfirmDecisionVerifier();

            private ExerciseEndConfirmDecisionVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ExerciseEndConfirmDecision.forNumber(i) != null;
            }
        }

        ExerciseEndConfirmDecision(int i) {
            this.value = i;
        }

        public static ExerciseEndConfirmDecision forNumber(int i) {
            if (i == 0) {
                return EXERCISE_END_CONFIRM_DECISION_UNKNOWN;
            }
            if (i == 1) {
                return EXERCISE_END_CONFIRM_DECISION_CONTINUE;
            }
            if (i != 2) {
                return null;
            }
            return EXERCISE_END_CONFIRM_DECISION_END_WITHOUT_SAVE;
        }

        public static Internal.EnumLiteMap<ExerciseEndConfirmDecision> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ExerciseEndConfirmDecisionVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ExerciseEndConfirmDecision valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class ExerciseEndRequest extends GeneratedMessageLite<ExerciseEndRequest, Builder> implements ExerciseEndRequestOrBuilder {
        public static final int ACTION_FIELD_NUMBER = 2;
        public static final int ACTION_TIMESTAMP_FIELD_NUMBER = 4;
        private static final ExerciseEndRequest DEFAULT_INSTANCE;
        public static final int HEADER_FIELD_NUMBER = 1;
        public static final int MODIFY_DATA_FIELD_NUMBER = 7;
        private static volatile Parser<ExerciseEndRequest> PARSER = null;
        public static final int SAVE_TYPE_FIELD_NUMBER = 6;
        public static final int SOURCE_FIELD_NUMBER = 5;
        public static final int SPORT_FIELD_NUMBER = 3;
        private int actionTimestamp_;
        private int action_;
        private int bitField0_;
        private ScreenMirrorHeader header_;
        private DataCellArr modifyData_;
        private int saveType_;
        private int source_;
        private ScreenMirrorSportInfo sport_;

        public static final class Builder extends GeneratedMessageLite.Builder<ExerciseEndRequest, Builder> implements ExerciseEndRequestOrBuilder {
            public Builder clearAction() {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).clearAction();
                return this;
            }

            public Builder clearActionTimestamp() {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).clearActionTimestamp();
                return this;
            }

            public Builder clearHeader() {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).clearHeader();
                return this;
            }

            public Builder clearModifyData() {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).clearModifyData();
                return this;
            }

            public Builder clearSaveType() {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).clearSaveType();
                return this;
            }

            public Builder clearSource() {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).clearSource();
                return this;
            }

            public Builder clearSport() {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).clearSport();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
            public ExerciseEndAction getAction() {
                return ((ExerciseEndRequest) this.instance).getAction();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
            public int getActionTimestamp() {
                return ((ExerciseEndRequest) this.instance).getActionTimestamp();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
            public int getActionValue() {
                return ((ExerciseEndRequest) this.instance).getActionValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
            public ScreenMirrorHeader getHeader() {
                return ((ExerciseEndRequest) this.instance).getHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
            public DataCellArr getModifyData() {
                return ((ExerciseEndRequest) this.instance).getModifyData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
            public ExerciseSaveType getSaveType() {
                return ((ExerciseEndRequest) this.instance).getSaveType();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
            public int getSaveTypeValue() {
                return ((ExerciseEndRequest) this.instance).getSaveTypeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
            public ScreenMirrorOperateSource getSource() {
                return ((ExerciseEndRequest) this.instance).getSource();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
            public int getSourceValue() {
                return ((ExerciseEndRequest) this.instance).getSourceValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
            public ScreenMirrorSportInfo getSport() {
                return ((ExerciseEndRequest) this.instance).getSport();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
            public boolean hasHeader() {
                return ((ExerciseEndRequest) this.instance).hasHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
            public boolean hasModifyData() {
                return ((ExerciseEndRequest) this.instance).hasModifyData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
            public boolean hasSaveType() {
                return ((ExerciseEndRequest) this.instance).hasSaveType();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
            public boolean hasSport() {
                return ((ExerciseEndRequest) this.instance).hasSport();
            }

            public Builder mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).mergeHeader(screenMirrorHeader);
                return this;
            }

            public Builder mergeModifyData(DataCellArr dataCellArr) {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).mergeModifyData(dataCellArr);
                return this;
            }

            public Builder mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).mergeSport(screenMirrorSportInfo);
                return this;
            }

            public Builder setAction(ExerciseEndAction exerciseEndAction) {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).setAction(exerciseEndAction);
                return this;
            }

            public Builder setActionTimestamp(int i) {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).setActionTimestamp(i);
                return this;
            }

            public Builder setActionValue(int i) {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).setActionValue(i);
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).setHeader(screenMirrorHeader);
                return this;
            }

            public Builder setModifyData(DataCellArr dataCellArr) {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).setModifyData(dataCellArr);
                return this;
            }

            public Builder setSaveType(ExerciseSaveType exerciseSaveType) {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).setSaveType(exerciseSaveType);
                return this;
            }

            public Builder setSaveTypeValue(int i) {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).setSaveTypeValue(i);
                return this;
            }

            public Builder setSource(ScreenMirrorOperateSource screenMirrorOperateSource) {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).setSource(screenMirrorOperateSource);
                return this;
            }

            public Builder setSourceValue(int i) {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).setSourceValue(i);
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).setSport(screenMirrorSportInfo);
                return this;
            }

            private Builder() {
                super(ExerciseEndRequest.DEFAULT_INSTANCE);
            }

            public Builder setHeader(ScreenMirrorHeader.Builder builder) {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).setHeader(builder.build());
                return this;
            }

            public Builder setModifyData(DataCellArr.Builder builder) {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).setModifyData(builder.build());
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo.Builder builder) {
                copyOnWrite();
                ((ExerciseEndRequest) this.instance).setSport(builder.build());
                return this;
            }
        }

        static {
            ExerciseEndRequest exerciseEndRequest = new ExerciseEndRequest();
            DEFAULT_INSTANCE = exerciseEndRequest;
            GeneratedMessageLite.registerDefaultInstance(ExerciseEndRequest.class, exerciseEndRequest);
        }

        private ExerciseEndRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAction() {
            this.action_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearActionTimestamp() {
            this.actionTimestamp_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearModifyData() {
            this.modifyData_ = null;
            this.bitField0_ &= -9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSaveType() {
            this.bitField0_ &= -5;
            this.saveType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSource() {
            this.source_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSport() {
            this.sport_ = null;
            this.bitField0_ &= -3;
        }

        public static ExerciseEndRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            ScreenMirrorHeader screenMirrorHeader2 = this.header_;
            if (screenMirrorHeader2 == null || screenMirrorHeader2 == ScreenMirrorHeader.getDefaultInstance()) {
                this.header_ = screenMirrorHeader;
            } else {
                this.header_ = ScreenMirrorHeader.newBuilder(this.header_).mergeFrom((ScreenMirrorHeader.Builder) screenMirrorHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeModifyData(DataCellArr dataCellArr) {
            dataCellArr.getClass();
            DataCellArr dataCellArr2 = this.modifyData_;
            if (dataCellArr2 == null || dataCellArr2 == DataCellArr.getDefaultInstance()) {
                this.modifyData_ = dataCellArr;
            } else {
                this.modifyData_ = DataCellArr.newBuilder(this.modifyData_).mergeFrom((DataCellArr.Builder) dataCellArr).buildPartial();
            }
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            ScreenMirrorSportInfo screenMirrorSportInfo2 = this.sport_;
            if (screenMirrorSportInfo2 == null || screenMirrorSportInfo2 == ScreenMirrorSportInfo.getDefaultInstance()) {
                this.sport_ = screenMirrorSportInfo;
            } else {
                this.sport_ = ScreenMirrorSportInfo.newBuilder(this.sport_).mergeFrom((ScreenMirrorSportInfo.Builder) screenMirrorSportInfo).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ExerciseEndRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ExerciseEndRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseEndRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ExerciseEndRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ExerciseEndRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAction(ExerciseEndAction exerciseEndAction) {
            this.action_ = exerciseEndAction.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActionTimestamp(int i) {
            this.actionTimestamp_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActionValue(int i) {
            this.action_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            this.header_ = screenMirrorHeader;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModifyData(DataCellArr dataCellArr) {
            dataCellArr.getClass();
            this.modifyData_ = dataCellArr;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSaveType(ExerciseSaveType exerciseSaveType) {
            this.saveType_ = exerciseSaveType.getNumber();
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSaveTypeValue(int i) {
            this.bitField0_ |= 4;
            this.saveType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSource(ScreenMirrorOperateSource screenMirrorOperateSource) {
            this.source_ = screenMirrorOperateSource.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSourceValue(int i) {
            this.source_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            this.sport_ = screenMirrorSportInfo;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ExerciseEndRequest();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001\u0004\u000b\u0005\f\u0006ဌ\u0002\u0007ဉ\u0003", new Object[]{"bitField0_", "header_", "action_", "sport_", "actionTimestamp_", "source_", "saveType_", "modifyData_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ExerciseEndRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ExerciseEndRequest.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
        public ExerciseEndAction getAction() {
            ExerciseEndAction exerciseEndActionForNumber = ExerciseEndAction.forNumber(this.action_);
            return exerciseEndActionForNumber == null ? ExerciseEndAction.UNRECOGNIZED : exerciseEndActionForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
        public int getActionTimestamp() {
            return this.actionTimestamp_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
        public int getActionValue() {
            return this.action_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
        public ScreenMirrorHeader getHeader() {
            ScreenMirrorHeader screenMirrorHeader = this.header_;
            return screenMirrorHeader == null ? ScreenMirrorHeader.getDefaultInstance() : screenMirrorHeader;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
        public DataCellArr getModifyData() {
            DataCellArr dataCellArr = this.modifyData_;
            return dataCellArr == null ? DataCellArr.getDefaultInstance() : dataCellArr;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
        public ExerciseSaveType getSaveType() {
            ExerciseSaveType exerciseSaveTypeForNumber = ExerciseSaveType.forNumber(this.saveType_);
            return exerciseSaveTypeForNumber == null ? ExerciseSaveType.UNRECOGNIZED : exerciseSaveTypeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
        public int getSaveTypeValue() {
            return this.saveType_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
        public ScreenMirrorOperateSource getSource() {
            ScreenMirrorOperateSource screenMirrorOperateSourceForNumber = ScreenMirrorOperateSource.forNumber(this.source_);
            return screenMirrorOperateSourceForNumber == null ? ScreenMirrorOperateSource.UNRECOGNIZED : screenMirrorOperateSourceForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
        public int getSourceValue() {
            return this.source_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
        public ScreenMirrorSportInfo getSport() {
            ScreenMirrorSportInfo screenMirrorSportInfo = this.sport_;
            return screenMirrorSportInfo == null ? ScreenMirrorSportInfo.getDefaultInstance() : screenMirrorSportInfo;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
        public boolean hasModifyData() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
        public boolean hasSaveType() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndRequestOrBuilder
        public boolean hasSport() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(ExerciseEndRequest exerciseEndRequest) {
            return DEFAULT_INSTANCE.createBuilder(exerciseEndRequest);
        }

        public static ExerciseEndRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseEndRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseEndRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseEndRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ExerciseEndRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ExerciseEndRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ExerciseEndRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseEndRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ExerciseEndRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ExerciseEndRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ExerciseEndRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseEndRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ExerciseEndRequest parseFrom(InputStream inputStream) throws IOException {
            return (ExerciseEndRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseEndRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseEndRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseEndRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ExerciseEndRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ExerciseEndRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseEndRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ExerciseEndRequestOrBuilder extends MessageLiteOrBuilder {
        ExerciseEndAction getAction();

        int getActionTimestamp();

        int getActionValue();

        ScreenMirrorHeader getHeader();

        DataCellArr getModifyData();

        ExerciseSaveType getSaveType();

        int getSaveTypeValue();

        ScreenMirrorOperateSource getSource();

        int getSourceValue();

        ScreenMirrorSportInfo getSport();

        boolean hasHeader();

        boolean hasModifyData();

        boolean hasSaveType();

        boolean hasSport();
    }

    public static final class ExerciseEndResponse extends GeneratedMessageLite<ExerciseEndResponse, Builder> implements ExerciseEndResponseOrBuilder {
        public static final int ACTION_FIELD_NUMBER = 3;
        private static final ExerciseEndResponse DEFAULT_INSTANCE;
        public static final int HEADER_FIELD_NUMBER = 1;
        private static volatile Parser<ExerciseEndResponse> PARSER = null;
        public static final int REASON_CODE_FIELD_NUMBER = 5;
        public static final int RESULT_CODE_FIELD_NUMBER = 2;
        public static final int SPORT_FIELD_NUMBER = 4;
        private int action_;
        private int bitField0_;
        private ScreenMirrorHeader header_;
        private DetailReasonCode reasonCode_;
        private int resultCode_;
        private ScreenMirrorSportInfo sport_;

        public static final class Builder extends GeneratedMessageLite.Builder<ExerciseEndResponse, Builder> implements ExerciseEndResponseOrBuilder {
            public Builder clearAction() {
                copyOnWrite();
                ((ExerciseEndResponse) this.instance).clearAction();
                return this;
            }

            public Builder clearHeader() {
                copyOnWrite();
                ((ExerciseEndResponse) this.instance).clearHeader();
                return this;
            }

            public Builder clearReasonCode() {
                copyOnWrite();
                ((ExerciseEndResponse) this.instance).clearReasonCode();
                return this;
            }

            public Builder clearResultCode() {
                copyOnWrite();
                ((ExerciseEndResponse) this.instance).clearResultCode();
                return this;
            }

            public Builder clearSport() {
                copyOnWrite();
                ((ExerciseEndResponse) this.instance).clearSport();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
            public ExerciseEndAction getAction() {
                return ((ExerciseEndResponse) this.instance).getAction();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
            public int getActionValue() {
                return ((ExerciseEndResponse) this.instance).getActionValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
            public ScreenMirrorHeader getHeader() {
                return ((ExerciseEndResponse) this.instance).getHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
            public DetailReasonCode getReasonCode() {
                return ((ExerciseEndResponse) this.instance).getReasonCode();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
            public ScreenMirrorResultCode getResultCode() {
                return ((ExerciseEndResponse) this.instance).getResultCode();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
            public int getResultCodeValue() {
                return ((ExerciseEndResponse) this.instance).getResultCodeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
            public ScreenMirrorSportInfo getSport() {
                return ((ExerciseEndResponse) this.instance).getSport();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
            public boolean hasHeader() {
                return ((ExerciseEndResponse) this.instance).hasHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
            public boolean hasReasonCode() {
                return ((ExerciseEndResponse) this.instance).hasReasonCode();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
            public boolean hasSport() {
                return ((ExerciseEndResponse) this.instance).hasSport();
            }

            public Builder mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ExerciseEndResponse) this.instance).mergeHeader(screenMirrorHeader);
                return this;
            }

            public Builder mergeReasonCode(DetailReasonCode detailReasonCode) {
                copyOnWrite();
                ((ExerciseEndResponse) this.instance).mergeReasonCode(detailReasonCode);
                return this;
            }

            public Builder mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ExerciseEndResponse) this.instance).mergeSport(screenMirrorSportInfo);
                return this;
            }

            public Builder setAction(ExerciseEndAction exerciseEndAction) {
                copyOnWrite();
                ((ExerciseEndResponse) this.instance).setAction(exerciseEndAction);
                return this;
            }

            public Builder setActionValue(int i) {
                copyOnWrite();
                ((ExerciseEndResponse) this.instance).setActionValue(i);
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ExerciseEndResponse) this.instance).setHeader(screenMirrorHeader);
                return this;
            }

            public Builder setReasonCode(DetailReasonCode detailReasonCode) {
                copyOnWrite();
                ((ExerciseEndResponse) this.instance).setReasonCode(detailReasonCode);
                return this;
            }

            public Builder setResultCode(ScreenMirrorResultCode screenMirrorResultCode) {
                copyOnWrite();
                ((ExerciseEndResponse) this.instance).setResultCode(screenMirrorResultCode);
                return this;
            }

            public Builder setResultCodeValue(int i) {
                copyOnWrite();
                ((ExerciseEndResponse) this.instance).setResultCodeValue(i);
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ExerciseEndResponse) this.instance).setSport(screenMirrorSportInfo);
                return this;
            }

            private Builder() {
                super(ExerciseEndResponse.DEFAULT_INSTANCE);
            }

            public Builder setHeader(ScreenMirrorHeader.Builder builder) {
                copyOnWrite();
                ((ExerciseEndResponse) this.instance).setHeader(builder.build());
                return this;
            }

            public Builder setReasonCode(DetailReasonCode.Builder builder) {
                copyOnWrite();
                ((ExerciseEndResponse) this.instance).setReasonCode(builder.build());
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo.Builder builder) {
                copyOnWrite();
                ((ExerciseEndResponse) this.instance).setSport(builder.build());
                return this;
            }
        }

        static {
            ExerciseEndResponse exerciseEndResponse = new ExerciseEndResponse();
            DEFAULT_INSTANCE = exerciseEndResponse;
            GeneratedMessageLite.registerDefaultInstance(ExerciseEndResponse.class, exerciseEndResponse);
        }

        private ExerciseEndResponse() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAction() {
            this.action_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReasonCode() {
            this.reasonCode_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResultCode() {
            this.resultCode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSport() {
            this.sport_ = null;
            this.bitField0_ &= -3;
        }

        public static ExerciseEndResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            ScreenMirrorHeader screenMirrorHeader2 = this.header_;
            if (screenMirrorHeader2 == null || screenMirrorHeader2 == ScreenMirrorHeader.getDefaultInstance()) {
                this.header_ = screenMirrorHeader;
            } else {
                this.header_ = ScreenMirrorHeader.newBuilder(this.header_).mergeFrom((ScreenMirrorHeader.Builder) screenMirrorHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeReasonCode(DetailReasonCode detailReasonCode) {
            detailReasonCode.getClass();
            DetailReasonCode detailReasonCode2 = this.reasonCode_;
            if (detailReasonCode2 == null || detailReasonCode2 == DetailReasonCode.getDefaultInstance()) {
                this.reasonCode_ = detailReasonCode;
            } else {
                this.reasonCode_ = DetailReasonCode.newBuilder(this.reasonCode_).mergeFrom((DetailReasonCode.Builder) detailReasonCode).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            ScreenMirrorSportInfo screenMirrorSportInfo2 = this.sport_;
            if (screenMirrorSportInfo2 == null || screenMirrorSportInfo2 == ScreenMirrorSportInfo.getDefaultInstance()) {
                this.sport_ = screenMirrorSportInfo;
            } else {
                this.sport_ = ScreenMirrorSportInfo.newBuilder(this.sport_).mergeFrom((ScreenMirrorSportInfo.Builder) screenMirrorSportInfo).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ExerciseEndResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ExerciseEndResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseEndResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ExerciseEndResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ExerciseEndResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAction(ExerciseEndAction exerciseEndAction) {
            this.action_ = exerciseEndAction.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActionValue(int i) {
            this.action_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            this.header_ = screenMirrorHeader;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReasonCode(DetailReasonCode detailReasonCode) {
            detailReasonCode.getClass();
            this.reasonCode_ = detailReasonCode;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResultCode(ScreenMirrorResultCode screenMirrorResultCode) {
            this.resultCode_ = screenMirrorResultCode.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResultCodeValue(int i) {
            this.resultCode_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            this.sport_ = screenMirrorSportInfo;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ExerciseEndResponse();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\f\u0004ဉ\u0001\u0005ဉ\u0002", new Object[]{"bitField0_", "header_", "resultCode_", "action_", "sport_", "reasonCode_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ExerciseEndResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ExerciseEndResponse.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
        public ExerciseEndAction getAction() {
            ExerciseEndAction exerciseEndActionForNumber = ExerciseEndAction.forNumber(this.action_);
            return exerciseEndActionForNumber == null ? ExerciseEndAction.UNRECOGNIZED : exerciseEndActionForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
        public int getActionValue() {
            return this.action_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
        public ScreenMirrorHeader getHeader() {
            ScreenMirrorHeader screenMirrorHeader = this.header_;
            return screenMirrorHeader == null ? ScreenMirrorHeader.getDefaultInstance() : screenMirrorHeader;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
        public DetailReasonCode getReasonCode() {
            DetailReasonCode detailReasonCode = this.reasonCode_;
            return detailReasonCode == null ? DetailReasonCode.getDefaultInstance() : detailReasonCode;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
        public ScreenMirrorResultCode getResultCode() {
            ScreenMirrorResultCode screenMirrorResultCodeForNumber = ScreenMirrorResultCode.forNumber(this.resultCode_);
            return screenMirrorResultCodeForNumber == null ? ScreenMirrorResultCode.UNRECOGNIZED : screenMirrorResultCodeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
        public int getResultCodeValue() {
            return this.resultCode_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
        public ScreenMirrorSportInfo getSport() {
            ScreenMirrorSportInfo screenMirrorSportInfo = this.sport_;
            return screenMirrorSportInfo == null ? ScreenMirrorSportInfo.getDefaultInstance() : screenMirrorSportInfo;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
        public boolean hasReasonCode() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseEndResponseOrBuilder
        public boolean hasSport() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(ExerciseEndResponse exerciseEndResponse) {
            return DEFAULT_INSTANCE.createBuilder(exerciseEndResponse);
        }

        public static ExerciseEndResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseEndResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseEndResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseEndResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ExerciseEndResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ExerciseEndResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ExerciseEndResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseEndResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ExerciseEndResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ExerciseEndResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ExerciseEndResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseEndResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ExerciseEndResponse parseFrom(InputStream inputStream) throws IOException {
            return (ExerciseEndResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseEndResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseEndResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseEndResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ExerciseEndResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ExerciseEndResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseEndResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ExerciseEndResponseOrBuilder extends MessageLiteOrBuilder {
        ExerciseEndAction getAction();

        int getActionValue();

        ScreenMirrorHeader getHeader();

        DetailReasonCode getReasonCode();

        ScreenMirrorResultCode getResultCode();

        int getResultCodeValue();

        ScreenMirrorSportInfo getSport();

        boolean hasHeader();

        boolean hasReasonCode();

        boolean hasSport();
    }

    public static final class ExerciseGoal extends GeneratedMessageLite<ExerciseGoal, Builder> implements ExerciseGoalOrBuilder {
        public static final int DATA_TYPE_CONDITION_FIELD_NUMBER = 2;
        private static final ExerciseGoal DEFAULT_INSTANCE;
        public static final int EXERCISE_GOAL_TYPE_FIELD_NUMBER = 1;
        private static volatile Parser<ExerciseGoal> PARSER;
        private int bitField0_;
        private DataTypeCondition dataTypeCondition_;
        private int exerciseGoalType_;

        public static final class Builder extends GeneratedMessageLite.Builder<ExerciseGoal, Builder> implements ExerciseGoalOrBuilder {
            public Builder clearDataTypeCondition() {
                copyOnWrite();
                ((ExerciseGoal) this.instance).clearDataTypeCondition();
                return this;
            }

            public Builder clearExerciseGoalType() {
                copyOnWrite();
                ((ExerciseGoal) this.instance).clearExerciseGoalType();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseGoalOrBuilder
            public DataTypeCondition getDataTypeCondition() {
                return ((ExerciseGoal) this.instance).getDataTypeCondition();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseGoalOrBuilder
            public ExerciseGoalType getExerciseGoalType() {
                return ((ExerciseGoal) this.instance).getExerciseGoalType();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseGoalOrBuilder
            public int getExerciseGoalTypeValue() {
                return ((ExerciseGoal) this.instance).getExerciseGoalTypeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseGoalOrBuilder
            public boolean hasDataTypeCondition() {
                return ((ExerciseGoal) this.instance).hasDataTypeCondition();
            }

            public Builder mergeDataTypeCondition(DataTypeCondition dataTypeCondition) {
                copyOnWrite();
                ((ExerciseGoal) this.instance).mergeDataTypeCondition(dataTypeCondition);
                return this;
            }

            public Builder setDataTypeCondition(DataTypeCondition dataTypeCondition) {
                copyOnWrite();
                ((ExerciseGoal) this.instance).setDataTypeCondition(dataTypeCondition);
                return this;
            }

            public Builder setExerciseGoalType(ExerciseGoalType exerciseGoalType) {
                copyOnWrite();
                ((ExerciseGoal) this.instance).setExerciseGoalType(exerciseGoalType);
                return this;
            }

            public Builder setExerciseGoalTypeValue(int i) {
                copyOnWrite();
                ((ExerciseGoal) this.instance).setExerciseGoalTypeValue(i);
                return this;
            }

            private Builder() {
                super(ExerciseGoal.DEFAULT_INSTANCE);
            }

            public Builder setDataTypeCondition(DataTypeCondition.Builder builder) {
                copyOnWrite();
                ((ExerciseGoal) this.instance).setDataTypeCondition(builder.build());
                return this;
            }
        }

        static {
            ExerciseGoal exerciseGoal = new ExerciseGoal();
            DEFAULT_INSTANCE = exerciseGoal;
            GeneratedMessageLite.registerDefaultInstance(ExerciseGoal.class, exerciseGoal);
        }

        private ExerciseGoal() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDataTypeCondition() {
            this.dataTypeCondition_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExerciseGoalType() {
            this.exerciseGoalType_ = 0;
        }

        public static ExerciseGoal getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeDataTypeCondition(DataTypeCondition dataTypeCondition) {
            dataTypeCondition.getClass();
            DataTypeCondition dataTypeCondition2 = this.dataTypeCondition_;
            if (dataTypeCondition2 == null || dataTypeCondition2 == DataTypeCondition.getDefaultInstance()) {
                this.dataTypeCondition_ = dataTypeCondition;
            } else {
                this.dataTypeCondition_ = DataTypeCondition.newBuilder(this.dataTypeCondition_).mergeFrom((DataTypeCondition.Builder) dataTypeCondition).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ExerciseGoal parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ExerciseGoal) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseGoal parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ExerciseGoal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ExerciseGoal> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDataTypeCondition(DataTypeCondition dataTypeCondition) {
            dataTypeCondition.getClass();
            this.dataTypeCondition_ = dataTypeCondition;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExerciseGoalType(ExerciseGoalType exerciseGoalType) {
            this.exerciseGoalType_ = exerciseGoalType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExerciseGoalTypeValue(int i) {
            this.exerciseGoalType_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ExerciseGoal();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002ဉ\u0000", new Object[]{"bitField0_", "exerciseGoalType_", "dataTypeCondition_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ExerciseGoal> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ExerciseGoal.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseGoalOrBuilder
        public DataTypeCondition getDataTypeCondition() {
            DataTypeCondition dataTypeCondition = this.dataTypeCondition_;
            return dataTypeCondition == null ? DataTypeCondition.getDefaultInstance() : dataTypeCondition;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseGoalOrBuilder
        public ExerciseGoalType getExerciseGoalType() {
            ExerciseGoalType exerciseGoalTypeForNumber = ExerciseGoalType.forNumber(this.exerciseGoalType_);
            return exerciseGoalTypeForNumber == null ? ExerciseGoalType.UNRECOGNIZED : exerciseGoalTypeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseGoalOrBuilder
        public int getExerciseGoalTypeValue() {
            return this.exerciseGoalType_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseGoalOrBuilder
        public boolean hasDataTypeCondition() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(ExerciseGoal exerciseGoal) {
            return DEFAULT_INSTANCE.createBuilder(exerciseGoal);
        }

        public static ExerciseGoal parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseGoal) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseGoal parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseGoal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ExerciseGoal parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ExerciseGoal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ExerciseGoal parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseGoal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ExerciseGoal parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ExerciseGoal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ExerciseGoal parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseGoal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ExerciseGoal parseFrom(InputStream inputStream) throws IOException {
            return (ExerciseGoal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseGoal parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseGoal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseGoal parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ExerciseGoal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ExerciseGoal parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseGoal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ExerciseGoalOrBuilder extends MessageLiteOrBuilder {
        DataTypeCondition getDataTypeCondition();

        ExerciseGoalType getExerciseGoalType();

        int getExerciseGoalTypeValue();

        boolean hasDataTypeCondition();
    }

    public enum ExerciseGoalType implements Internal.EnumLite {
        EXERCISE_GOAL_TYPE_UNKNOWN(0),
        EXERCISE_GOAL_TYPE_ONE_TIME(1),
        EXERCISE_GOAL_TYPE_REPEATED(2),
        UNRECOGNIZED(-1);

        public static final int EXERCISE_GOAL_TYPE_ONE_TIME_VALUE = 1;
        public static final int EXERCISE_GOAL_TYPE_REPEATED_VALUE = 2;
        public static final int EXERCISE_GOAL_TYPE_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<ExerciseGoalType> internalValueMap = new Internal.EnumLiteMap<ExerciseGoalType>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseGoalType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ExerciseGoalType findValueByNumber(int i) {
                return ExerciseGoalType.forNumber(i);
            }
        };
        private final int value;

        public static final class ExerciseGoalTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ExerciseGoalTypeVerifier();

            private ExerciseGoalTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ExerciseGoalType.forNumber(i) != null;
            }
        }

        ExerciseGoalType(int i) {
            this.value = i;
        }

        public static ExerciseGoalType forNumber(int i) {
            if (i == 0) {
                return EXERCISE_GOAL_TYPE_UNKNOWN;
            }
            if (i == 1) {
                return EXERCISE_GOAL_TYPE_ONE_TIME;
            }
            if (i != 2) {
                return null;
            }
            return EXERCISE_GOAL_TYPE_REPEATED;
        }

        public static Internal.EnumLiteMap<ExerciseGoalType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ExerciseGoalTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ExerciseGoalType valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum ExerciseMCUState implements Internal.EnumLite {
        EXERCISE_MCU_STATE_UNKNOWN(0),
        EXERCISE_MCU_PRE_START_STATUS(1),
        EXERCISE_MCU_STATE_ACTIVE(2),
        EXERCISE_MCU_STATE_PAUSED(3),
        EXERCISE_MCU_STOPPING_STATUS(4),
        EXERCISE_MCU_PRE_STOP_STATUS(5),
        EXERCISE_MCU_STATE_PREPARE(6),
        UNRECOGNIZED(-1);

        public static final int EXERCISE_MCU_PRE_START_STATUS_VALUE = 1;
        public static final int EXERCISE_MCU_PRE_STOP_STATUS_VALUE = 5;
        public static final int EXERCISE_MCU_STATE_ACTIVE_VALUE = 2;
        public static final int EXERCISE_MCU_STATE_PAUSED_VALUE = 3;
        public static final int EXERCISE_MCU_STATE_PREPARE_VALUE = 6;
        public static final int EXERCISE_MCU_STATE_UNKNOWN_VALUE = 0;
        public static final int EXERCISE_MCU_STOPPING_STATUS_VALUE = 4;
        private static final Internal.EnumLiteMap<ExerciseMCUState> internalValueMap = new Internal.EnumLiteMap<ExerciseMCUState>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseMCUState.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ExerciseMCUState findValueByNumber(int i) {
                return ExerciseMCUState.forNumber(i);
            }
        };
        private final int value;

        public static final class ExerciseMCUStateVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ExerciseMCUStateVerifier();

            private ExerciseMCUStateVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ExerciseMCUState.forNumber(i) != null;
            }
        }

        ExerciseMCUState(int i) {
            this.value = i;
        }

        public static ExerciseMCUState forNumber(int i) {
            switch (i) {
                case 0:
                    return EXERCISE_MCU_STATE_UNKNOWN;
                case 1:
                    return EXERCISE_MCU_PRE_START_STATUS;
                case 2:
                    return EXERCISE_MCU_STATE_ACTIVE;
                case 3:
                    return EXERCISE_MCU_STATE_PAUSED;
                case 4:
                    return EXERCISE_MCU_STOPPING_STATUS;
                case 5:
                    return EXERCISE_MCU_PRE_STOP_STATUS;
                case 6:
                    return EXERCISE_MCU_STATE_PREPARE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<ExerciseMCUState> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ExerciseMCUStateVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ExerciseMCUState valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class ExerciseSampleData extends GeneratedMessageLite<ExerciseSampleData, Builder> implements ExerciseSampleDataOrBuilder {
        public static final int DATA_FIELD_NUMBER = 2;
        private static final ExerciseSampleData DEFAULT_INSTANCE;
        public static final int HEADER_FIELD_NUMBER = 1;
        private static volatile Parser<ExerciseSampleData> PARSER;
        private int bitField0_;
        private DataCellArr data_;
        private ScreenMirrorHeader header_;

        public static final class Builder extends GeneratedMessageLite.Builder<ExerciseSampleData, Builder> implements ExerciseSampleDataOrBuilder {
            public Builder clearData() {
                copyOnWrite();
                ((ExerciseSampleData) this.instance).clearData();
                return this;
            }

            public Builder clearHeader() {
                copyOnWrite();
                ((ExerciseSampleData) this.instance).clearHeader();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseSampleDataOrBuilder
            public DataCellArr getData() {
                return ((ExerciseSampleData) this.instance).getData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseSampleDataOrBuilder
            public ScreenMirrorHeader getHeader() {
                return ((ExerciseSampleData) this.instance).getHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseSampleDataOrBuilder
            public boolean hasData() {
                return ((ExerciseSampleData) this.instance).hasData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseSampleDataOrBuilder
            public boolean hasHeader() {
                return ((ExerciseSampleData) this.instance).hasHeader();
            }

            public Builder mergeData(DataCellArr dataCellArr) {
                copyOnWrite();
                ((ExerciseSampleData) this.instance).mergeData(dataCellArr);
                return this;
            }

            public Builder mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ExerciseSampleData) this.instance).mergeHeader(screenMirrorHeader);
                return this;
            }

            public Builder setData(DataCellArr dataCellArr) {
                copyOnWrite();
                ((ExerciseSampleData) this.instance).setData(dataCellArr);
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ExerciseSampleData) this.instance).setHeader(screenMirrorHeader);
                return this;
            }

            private Builder() {
                super(ExerciseSampleData.DEFAULT_INSTANCE);
            }

            public Builder setData(DataCellArr.Builder builder) {
                copyOnWrite();
                ((ExerciseSampleData) this.instance).setData(builder.build());
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader.Builder builder) {
                copyOnWrite();
                ((ExerciseSampleData) this.instance).setHeader(builder.build());
                return this;
            }
        }

        static {
            ExerciseSampleData exerciseSampleData = new ExerciseSampleData();
            DEFAULT_INSTANCE = exerciseSampleData;
            GeneratedMessageLite.registerDefaultInstance(ExerciseSampleData.class, exerciseSampleData);
        }

        private ExerciseSampleData() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        public static ExerciseSampleData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeData(DataCellArr dataCellArr) {
            dataCellArr.getClass();
            DataCellArr dataCellArr2 = this.data_;
            if (dataCellArr2 == null || dataCellArr2 == DataCellArr.getDefaultInstance()) {
                this.data_ = dataCellArr;
            } else {
                this.data_ = DataCellArr.newBuilder(this.data_).mergeFrom((DataCellArr.Builder) dataCellArr).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            ScreenMirrorHeader screenMirrorHeader2 = this.header_;
            if (screenMirrorHeader2 == null || screenMirrorHeader2 == ScreenMirrorHeader.getDefaultInstance()) {
                this.header_ = screenMirrorHeader;
            } else {
                this.header_ = ScreenMirrorHeader.newBuilder(this.header_).mergeFrom((ScreenMirrorHeader.Builder) screenMirrorHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ExerciseSampleData parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ExerciseSampleData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseSampleData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ExerciseSampleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ExerciseSampleData> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(DataCellArr dataCellArr) {
            dataCellArr.getClass();
            this.data_ = dataCellArr;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            this.header_ = screenMirrorHeader;
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ExerciseSampleData();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "header_", "data_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ExerciseSampleData> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ExerciseSampleData.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseSampleDataOrBuilder
        public DataCellArr getData() {
            DataCellArr dataCellArr = this.data_;
            return dataCellArr == null ? DataCellArr.getDefaultInstance() : dataCellArr;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseSampleDataOrBuilder
        public ScreenMirrorHeader getHeader() {
            ScreenMirrorHeader screenMirrorHeader = this.header_;
            return screenMirrorHeader == null ? ScreenMirrorHeader.getDefaultInstance() : screenMirrorHeader;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseSampleDataOrBuilder
        public boolean hasData() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseSampleDataOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(ExerciseSampleData exerciseSampleData) {
            return DEFAULT_INSTANCE.createBuilder(exerciseSampleData);
        }

        public static ExerciseSampleData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseSampleData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseSampleData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseSampleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ExerciseSampleData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ExerciseSampleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ExerciseSampleData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseSampleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ExerciseSampleData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ExerciseSampleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ExerciseSampleData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseSampleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ExerciseSampleData parseFrom(InputStream inputStream) throws IOException {
            return (ExerciseSampleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseSampleData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseSampleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseSampleData parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ExerciseSampleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ExerciseSampleData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseSampleData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ExerciseSampleDataOrBuilder extends MessageLiteOrBuilder {
        DataCellArr getData();

        ScreenMirrorHeader getHeader();

        boolean hasData();

        boolean hasHeader();
    }

    public enum ExerciseSaveType implements Internal.EnumLite {
        EXERCISE_SAVE_TYPE_UNKNOWN(0),
        EXERCISE_SAVE_TYPE_NOT_SAVE(1),
        EXERCISE_SAVE_TYPE_SAVE(2),
        EXERCISE_SAVE_TYPE_DEVICE_DECIDE(3),
        UNRECOGNIZED(-1);

        public static final int EXERCISE_SAVE_TYPE_DEVICE_DECIDE_VALUE = 3;
        public static final int EXERCISE_SAVE_TYPE_NOT_SAVE_VALUE = 1;
        public static final int EXERCISE_SAVE_TYPE_SAVE_VALUE = 2;
        public static final int EXERCISE_SAVE_TYPE_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<ExerciseSaveType> internalValueMap = new Internal.EnumLiteMap<ExerciseSaveType>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseSaveType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ExerciseSaveType findValueByNumber(int i) {
                return ExerciseSaveType.forNumber(i);
            }
        };
        private final int value;

        public static final class ExerciseSaveTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ExerciseSaveTypeVerifier();

            private ExerciseSaveTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ExerciseSaveType.forNumber(i) != null;
            }
        }

        ExerciseSaveType(int i) {
            this.value = i;
        }

        public static ExerciseSaveType forNumber(int i) {
            if (i == 0) {
                return EXERCISE_SAVE_TYPE_UNKNOWN;
            }
            if (i == 1) {
                return EXERCISE_SAVE_TYPE_NOT_SAVE;
            }
            if (i == 2) {
                return EXERCISE_SAVE_TYPE_SAVE;
            }
            if (i != 3) {
                return null;
            }
            return EXERCISE_SAVE_TYPE_DEVICE_DECIDE;
        }

        public static Internal.EnumLiteMap<ExerciseSaveType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ExerciseSaveTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ExerciseSaveType valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class ExerciseStateQueryRequest extends GeneratedMessageLite<ExerciseStateQueryRequest, Builder> implements ExerciseStateQueryRequestOrBuilder {
        private static final ExerciseStateQueryRequest DEFAULT_INSTANCE;
        public static final int HEADER_FIELD_NUMBER = 1;
        private static volatile Parser<ExerciseStateQueryRequest> PARSER;
        private int bitField0_;
        private ScreenMirrorHeader header_;

        public static final class Builder extends GeneratedMessageLite.Builder<ExerciseStateQueryRequest, Builder> implements ExerciseStateQueryRequestOrBuilder {
            public Builder clearHeader() {
                copyOnWrite();
                ((ExerciseStateQueryRequest) this.instance).clearHeader();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateQueryRequestOrBuilder
            public ScreenMirrorHeader getHeader() {
                return ((ExerciseStateQueryRequest) this.instance).getHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateQueryRequestOrBuilder
            public boolean hasHeader() {
                return ((ExerciseStateQueryRequest) this.instance).hasHeader();
            }

            public Builder mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ExerciseStateQueryRequest) this.instance).mergeHeader(screenMirrorHeader);
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ExerciseStateQueryRequest) this.instance).setHeader(screenMirrorHeader);
                return this;
            }

            private Builder() {
                super(ExerciseStateQueryRequest.DEFAULT_INSTANCE);
            }

            public Builder setHeader(ScreenMirrorHeader.Builder builder) {
                copyOnWrite();
                ((ExerciseStateQueryRequest) this.instance).setHeader(builder.build());
                return this;
            }
        }

        static {
            ExerciseStateQueryRequest exerciseStateQueryRequest = new ExerciseStateQueryRequest();
            DEFAULT_INSTANCE = exerciseStateQueryRequest;
            GeneratedMessageLite.registerDefaultInstance(ExerciseStateQueryRequest.class, exerciseStateQueryRequest);
        }

        private ExerciseStateQueryRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        public static ExerciseStateQueryRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            ScreenMirrorHeader screenMirrorHeader2 = this.header_;
            if (screenMirrorHeader2 == null || screenMirrorHeader2 == ScreenMirrorHeader.getDefaultInstance()) {
                this.header_ = screenMirrorHeader;
            } else {
                this.header_ = ScreenMirrorHeader.newBuilder(this.header_).mergeFrom((ScreenMirrorHeader.Builder) screenMirrorHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ExerciseStateQueryRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ExerciseStateQueryRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseStateQueryRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ExerciseStateQueryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ExerciseStateQueryRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            this.header_ = screenMirrorHeader;
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ExerciseStateQueryRequest();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "header_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ExerciseStateQueryRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ExerciseStateQueryRequest.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateQueryRequestOrBuilder
        public ScreenMirrorHeader getHeader() {
            ScreenMirrorHeader screenMirrorHeader = this.header_;
            return screenMirrorHeader == null ? ScreenMirrorHeader.getDefaultInstance() : screenMirrorHeader;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateQueryRequestOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(ExerciseStateQueryRequest exerciseStateQueryRequest) {
            return DEFAULT_INSTANCE.createBuilder(exerciseStateQueryRequest);
        }

        public static ExerciseStateQueryRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseStateQueryRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseStateQueryRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseStateQueryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ExerciseStateQueryRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ExerciseStateQueryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ExerciseStateQueryRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseStateQueryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ExerciseStateQueryRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ExerciseStateQueryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ExerciseStateQueryRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseStateQueryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ExerciseStateQueryRequest parseFrom(InputStream inputStream) throws IOException {
            return (ExerciseStateQueryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseStateQueryRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseStateQueryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseStateQueryRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ExerciseStateQueryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ExerciseStateQueryRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseStateQueryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ExerciseStateQueryRequestOrBuilder extends MessageLiteOrBuilder {
        ScreenMirrorHeader getHeader();

        boolean hasHeader();
    }

    public static final class ExerciseStateResponse extends GeneratedMessageLite<ExerciseStateResponse, Builder> implements ExerciseStateResponseOrBuilder {
        public static final int BASE_INFO_FIELD_NUMBER = 5;
        private static final ExerciseStateResponse DEFAULT_INSTANCE;
        public static final int HEADER_FIELD_NUMBER = 1;
        private static volatile Parser<ExerciseStateResponse> PARSER = null;
        public static final int RESULT_CODE_FIELD_NUMBER = 2;
        public static final int SPORT_FIELD_NUMBER = 4;
        public static final int STATE_FIELD_NUMBER = 3;
        private ScreenMirrorBaseSportInfo baseInfo_;
        private int bitField0_;
        private ScreenMirrorHeader header_;
        private int resultCode_;
        private ScreenMirrorSportInfo sport_;
        private int state_;

        public static final class Builder extends GeneratedMessageLite.Builder<ExerciseStateResponse, Builder> implements ExerciseStateResponseOrBuilder {
            public Builder clearBaseInfo() {
                copyOnWrite();
                ((ExerciseStateResponse) this.instance).clearBaseInfo();
                return this;
            }

            public Builder clearHeader() {
                copyOnWrite();
                ((ExerciseStateResponse) this.instance).clearHeader();
                return this;
            }

            public Builder clearResultCode() {
                copyOnWrite();
                ((ExerciseStateResponse) this.instance).clearResultCode();
                return this;
            }

            public Builder clearSport() {
                copyOnWrite();
                ((ExerciseStateResponse) this.instance).clearSport();
                return this;
            }

            public Builder clearState() {
                copyOnWrite();
                ((ExerciseStateResponse) this.instance).clearState();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
            public ScreenMirrorBaseSportInfo getBaseInfo() {
                return ((ExerciseStateResponse) this.instance).getBaseInfo();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
            public ScreenMirrorHeader getHeader() {
                return ((ExerciseStateResponse) this.instance).getHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
            public ScreenMirrorResultCode getResultCode() {
                return ((ExerciseStateResponse) this.instance).getResultCode();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
            public int getResultCodeValue() {
                return ((ExerciseStateResponse) this.instance).getResultCodeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
            public ScreenMirrorSportInfo getSport() {
                return ((ExerciseStateResponse) this.instance).getSport();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
            public ExerciseMCUState getState() {
                return ((ExerciseStateResponse) this.instance).getState();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
            public int getStateValue() {
                return ((ExerciseStateResponse) this.instance).getStateValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
            public boolean hasBaseInfo() {
                return ((ExerciseStateResponse) this.instance).hasBaseInfo();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
            public boolean hasHeader() {
                return ((ExerciseStateResponse) this.instance).hasHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
            public boolean hasSport() {
                return ((ExerciseStateResponse) this.instance).hasSport();
            }

            public Builder mergeBaseInfo(ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo) {
                copyOnWrite();
                ((ExerciseStateResponse) this.instance).mergeBaseInfo(screenMirrorBaseSportInfo);
                return this;
            }

            public Builder mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ExerciseStateResponse) this.instance).mergeHeader(screenMirrorHeader);
                return this;
            }

            public Builder mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ExerciseStateResponse) this.instance).mergeSport(screenMirrorSportInfo);
                return this;
            }

            public Builder setBaseInfo(ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo) {
                copyOnWrite();
                ((ExerciseStateResponse) this.instance).setBaseInfo(screenMirrorBaseSportInfo);
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ExerciseStateResponse) this.instance).setHeader(screenMirrorHeader);
                return this;
            }

            public Builder setResultCode(ScreenMirrorResultCode screenMirrorResultCode) {
                copyOnWrite();
                ((ExerciseStateResponse) this.instance).setResultCode(screenMirrorResultCode);
                return this;
            }

            public Builder setResultCodeValue(int i) {
                copyOnWrite();
                ((ExerciseStateResponse) this.instance).setResultCodeValue(i);
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ExerciseStateResponse) this.instance).setSport(screenMirrorSportInfo);
                return this;
            }

            public Builder setState(ExerciseMCUState exerciseMCUState) {
                copyOnWrite();
                ((ExerciseStateResponse) this.instance).setState(exerciseMCUState);
                return this;
            }

            public Builder setStateValue(int i) {
                copyOnWrite();
                ((ExerciseStateResponse) this.instance).setStateValue(i);
                return this;
            }

            private Builder() {
                super(ExerciseStateResponse.DEFAULT_INSTANCE);
            }

            public Builder setBaseInfo(ScreenMirrorBaseSportInfo.Builder builder) {
                copyOnWrite();
                ((ExerciseStateResponse) this.instance).setBaseInfo(builder.build());
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader.Builder builder) {
                copyOnWrite();
                ((ExerciseStateResponse) this.instance).setHeader(builder.build());
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo.Builder builder) {
                copyOnWrite();
                ((ExerciseStateResponse) this.instance).setSport(builder.build());
                return this;
            }
        }

        static {
            ExerciseStateResponse exerciseStateResponse = new ExerciseStateResponse();
            DEFAULT_INSTANCE = exerciseStateResponse;
            GeneratedMessageLite.registerDefaultInstance(ExerciseStateResponse.class, exerciseStateResponse);
        }

        private ExerciseStateResponse() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBaseInfo() {
            this.baseInfo_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResultCode() {
            this.resultCode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSport() {
            this.sport_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearState() {
            this.state_ = 0;
        }

        public static ExerciseStateResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeBaseInfo(ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo) {
            screenMirrorBaseSportInfo.getClass();
            ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo2 = this.baseInfo_;
            if (screenMirrorBaseSportInfo2 == null || screenMirrorBaseSportInfo2 == ScreenMirrorBaseSportInfo.getDefaultInstance()) {
                this.baseInfo_ = screenMirrorBaseSportInfo;
            } else {
                this.baseInfo_ = ScreenMirrorBaseSportInfo.newBuilder(this.baseInfo_).mergeFrom((ScreenMirrorBaseSportInfo.Builder) screenMirrorBaseSportInfo).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            ScreenMirrorHeader screenMirrorHeader2 = this.header_;
            if (screenMirrorHeader2 == null || screenMirrorHeader2 == ScreenMirrorHeader.getDefaultInstance()) {
                this.header_ = screenMirrorHeader;
            } else {
                this.header_ = ScreenMirrorHeader.newBuilder(this.header_).mergeFrom((ScreenMirrorHeader.Builder) screenMirrorHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            ScreenMirrorSportInfo screenMirrorSportInfo2 = this.sport_;
            if (screenMirrorSportInfo2 == null || screenMirrorSportInfo2 == ScreenMirrorSportInfo.getDefaultInstance()) {
                this.sport_ = screenMirrorSportInfo;
            } else {
                this.sport_ = ScreenMirrorSportInfo.newBuilder(this.sport_).mergeFrom((ScreenMirrorSportInfo.Builder) screenMirrorSportInfo).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ExerciseStateResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ExerciseStateResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseStateResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ExerciseStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ExerciseStateResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseInfo(ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo) {
            screenMirrorBaseSportInfo.getClass();
            this.baseInfo_ = screenMirrorBaseSportInfo;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            this.header_ = screenMirrorHeader;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResultCode(ScreenMirrorResultCode screenMirrorResultCode) {
            this.resultCode_ = screenMirrorResultCode.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResultCodeValue(int i) {
            this.resultCode_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            this.sport_ = screenMirrorSportInfo;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setState(ExerciseMCUState exerciseMCUState) {
            this.state_ = exerciseMCUState.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStateValue(int i) {
            this.state_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ExerciseStateResponse();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\f\u0004ဉ\u0001\u0005ဉ\u0002", new Object[]{"bitField0_", "header_", "resultCode_", "state_", "sport_", "baseInfo_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ExerciseStateResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ExerciseStateResponse.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
        public ScreenMirrorBaseSportInfo getBaseInfo() {
            ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo = this.baseInfo_;
            return screenMirrorBaseSportInfo == null ? ScreenMirrorBaseSportInfo.getDefaultInstance() : screenMirrorBaseSportInfo;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
        public ScreenMirrorHeader getHeader() {
            ScreenMirrorHeader screenMirrorHeader = this.header_;
            return screenMirrorHeader == null ? ScreenMirrorHeader.getDefaultInstance() : screenMirrorHeader;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
        public ScreenMirrorResultCode getResultCode() {
            ScreenMirrorResultCode screenMirrorResultCodeForNumber = ScreenMirrorResultCode.forNumber(this.resultCode_);
            return screenMirrorResultCodeForNumber == null ? ScreenMirrorResultCode.UNRECOGNIZED : screenMirrorResultCodeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
        public int getResultCodeValue() {
            return this.resultCode_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
        public ScreenMirrorSportInfo getSport() {
            ScreenMirrorSportInfo screenMirrorSportInfo = this.sport_;
            return screenMirrorSportInfo == null ? ScreenMirrorSportInfo.getDefaultInstance() : screenMirrorSportInfo;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
        public ExerciseMCUState getState() {
            ExerciseMCUState exerciseMCUStateForNumber = ExerciseMCUState.forNumber(this.state_);
            return exerciseMCUStateForNumber == null ? ExerciseMCUState.UNRECOGNIZED : exerciseMCUStateForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
        public int getStateValue() {
            return this.state_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
        public boolean hasBaseInfo() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStateResponseOrBuilder
        public boolean hasSport() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(ExerciseStateResponse exerciseStateResponse) {
            return DEFAULT_INSTANCE.createBuilder(exerciseStateResponse);
        }

        public static ExerciseStateResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseStateResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseStateResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ExerciseStateResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ExerciseStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ExerciseStateResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ExerciseStateResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ExerciseStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ExerciseStateResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ExerciseStateResponse parseFrom(InputStream inputStream) throws IOException {
            return (ExerciseStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseStateResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseStateResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ExerciseStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ExerciseStateResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ExerciseStateResponseOrBuilder extends MessageLiteOrBuilder {
        ScreenMirrorBaseSportInfo getBaseInfo();

        ScreenMirrorHeader getHeader();

        ScreenMirrorResultCode getResultCode();

        int getResultCodeValue();

        ScreenMirrorSportInfo getSport();

        ExerciseMCUState getState();

        int getStateValue();

        boolean hasBaseInfo();

        boolean hasHeader();

        boolean hasSport();
    }

    public static final class ExerciseStatsData extends GeneratedMessageLite<ExerciseStatsData, Builder> implements ExerciseStatsDataOrBuilder {
        public static final int CRC16_FIELD_NUMBER = 6;
        public static final int DATA_FIELD_NUMBER = 7;
        public static final int DATA_STATUS_FIELD_NUMBER = 8;
        private static final ExerciseStatsData DEFAULT_INSTANCE;
        public static final int HEADER_FIELD_NUMBER = 1;
        public static final int INDEX_FIELD_NUMBER = 4;
        public static final int LENGTH_FIELD_NUMBER = 5;
        private static volatile Parser<ExerciseStatsData> PARSER = null;
        public static final int SAVE_TYPE_FIELD_NUMBER = 9;
        public static final int SPORT_FIELD_NUMBER = 2;
        public static final int STAGE_FIELD_NUMBER = 3;
        private int bitField0_;
        private int crc16_;
        private int dataStatus_;
        private ByteString data_ = ByteString.EMPTY;
        private ScreenMirrorHeader header_;
        private int index_;
        private int length_;
        private int saveType_;
        private ScreenMirrorSportInfo sport_;
        private int stage_;

        public static final class Builder extends GeneratedMessageLite.Builder<ExerciseStatsData, Builder> implements ExerciseStatsDataOrBuilder {
            public Builder clearCrc16() {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).clearCrc16();
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).clearData();
                return this;
            }

            public Builder clearDataStatus() {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).clearDataStatus();
                return this;
            }

            public Builder clearHeader() {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).clearHeader();
                return this;
            }

            public Builder clearIndex() {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).clearIndex();
                return this;
            }

            public Builder clearLength() {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).clearLength();
                return this;
            }

            public Builder clearSaveType() {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).clearSaveType();
                return this;
            }

            public Builder clearSport() {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).clearSport();
                return this;
            }

            public Builder clearStage() {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).clearStage();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
            public int getCrc16() {
                return ((ExerciseStatsData) this.instance).getCrc16();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
            public ByteString getData() {
                return ((ExerciseStatsData) this.instance).getData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
            public ScreenMirrorResultDataStatus getDataStatus() {
                return ((ExerciseStatsData) this.instance).getDataStatus();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
            public int getDataStatusValue() {
                return ((ExerciseStatsData) this.instance).getDataStatusValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
            public ScreenMirrorHeader getHeader() {
                return ((ExerciseStatsData) this.instance).getHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
            public int getIndex() {
                return ((ExerciseStatsData) this.instance).getIndex();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
            public int getLength() {
                return ((ExerciseStatsData) this.instance).getLength();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
            public ExerciseSaveType getSaveType() {
                return ((ExerciseStatsData) this.instance).getSaveType();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
            public int getSaveTypeValue() {
                return ((ExerciseStatsData) this.instance).getSaveTypeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
            public ScreenMirrorSportInfo getSport() {
                return ((ExerciseStatsData) this.instance).getSport();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
            public ScreenMirrorResultStage getStage() {
                return ((ExerciseStatsData) this.instance).getStage();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
            public int getStageValue() {
                return ((ExerciseStatsData) this.instance).getStageValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
            public boolean hasHeader() {
                return ((ExerciseStatsData) this.instance).hasHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
            public boolean hasSport() {
                return ((ExerciseStatsData) this.instance).hasSport();
            }

            public Builder mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).mergeHeader(screenMirrorHeader);
                return this;
            }

            public Builder mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).mergeSport(screenMirrorSportInfo);
                return this;
            }

            public Builder setCrc16(int i) {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).setCrc16(i);
                return this;
            }

            public Builder setData(ByteString byteString) {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).setData(byteString);
                return this;
            }

            public Builder setDataStatus(ScreenMirrorResultDataStatus screenMirrorResultDataStatus) {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).setDataStatus(screenMirrorResultDataStatus);
                return this;
            }

            public Builder setDataStatusValue(int i) {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).setDataStatusValue(i);
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).setHeader(screenMirrorHeader);
                return this;
            }

            public Builder setIndex(int i) {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).setIndex(i);
                return this;
            }

            public Builder setLength(int i) {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).setLength(i);
                return this;
            }

            public Builder setSaveType(ExerciseSaveType exerciseSaveType) {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).setSaveType(exerciseSaveType);
                return this;
            }

            public Builder setSaveTypeValue(int i) {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).setSaveTypeValue(i);
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).setSport(screenMirrorSportInfo);
                return this;
            }

            public Builder setStage(ScreenMirrorResultStage screenMirrorResultStage) {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).setStage(screenMirrorResultStage);
                return this;
            }

            public Builder setStageValue(int i) {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).setStageValue(i);
                return this;
            }

            private Builder() {
                super(ExerciseStatsData.DEFAULT_INSTANCE);
            }

            public Builder setHeader(ScreenMirrorHeader.Builder builder) {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).setHeader(builder.build());
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo.Builder builder) {
                copyOnWrite();
                ((ExerciseStatsData) this.instance).setSport(builder.build());
                return this;
            }
        }

        static {
            ExerciseStatsData exerciseStatsData = new ExerciseStatsData();
            DEFAULT_INSTANCE = exerciseStatsData;
            GeneratedMessageLite.registerDefaultInstance(ExerciseStatsData.class, exerciseStatsData);
        }

        private ExerciseStatsData() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCrc16() {
            this.crc16_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = getDefaultInstance().getData();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDataStatus() {
            this.dataStatus_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIndex() {
            this.index_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLength() {
            this.length_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSaveType() {
            this.saveType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSport() {
            this.sport_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStage() {
            this.stage_ = 0;
        }

        public static ExerciseStatsData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            ScreenMirrorHeader screenMirrorHeader2 = this.header_;
            if (screenMirrorHeader2 == null || screenMirrorHeader2 == ScreenMirrorHeader.getDefaultInstance()) {
                this.header_ = screenMirrorHeader;
            } else {
                this.header_ = ScreenMirrorHeader.newBuilder(this.header_).mergeFrom((ScreenMirrorHeader.Builder) screenMirrorHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            ScreenMirrorSportInfo screenMirrorSportInfo2 = this.sport_;
            if (screenMirrorSportInfo2 == null || screenMirrorSportInfo2 == ScreenMirrorSportInfo.getDefaultInstance()) {
                this.sport_ = screenMirrorSportInfo;
            } else {
                this.sport_ = ScreenMirrorSportInfo.newBuilder(this.sport_).mergeFrom((ScreenMirrorSportInfo.Builder) screenMirrorSportInfo).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ExerciseStatsData parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ExerciseStatsData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseStatsData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ExerciseStatsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ExerciseStatsData> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCrc16(int i) {
            this.crc16_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(ByteString byteString) {
            byteString.getClass();
            this.data_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDataStatus(ScreenMirrorResultDataStatus screenMirrorResultDataStatus) {
            this.dataStatus_ = screenMirrorResultDataStatus.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDataStatusValue(int i) {
            this.dataStatus_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            this.header_ = screenMirrorHeader;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIndex(int i) {
            this.index_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLength(int i) {
            this.length_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSaveType(ExerciseSaveType exerciseSaveType) {
            this.saveType_ = exerciseSaveType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSaveTypeValue(int i) {
            this.saveType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            this.sport_ = screenMirrorSportInfo;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStage(ScreenMirrorResultStage screenMirrorResultStage) {
            this.stage_ = screenMirrorResultStage.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStageValue(int i) {
            this.stage_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ExerciseStatsData();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\f\u0004\u000b\u0005\u000b\u0006\u000b\u0007\n\b\f\t\f", new Object[]{"bitField0_", "header_", "sport_", "stage_", TableInfo.Index.DEFAULT_PREFIX, "length_", "crc16_", "data_", "dataStatus_", "saveType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ExerciseStatsData> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ExerciseStatsData.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
        public int getCrc16() {
            return this.crc16_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
        public ByteString getData() {
            return this.data_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
        public ScreenMirrorResultDataStatus getDataStatus() {
            ScreenMirrorResultDataStatus screenMirrorResultDataStatusForNumber = ScreenMirrorResultDataStatus.forNumber(this.dataStatus_);
            return screenMirrorResultDataStatusForNumber == null ? ScreenMirrorResultDataStatus.UNRECOGNIZED : screenMirrorResultDataStatusForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
        public int getDataStatusValue() {
            return this.dataStatus_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
        public ScreenMirrorHeader getHeader() {
            ScreenMirrorHeader screenMirrorHeader = this.header_;
            return screenMirrorHeader == null ? ScreenMirrorHeader.getDefaultInstance() : screenMirrorHeader;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
        public int getIndex() {
            return this.index_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
        public int getLength() {
            return this.length_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
        public ExerciseSaveType getSaveType() {
            ExerciseSaveType exerciseSaveTypeForNumber = ExerciseSaveType.forNumber(this.saveType_);
            return exerciseSaveTypeForNumber == null ? ExerciseSaveType.UNRECOGNIZED : exerciseSaveTypeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
        public int getSaveTypeValue() {
            return this.saveType_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
        public ScreenMirrorSportInfo getSport() {
            ScreenMirrorSportInfo screenMirrorSportInfo = this.sport_;
            return screenMirrorSportInfo == null ? ScreenMirrorSportInfo.getDefaultInstance() : screenMirrorSportInfo;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
        public ScreenMirrorResultStage getStage() {
            ScreenMirrorResultStage screenMirrorResultStageForNumber = ScreenMirrorResultStage.forNumber(this.stage_);
            return screenMirrorResultStageForNumber == null ? ScreenMirrorResultStage.UNRECOGNIZED : screenMirrorResultStageForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
        public int getStageValue() {
            return this.stage_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataOrBuilder
        public boolean hasSport() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(ExerciseStatsData exerciseStatsData) {
            return DEFAULT_INSTANCE.createBuilder(exerciseStatsData);
        }

        public static ExerciseStatsData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseStatsData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseStatsData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseStatsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ExerciseStatsData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ExerciseStatsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ExerciseStatsData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseStatsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ExerciseStatsData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ExerciseStatsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ExerciseStatsData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseStatsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ExerciseStatsData parseFrom(InputStream inputStream) throws IOException {
            return (ExerciseStatsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseStatsData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseStatsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseStatsData parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ExerciseStatsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ExerciseStatsData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseStatsData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ExerciseStatsDataOrBuilder extends MessageLiteOrBuilder {
        int getCrc16();

        ByteString getData();

        ScreenMirrorResultDataStatus getDataStatus();

        int getDataStatusValue();

        ScreenMirrorHeader getHeader();

        int getIndex();

        int getLength();

        ExerciseSaveType getSaveType();

        int getSaveTypeValue();

        ScreenMirrorSportInfo getSport();

        ScreenMirrorResultStage getStage();

        int getStageValue();

        boolean hasHeader();

        boolean hasSport();
    }

    public static final class ExerciseStatsDataResponse extends GeneratedMessageLite<ExerciseStatsDataResponse, Builder> implements ExerciseStatsDataResponseOrBuilder {
        public static final int CORRECT_INDEX_FIELD_NUMBER = 4;
        private static final ExerciseStatsDataResponse DEFAULT_INSTANCE;
        public static final int HEADER_FIELD_NUMBER = 1;
        private static volatile Parser<ExerciseStatsDataResponse> PARSER = null;
        public static final int RESULT_CODE_FIELD_NUMBER = 2;
        public static final int STATE_FIELD_NUMBER = 3;
        private int bitField0_;
        private int correctIndex_;
        private ScreenMirrorHeader header_;
        private int resultCode_;
        private int state_;

        public static final class Builder extends GeneratedMessageLite.Builder<ExerciseStatsDataResponse, Builder> implements ExerciseStatsDataResponseOrBuilder {
            public Builder clearCorrectIndex() {
                copyOnWrite();
                ((ExerciseStatsDataResponse) this.instance).clearCorrectIndex();
                return this;
            }

            public Builder clearHeader() {
                copyOnWrite();
                ((ExerciseStatsDataResponse) this.instance).clearHeader();
                return this;
            }

            public Builder clearResultCode() {
                copyOnWrite();
                ((ExerciseStatsDataResponse) this.instance).clearResultCode();
                return this;
            }

            public Builder clearState() {
                copyOnWrite();
                ((ExerciseStatsDataResponse) this.instance).clearState();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataResponseOrBuilder
            public int getCorrectIndex() {
                return ((ExerciseStatsDataResponse) this.instance).getCorrectIndex();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataResponseOrBuilder
            public ScreenMirrorHeader getHeader() {
                return ((ExerciseStatsDataResponse) this.instance).getHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataResponseOrBuilder
            public ScreenMirrorResultCode getResultCode() {
                return ((ExerciseStatsDataResponse) this.instance).getResultCode();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataResponseOrBuilder
            public int getResultCodeValue() {
                return ((ExerciseStatsDataResponse) this.instance).getResultCodeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataResponseOrBuilder
            public ScreenMirrorReceiveState getState() {
                return ((ExerciseStatsDataResponse) this.instance).getState();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataResponseOrBuilder
            public int getStateValue() {
                return ((ExerciseStatsDataResponse) this.instance).getStateValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataResponseOrBuilder
            public boolean hasHeader() {
                return ((ExerciseStatsDataResponse) this.instance).hasHeader();
            }

            public Builder mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ExerciseStatsDataResponse) this.instance).mergeHeader(screenMirrorHeader);
                return this;
            }

            public Builder setCorrectIndex(int i) {
                copyOnWrite();
                ((ExerciseStatsDataResponse) this.instance).setCorrectIndex(i);
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ExerciseStatsDataResponse) this.instance).setHeader(screenMirrorHeader);
                return this;
            }

            public Builder setResultCode(ScreenMirrorResultCode screenMirrorResultCode) {
                copyOnWrite();
                ((ExerciseStatsDataResponse) this.instance).setResultCode(screenMirrorResultCode);
                return this;
            }

            public Builder setResultCodeValue(int i) {
                copyOnWrite();
                ((ExerciseStatsDataResponse) this.instance).setResultCodeValue(i);
                return this;
            }

            public Builder setState(ScreenMirrorReceiveState screenMirrorReceiveState) {
                copyOnWrite();
                ((ExerciseStatsDataResponse) this.instance).setState(screenMirrorReceiveState);
                return this;
            }

            public Builder setStateValue(int i) {
                copyOnWrite();
                ((ExerciseStatsDataResponse) this.instance).setStateValue(i);
                return this;
            }

            private Builder() {
                super(ExerciseStatsDataResponse.DEFAULT_INSTANCE);
            }

            public Builder setHeader(ScreenMirrorHeader.Builder builder) {
                copyOnWrite();
                ((ExerciseStatsDataResponse) this.instance).setHeader(builder.build());
                return this;
            }
        }

        static {
            ExerciseStatsDataResponse exerciseStatsDataResponse = new ExerciseStatsDataResponse();
            DEFAULT_INSTANCE = exerciseStatsDataResponse;
            GeneratedMessageLite.registerDefaultInstance(ExerciseStatsDataResponse.class, exerciseStatsDataResponse);
        }

        private ExerciseStatsDataResponse() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCorrectIndex() {
            this.correctIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResultCode() {
            this.resultCode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearState() {
            this.state_ = 0;
        }

        public static ExerciseStatsDataResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            ScreenMirrorHeader screenMirrorHeader2 = this.header_;
            if (screenMirrorHeader2 == null || screenMirrorHeader2 == ScreenMirrorHeader.getDefaultInstance()) {
                this.header_ = screenMirrorHeader;
            } else {
                this.header_ = ScreenMirrorHeader.newBuilder(this.header_).mergeFrom((ScreenMirrorHeader.Builder) screenMirrorHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ExerciseStatsDataResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ExerciseStatsDataResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseStatsDataResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ExerciseStatsDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ExerciseStatsDataResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCorrectIndex(int i) {
            this.correctIndex_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            this.header_ = screenMirrorHeader;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResultCode(ScreenMirrorResultCode screenMirrorResultCode) {
            this.resultCode_ = screenMirrorResultCode.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResultCodeValue(int i) {
            this.resultCode_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setState(ScreenMirrorReceiveState screenMirrorReceiveState) {
            this.state_ = screenMirrorReceiveState.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStateValue(int i) {
            this.state_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ExerciseStatsDataResponse();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\f\u0004\u000b", new Object[]{"bitField0_", "header_", "resultCode_", "state_", "correctIndex_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ExerciseStatsDataResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ExerciseStatsDataResponse.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataResponseOrBuilder
        public int getCorrectIndex() {
            return this.correctIndex_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataResponseOrBuilder
        public ScreenMirrorHeader getHeader() {
            ScreenMirrorHeader screenMirrorHeader = this.header_;
            return screenMirrorHeader == null ? ScreenMirrorHeader.getDefaultInstance() : screenMirrorHeader;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataResponseOrBuilder
        public ScreenMirrorResultCode getResultCode() {
            ScreenMirrorResultCode screenMirrorResultCodeForNumber = ScreenMirrorResultCode.forNumber(this.resultCode_);
            return screenMirrorResultCodeForNumber == null ? ScreenMirrorResultCode.UNRECOGNIZED : screenMirrorResultCodeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataResponseOrBuilder
        public int getResultCodeValue() {
            return this.resultCode_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataResponseOrBuilder
        public ScreenMirrorReceiveState getState() {
            ScreenMirrorReceiveState screenMirrorReceiveStateForNumber = ScreenMirrorReceiveState.forNumber(this.state_);
            return screenMirrorReceiveStateForNumber == null ? ScreenMirrorReceiveState.UNRECOGNIZED : screenMirrorReceiveStateForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataResponseOrBuilder
        public int getStateValue() {
            return this.state_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ExerciseStatsDataResponseOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(ExerciseStatsDataResponse exerciseStatsDataResponse) {
            return DEFAULT_INSTANCE.createBuilder(exerciseStatsDataResponse);
        }

        public static ExerciseStatsDataResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseStatsDataResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseStatsDataResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseStatsDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ExerciseStatsDataResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ExerciseStatsDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ExerciseStatsDataResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseStatsDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ExerciseStatsDataResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ExerciseStatsDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ExerciseStatsDataResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExerciseStatsDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ExerciseStatsDataResponse parseFrom(InputStream inputStream) throws IOException {
            return (ExerciseStatsDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExerciseStatsDataResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseStatsDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExerciseStatsDataResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ExerciseStatsDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ExerciseStatsDataResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExerciseStatsDataResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ExerciseStatsDataResponseOrBuilder extends MessageLiteOrBuilder {
        int getCorrectIndex();

        ScreenMirrorHeader getHeader();

        ScreenMirrorResultCode getResultCode();

        int getResultCodeValue();

        ScreenMirrorReceiveState getState();

        int getStateValue();

        boolean hasHeader();
    }

    public static final class GoalConfig extends GeneratedMessageLite<GoalConfig, Builder> implements GoalConfigOrBuilder {
        private static final GoalConfig DEFAULT_INSTANCE;
        public static final int EXERCISE_GOALS_FIELD_NUMBER = 1;
        private static volatile Parser<GoalConfig> PARSER;
        private Internal.ProtobufList<ExerciseGoal> exerciseGoals_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<GoalConfig, Builder> implements GoalConfigOrBuilder {
            public Builder addAllExerciseGoals(Iterable<? extends ExerciseGoal> iterable) {
                copyOnWrite();
                ((GoalConfig) this.instance).addAllExerciseGoals(iterable);
                return this;
            }

            public Builder addExerciseGoals(ExerciseGoal exerciseGoal) {
                copyOnWrite();
                ((GoalConfig) this.instance).addExerciseGoals(exerciseGoal);
                return this;
            }

            public Builder clearExerciseGoals() {
                copyOnWrite();
                ((GoalConfig) this.instance).clearExerciseGoals();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.GoalConfigOrBuilder
            public ExerciseGoal getExerciseGoals(int i) {
                return ((GoalConfig) this.instance).getExerciseGoals(i);
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.GoalConfigOrBuilder
            public int getExerciseGoalsCount() {
                return ((GoalConfig) this.instance).getExerciseGoalsCount();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.GoalConfigOrBuilder
            public List<ExerciseGoal> getExerciseGoalsList() {
                return Collections.unmodifiableList(((GoalConfig) this.instance).getExerciseGoalsList());
            }

            public Builder removeExerciseGoals(int i) {
                copyOnWrite();
                ((GoalConfig) this.instance).removeExerciseGoals(i);
                return this;
            }

            public Builder setExerciseGoals(int i, ExerciseGoal exerciseGoal) {
                copyOnWrite();
                ((GoalConfig) this.instance).setExerciseGoals(i, exerciseGoal);
                return this;
            }

            private Builder() {
                super(GoalConfig.DEFAULT_INSTANCE);
            }

            public Builder addExerciseGoals(int i, ExerciseGoal exerciseGoal) {
                copyOnWrite();
                ((GoalConfig) this.instance).addExerciseGoals(i, exerciseGoal);
                return this;
            }

            public Builder setExerciseGoals(int i, ExerciseGoal.Builder builder) {
                copyOnWrite();
                ((GoalConfig) this.instance).setExerciseGoals(i, builder.build());
                return this;
            }

            public Builder addExerciseGoals(ExerciseGoal.Builder builder) {
                copyOnWrite();
                ((GoalConfig) this.instance).addExerciseGoals(builder.build());
                return this;
            }

            public Builder addExerciseGoals(int i, ExerciseGoal.Builder builder) {
                copyOnWrite();
                ((GoalConfig) this.instance).addExerciseGoals(i, builder.build());
                return this;
            }
        }

        static {
            GoalConfig goalConfig = new GoalConfig();
            DEFAULT_INSTANCE = goalConfig;
            GeneratedMessageLite.registerDefaultInstance(GoalConfig.class, goalConfig);
        }

        private GoalConfig() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllExerciseGoals(Iterable<? extends ExerciseGoal> iterable) {
            ensureExerciseGoalsIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.exerciseGoals_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addExerciseGoals(ExerciseGoal exerciseGoal) {
            exerciseGoal.getClass();
            ensureExerciseGoalsIsMutable();
            this.exerciseGoals_.add(exerciseGoal);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExerciseGoals() {
            this.exerciseGoals_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureExerciseGoalsIsMutable() {
            Internal.ProtobufList<ExerciseGoal> protobufList = this.exerciseGoals_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.exerciseGoals_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static GoalConfig getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static GoalConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GoalConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GoalConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GoalConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<GoalConfig> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeExerciseGoals(int i) {
            ensureExerciseGoalsIsMutable();
            this.exerciseGoals_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExerciseGoals(int i, ExerciseGoal exerciseGoal) {
            exerciseGoal.getClass();
            ensureExerciseGoalsIsMutable();
            this.exerciseGoals_.set(i, exerciseGoal);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new GoalConfig();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"exerciseGoals_", ExerciseGoal.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GoalConfig> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (GoalConfig.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.GoalConfigOrBuilder
        public ExerciseGoal getExerciseGoals(int i) {
            return this.exerciseGoals_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.GoalConfigOrBuilder
        public int getExerciseGoalsCount() {
            return this.exerciseGoals_.size();
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.GoalConfigOrBuilder
        public List<ExerciseGoal> getExerciseGoalsList() {
            return this.exerciseGoals_;
        }

        public ExerciseGoalOrBuilder getExerciseGoalsOrBuilder(int i) {
            return this.exerciseGoals_.get(i);
        }

        public List<? extends ExerciseGoalOrBuilder> getExerciseGoalsOrBuilderList() {
            return this.exerciseGoals_;
        }

        public static Builder newBuilder(GoalConfig goalConfig) {
            return DEFAULT_INSTANCE.createBuilder(goalConfig);
        }

        public static GoalConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GoalConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GoalConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GoalConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static GoalConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GoalConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addExerciseGoals(int i, ExerciseGoal exerciseGoal) {
            exerciseGoal.getClass();
            ensureExerciseGoalsIsMutable();
            this.exerciseGoals_.add(i, exerciseGoal);
        }

        public static GoalConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GoalConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static GoalConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GoalConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static GoalConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GoalConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static GoalConfig parseFrom(InputStream inputStream) throws IOException {
            return (GoalConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GoalConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GoalConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GoalConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (GoalConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static GoalConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GoalConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface GoalConfigOrBuilder extends MessageLiteOrBuilder {
        ExerciseGoal getExerciseGoals(int i);

        int getExerciseGoalsCount();

        List<ExerciseGoal> getExerciseGoalsList();
    }

    public enum OPPO_SPORT_TYPE implements Internal.EnumLite {
        TYPE_NULL(0),
        WALK(1),
        RUN(2),
        RIDE(3),
        CLIMB_STAIRS(5),
        SWIM(7),
        GOLF(8),
        FITNESS(9),
        INDOOR_RUN(10),
        INDOOR_AND_OUTDOOR_RUN(11),
        YOGA(12),
        OUTDOOR_PHYSICAL_RUN(13),
        INDOOR_PHYSICAL_RUN(14),
        OUTDOOR_5KM_RELAX_RUN(15),
        INDOOR_5KM_RELAX_RUN(16),
        OUTDOOR_FAT_REDUCE_RUN(17),
        INDOOR_FAT_REDUCE_RUN(18),
        INDOOR_WALKING(19),
        FIVE_MINUTE_FITNESS(20),
        TREADMILL(21),
        MARATHON(22),
        EIGHTEEN_FITNESS(23),
        BADMINTON(31),
        ELLIPTICAL_MACHINE(32),
        ROWING_MACHINE(33),
        INDOOR_CYCLING(34),
        FREE_SPORTS(35),
        MOUNTAIN_CLIMBING(36),
        CROSS_COUNTRY(37),
        GAME_MODE(38),
        ESPORTS_GAME_MODE(39),
        PHYSICAL_TYPE_SQUAT(40),
        PHYSICAL_TYPE_SIT_UPS(41),
        NEW_PHYSICAL_EXERCISE(42),
        PHYSICAL_TYPE_BOBBY_JUMPED(43),
        PHYSICAL_TYPE_STRADDLE(44),
        PHYSICAL_TYPE_TURN_JUMPING(45),
        PHYSICAL_TYPE_LIFT_LEG(46),
        PHYSICAL_TYPE_JUMP_LEFT_RIGHT(47),
        PHYSICAL_TYPE_ROPE_SKIPPING(48),
        PHYSICAL_TYPE_LOWER_WAIST_WIDTH(49),
        PHYSICAL_TYPE_TREE_BREAK(50),
        PHYSICAL_TYPE_KNEELING_PUSH_UPS(51),
        PHYSICAL_TYPE_PLANK(52),
        AUTO_DETECT_RUN(53),
        AUTO_DETECT_WALK(54),
        PHYSICAL_EXERCISE(55),
        YOGA_EXERCISE(56),
        CALIBRATION_WALK(57),
        CALIBRATION_RUN(58),
        NEW_SKIPPING(59),
        FAST_FITNESS_TEST(127),
        POWER_TRAINING(201),
        BACK_EXTENSION(202),
        HORIZONTAL_BAR(203),
        MOUNTAIN_CLIMBING_MACHINE(204),
        BELLY_EXERCISE(205),
        CORE_EXERCISE(206),
        FENCING(207),
        SHOULDER_TRAINING(208),
        BODYBUILDING_EXERCISE(209),
        NECK_TRAINING(210),
        STRENGTH_TRAINING(211),
        TRAINING_OF_FACE(212),
        SENSITIVITY_TRAINING(213),
        FIT_BALL_TRAINING(214),
        BOXING(215),
        JUDO(216),
        FLEXIBILITY_TRAINING(217),
        UPPER_LIMB_TRAINING(218),
        SHOOTING(219),
        ARCHERY(220),
        PARALLEL_BARS(221),
        STEP_TRAINING_MACHINE(222),
        TAEKWONDO(223),
        SUPREME_POLE(224),
        GYMNASTICS(225),
        HIP_TRAINING(226),
        WUSHU(WUSHU_VALUE),
        LOWER_LIMB_TRAINING(LOWER_LIMB_TRAINING_VALUE),
        CHEST_TRAINING(CHEST_TRAINING_VALUE),
        THE_WAIST_TRAINING(230),
        STRENGTH_TRAINING_PRO(STRENGTH_TRAINING_PRO_VALUE),
        STAIR_CLIMBER(STAIR_CLIMBER_VALUE),
        TREADMILL_CLIMB(TREADMILL_CLIMB_VALUE),
        ANUSARA(301),
        ASHTANGA_YOGA(302),
        IYENGAR_YOGA(303),
        FLIGHT_YOGA(304),
        HATHA_YOGA(305),
        AERIAL_YOGA(306),
        PHYSIASTRICS_YOGA(307),
        FLOW_YOGA(308),
        MEDITATION(309),
        VIPASSANA_YOGA(310),
        PILATES(311),
        YIN_YOGA(312),
        PREGNANCY_YOGA(313),
        BALLET(401),
        DISCO(402),
        BELLY_DANCE(403),
        SQUARE_DANCING(404),
        WALTZ(405),
        STREET_DANCE(406),
        JAZZINESS(407),
        LATIN_DANCE(408),
        TANGO(409),
        TAP_DANCE(410),
        BUNGEE_JUMPING(501),
        SLIDING_PLATE(502),
        ROLLER_SKATING(503),
        ROCK_CLIMBING(504),
        PARKOUR(505),
        PEDESTRIANISM(506),
        CRICKET(601),
        BASEBALL(602),
        RUGBY(603),
        BASKETBALL(604),
        SOFTBALL(605),
        GATEBALL(606),
        VOLLEYBALL(607),
        TABLE_TENNIS(608),
        HOCKEY(609),
        TENNIS(610),
        FOOTBALL(611),
        PICKLEBALL(612),
        CURLING(701),
        ICE_HOCKEY(702),
        BIATHLON(BIATHLON_VALUE),
        SKATING(704),
        SKIING(705),
        BOBSLEIGH(706),
        SLEIGH(707),
        SURFING(SURFING_VALUE),
        SAILBOAT(SAILBOAT_VALUE),
        MOTORBOAT(MOTORBOAT_VALUE),
        CANOE_AND_KAYAK(CANOE_AND_KAYAK_VALUE),
        DRIFTING(DRIFTING_VALUE),
        ROWING(ROWING_VALUE),
        WATER_POLO(WATER_POLO_VALUE),
        DIVING(DIVING_VALUE),
        OPEN_WATER_SWIMMING(OPEN_WATER_SWIMMING_VALUE),
        TUG_OF_WAR(901),
        FLY_A_KITE(902),
        DARTS(903),
        FRISBEE(904),
        WALK_THE_DOG(905),
        HORSE_RIDING(906),
        SHUTTLECOCK_KICKING(SHUTTLECOCK_KICKING_VALUE),
        ROPE_SKIPPING(908),
        PLAYGROUND_RUN(PLAYGROUND_RUN_VALUE),
        CUSTOMIZE_OUTDOOR_ACT(1001),
        CUSTOMIZE_INDOOR_ACT(1002),
        CUSTOMIZE_WATER_ACT(1003),
        AI_SPORT_SUGGEST(1500),
        UNRECOGNIZED(-1);

        public static final int AERIAL_YOGA_VALUE = 306;
        public static final int AI_SPORT_SUGGEST_VALUE = 1500;
        public static final int ANUSARA_VALUE = 301;
        public static final int ARCHERY_VALUE = 220;
        public static final int ASHTANGA_YOGA_VALUE = 302;
        public static final int AUTO_DETECT_RUN_VALUE = 53;
        public static final int AUTO_DETECT_WALK_VALUE = 54;
        public static final int BACK_EXTENSION_VALUE = 202;
        public static final int BADMINTON_VALUE = 31;
        public static final int BALLET_VALUE = 401;
        public static final int BASEBALL_VALUE = 602;
        public static final int BASKETBALL_VALUE = 604;
        public static final int BELLY_DANCE_VALUE = 403;
        public static final int BELLY_EXERCISE_VALUE = 205;
        public static final int BIATHLON_VALUE = 703;
        public static final int BOBSLEIGH_VALUE = 706;
        public static final int BODYBUILDING_EXERCISE_VALUE = 209;
        public static final int BOXING_VALUE = 215;
        public static final int BUNGEE_JUMPING_VALUE = 501;
        public static final int CALIBRATION_RUN_VALUE = 58;
        public static final int CALIBRATION_WALK_VALUE = 57;
        public static final int CANOE_AND_KAYAK_VALUE = 804;
        public static final int CHEST_TRAINING_VALUE = 229;
        public static final int CLIMB_STAIRS_VALUE = 5;
        public static final int CORE_EXERCISE_VALUE = 206;
        public static final int CRICKET_VALUE = 601;
        public static final int CROSS_COUNTRY_VALUE = 37;
        public static final int CURLING_VALUE = 701;
        public static final int CUSTOMIZE_INDOOR_ACT_VALUE = 1002;
        public static final int CUSTOMIZE_OUTDOOR_ACT_VALUE = 1001;
        public static final int CUSTOMIZE_WATER_ACT_VALUE = 1003;
        public static final int DARTS_VALUE = 903;
        public static final int DISCO_VALUE = 402;
        public static final int DIVING_VALUE = 808;
        public static final int DRIFTING_VALUE = 805;
        public static final int EIGHTEEN_FITNESS_VALUE = 23;
        public static final int ELLIPTICAL_MACHINE_VALUE = 32;
        public static final int ESPORTS_GAME_MODE_VALUE = 39;
        public static final int FAST_FITNESS_TEST_VALUE = 127;
        public static final int FENCING_VALUE = 207;
        public static final int FITNESS_VALUE = 9;
        public static final int FIT_BALL_TRAINING_VALUE = 214;
        public static final int FIVE_MINUTE_FITNESS_VALUE = 20;
        public static final int FLEXIBILITY_TRAINING_VALUE = 217;
        public static final int FLIGHT_YOGA_VALUE = 304;
        public static final int FLOW_YOGA_VALUE = 308;
        public static final int FLY_A_KITE_VALUE = 902;
        public static final int FOOTBALL_VALUE = 611;
        public static final int FREE_SPORTS_VALUE = 35;
        public static final int FRISBEE_VALUE = 904;
        public static final int GAME_MODE_VALUE = 38;
        public static final int GATEBALL_VALUE = 606;
        public static final int GOLF_VALUE = 8;
        public static final int GYMNASTICS_VALUE = 225;
        public static final int HATHA_YOGA_VALUE = 305;
        public static final int HIP_TRAINING_VALUE = 226;
        public static final int HOCKEY_VALUE = 609;
        public static final int HORIZONTAL_BAR_VALUE = 203;
        public static final int HORSE_RIDING_VALUE = 906;
        public static final int ICE_HOCKEY_VALUE = 702;
        public static final int INDOOR_5KM_RELAX_RUN_VALUE = 16;
        public static final int INDOOR_AND_OUTDOOR_RUN_VALUE = 11;
        public static final int INDOOR_CYCLING_VALUE = 34;
        public static final int INDOOR_FAT_REDUCE_RUN_VALUE = 18;
        public static final int INDOOR_PHYSICAL_RUN_VALUE = 14;
        public static final int INDOOR_RUN_VALUE = 10;
        public static final int INDOOR_WALKING_VALUE = 19;
        public static final int IYENGAR_YOGA_VALUE = 303;
        public static final int JAZZINESS_VALUE = 407;
        public static final int JUDO_VALUE = 216;
        public static final int LATIN_DANCE_VALUE = 408;
        public static final int LOWER_LIMB_TRAINING_VALUE = 228;
        public static final int MARATHON_VALUE = 22;
        public static final int MEDITATION_VALUE = 309;
        public static final int MOTORBOAT_VALUE = 803;
        public static final int MOUNTAIN_CLIMBING_MACHINE_VALUE = 204;
        public static final int MOUNTAIN_CLIMBING_VALUE = 36;
        public static final int NECK_TRAINING_VALUE = 210;
        public static final int NEW_PHYSICAL_EXERCISE_VALUE = 42;
        public static final int NEW_SKIPPING_VALUE = 59;
        public static final int OPEN_WATER_SWIMMING_VALUE = 809;
        public static final int OUTDOOR_5KM_RELAX_RUN_VALUE = 15;
        public static final int OUTDOOR_FAT_REDUCE_RUN_VALUE = 17;
        public static final int OUTDOOR_PHYSICAL_RUN_VALUE = 13;
        public static final int PARALLEL_BARS_VALUE = 221;
        public static final int PARKOUR_VALUE = 505;
        public static final int PEDESTRIANISM_VALUE = 506;
        public static final int PHYSIASTRICS_YOGA_VALUE = 307;
        public static final int PHYSICAL_EXERCISE_VALUE = 55;
        public static final int PHYSICAL_TYPE_BOBBY_JUMPED_VALUE = 43;
        public static final int PHYSICAL_TYPE_JUMP_LEFT_RIGHT_VALUE = 47;
        public static final int PHYSICAL_TYPE_KNEELING_PUSH_UPS_VALUE = 51;
        public static final int PHYSICAL_TYPE_LIFT_LEG_VALUE = 46;
        public static final int PHYSICAL_TYPE_LOWER_WAIST_WIDTH_VALUE = 49;
        public static final int PHYSICAL_TYPE_PLANK_VALUE = 52;
        public static final int PHYSICAL_TYPE_ROPE_SKIPPING_VALUE = 48;
        public static final int PHYSICAL_TYPE_SIT_UPS_VALUE = 41;
        public static final int PHYSICAL_TYPE_SQUAT_VALUE = 40;
        public static final int PHYSICAL_TYPE_STRADDLE_VALUE = 44;
        public static final int PHYSICAL_TYPE_TREE_BREAK_VALUE = 50;
        public static final int PHYSICAL_TYPE_TURN_JUMPING_VALUE = 45;
        public static final int PICKLEBALL_VALUE = 612;
        public static final int PILATES_VALUE = 311;
        public static final int PLAYGROUND_RUN_VALUE = 909;
        public static final int POWER_TRAINING_VALUE = 201;
        public static final int PREGNANCY_YOGA_VALUE = 313;
        public static final int RIDE_VALUE = 3;
        public static final int ROCK_CLIMBING_VALUE = 504;
        public static final int ROLLER_SKATING_VALUE = 503;
        public static final int ROPE_SKIPPING_VALUE = 908;
        public static final int ROWING_MACHINE_VALUE = 33;
        public static final int ROWING_VALUE = 806;
        public static final int RUGBY_VALUE = 603;
        public static final int RUN_VALUE = 2;
        public static final int SAILBOAT_VALUE = 802;
        public static final int SENSITIVITY_TRAINING_VALUE = 213;
        public static final int SHOOTING_VALUE = 219;
        public static final int SHOULDER_TRAINING_VALUE = 208;
        public static final int SHUTTLECOCK_KICKING_VALUE = 907;
        public static final int SKATING_VALUE = 704;
        public static final int SKIING_VALUE = 705;
        public static final int SLEIGH_VALUE = 707;
        public static final int SLIDING_PLATE_VALUE = 502;
        public static final int SOFTBALL_VALUE = 605;
        public static final int SQUARE_DANCING_VALUE = 404;
        public static final int STAIR_CLIMBER_VALUE = 232;
        public static final int STEP_TRAINING_MACHINE_VALUE = 222;
        public static final int STREET_DANCE_VALUE = 406;
        public static final int STRENGTH_TRAINING_PRO_VALUE = 231;
        public static final int STRENGTH_TRAINING_VALUE = 211;
        public static final int SUPREME_POLE_VALUE = 224;
        public static final int SURFING_VALUE = 801;
        public static final int SWIM_VALUE = 7;
        public static final int TABLE_TENNIS_VALUE = 608;
        public static final int TAEKWONDO_VALUE = 223;
        public static final int TANGO_VALUE = 409;
        public static final int TAP_DANCE_VALUE = 410;
        public static final int TENNIS_VALUE = 610;
        public static final int THE_WAIST_TRAINING_VALUE = 230;
        public static final int TRAINING_OF_FACE_VALUE = 212;
        public static final int TREADMILL_CLIMB_VALUE = 234;
        public static final int TREADMILL_VALUE = 21;
        public static final int TUG_OF_WAR_VALUE = 901;
        public static final int TYPE_NULL_VALUE = 0;
        public static final int UPPER_LIMB_TRAINING_VALUE = 218;
        public static final int VIPASSANA_YOGA_VALUE = 310;
        public static final int VOLLEYBALL_VALUE = 607;
        public static final int WALK_THE_DOG_VALUE = 905;
        public static final int WALK_VALUE = 1;
        public static final int WALTZ_VALUE = 405;
        public static final int WATER_POLO_VALUE = 807;
        public static final int WUSHU_VALUE = 227;
        public static final int YIN_YOGA_VALUE = 312;
        public static final int YOGA_EXERCISE_VALUE = 56;
        public static final int YOGA_VALUE = 12;
        private static final Internal.EnumLiteMap<OPPO_SPORT_TYPE> internalValueMap = new Internal.EnumLiteMap<OPPO_SPORT_TYPE>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.OPPO_SPORT_TYPE.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public OPPO_SPORT_TYPE findValueByNumber(int i) {
                return OPPO_SPORT_TYPE.forNumber(i);
            }
        };
        private final int value;

        public static final class OPPO_SPORT_TYPEVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new OPPO_SPORT_TYPEVerifier();

            private OPPO_SPORT_TYPEVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return OPPO_SPORT_TYPE.forNumber(i) != null;
            }
        }

        OPPO_SPORT_TYPE(int i) {
            this.value = i;
        }

        public static OPPO_SPORT_TYPE forNumber(int i) {
            if (i == 0) {
                return TYPE_NULL;
            }
            if (i == 1) {
                return WALK;
            }
            if (i == 2) {
                return RUN;
            }
            if (i == 3) {
                return RIDE;
            }
            switch (i) {
                case 5:
                    return CLIMB_STAIRS;
                case 127:
                    return FAST_FITNESS_TEST;
                case 201:
                    return POWER_TRAINING;
                case 202:
                    return BACK_EXTENSION;
                case 203:
                    return HORIZONTAL_BAR;
                case 204:
                    return MOUNTAIN_CLIMBING_MACHINE;
                case 205:
                    return BELLY_EXERCISE;
                case 206:
                    return CORE_EXERCISE;
                case 207:
                    return FENCING;
                case 208:
                    return SHOULDER_TRAINING;
                case 209:
                    return BODYBUILDING_EXERCISE;
                case 210:
                    return NECK_TRAINING;
                case 211:
                    return STRENGTH_TRAINING;
                case 212:
                    return TRAINING_OF_FACE;
                case 213:
                    return SENSITIVITY_TRAINING;
                case 214:
                    return FIT_BALL_TRAINING;
                case 215:
                    return BOXING;
                case 216:
                    return JUDO;
                case 217:
                    return FLEXIBILITY_TRAINING;
                case 218:
                    return UPPER_LIMB_TRAINING;
                case 219:
                    return SHOOTING;
                case 220:
                    return ARCHERY;
                case 221:
                    return PARALLEL_BARS;
                case 222:
                    return STEP_TRAINING_MACHINE;
                case 223:
                    return TAEKWONDO;
                case 224:
                    return SUPREME_POLE;
                case 225:
                    return GYMNASTICS;
                case 226:
                    return HIP_TRAINING;
                case WUSHU_VALUE:
                    return WUSHU;
                case LOWER_LIMB_TRAINING_VALUE:
                    return LOWER_LIMB_TRAINING;
                case CHEST_TRAINING_VALUE:
                    return CHEST_TRAINING;
                case 230:
                    return THE_WAIST_TRAINING;
                case STRENGTH_TRAINING_PRO_VALUE:
                    return STRENGTH_TRAINING_PRO;
                case STAIR_CLIMBER_VALUE:
                    return STAIR_CLIMBER;
                case TREADMILL_CLIMB_VALUE:
                    return TREADMILL_CLIMB;
                case 901:
                    return TUG_OF_WAR;
                case 902:
                    return FLY_A_KITE;
                case 903:
                    return DARTS;
                case 904:
                    return FRISBEE;
                case 905:
                    return WALK_THE_DOG;
                case 906:
                    return HORSE_RIDING;
                case SHUTTLECOCK_KICKING_VALUE:
                    return SHUTTLECOCK_KICKING;
                case 908:
                    return ROPE_SKIPPING;
                case PLAYGROUND_RUN_VALUE:
                    return PLAYGROUND_RUN;
                case 1001:
                    return CUSTOMIZE_OUTDOOR_ACT;
                case 1002:
                    return CUSTOMIZE_INDOOR_ACT;
                case 1003:
                    return CUSTOMIZE_WATER_ACT;
                case 1500:
                    return AI_SPORT_SUGGEST;
                default:
                    switch (i) {
                        case 7:
                            return SWIM;
                        case 8:
                            return GOLF;
                        case 9:
                            return FITNESS;
                        case 10:
                            return INDOOR_RUN;
                        case 11:
                            return INDOOR_AND_OUTDOOR_RUN;
                        case 12:
                            return YOGA;
                        case 13:
                            return OUTDOOR_PHYSICAL_RUN;
                        case 14:
                            return INDOOR_PHYSICAL_RUN;
                        case 15:
                            return OUTDOOR_5KM_RELAX_RUN;
                        case 16:
                            return INDOOR_5KM_RELAX_RUN;
                        case 17:
                            return OUTDOOR_FAT_REDUCE_RUN;
                        case 18:
                            return INDOOR_FAT_REDUCE_RUN;
                        case 19:
                            return INDOOR_WALKING;
                        case 20:
                            return FIVE_MINUTE_FITNESS;
                        case 21:
                            return TREADMILL;
                        case 22:
                            return MARATHON;
                        case 23:
                            return EIGHTEEN_FITNESS;
                        default:
                            switch (i) {
                                case 31:
                                    return BADMINTON;
                                case 32:
                                    return ELLIPTICAL_MACHINE;
                                case 33:
                                    return ROWING_MACHINE;
                                case 34:
                                    return INDOOR_CYCLING;
                                case 35:
                                    return FREE_SPORTS;
                                case 36:
                                    return MOUNTAIN_CLIMBING;
                                case 37:
                                    return CROSS_COUNTRY;
                                case 38:
                                    return GAME_MODE;
                                case 39:
                                    return ESPORTS_GAME_MODE;
                                case 40:
                                    return PHYSICAL_TYPE_SQUAT;
                                case 41:
                                    return PHYSICAL_TYPE_SIT_UPS;
                                case 42:
                                    return NEW_PHYSICAL_EXERCISE;
                                case 43:
                                    return PHYSICAL_TYPE_BOBBY_JUMPED;
                                case 44:
                                    return PHYSICAL_TYPE_STRADDLE;
                                case 45:
                                    return PHYSICAL_TYPE_TURN_JUMPING;
                                case 46:
                                    return PHYSICAL_TYPE_LIFT_LEG;
                                case 47:
                                    return PHYSICAL_TYPE_JUMP_LEFT_RIGHT;
                                case 48:
                                    return PHYSICAL_TYPE_ROPE_SKIPPING;
                                case 49:
                                    return PHYSICAL_TYPE_LOWER_WAIST_WIDTH;
                                case 50:
                                    return PHYSICAL_TYPE_TREE_BREAK;
                                case 51:
                                    return PHYSICAL_TYPE_KNEELING_PUSH_UPS;
                                case 52:
                                    return PHYSICAL_TYPE_PLANK;
                                case 53:
                                    return AUTO_DETECT_RUN;
                                case 54:
                                    return AUTO_DETECT_WALK;
                                case 55:
                                    return PHYSICAL_EXERCISE;
                                case 56:
                                    return YOGA_EXERCISE;
                                case 57:
                                    return CALIBRATION_WALK;
                                case 58:
                                    return CALIBRATION_RUN;
                                case 59:
                                    return NEW_SKIPPING;
                                default:
                                    switch (i) {
                                        case 301:
                                            return ANUSARA;
                                        case 302:
                                            return ASHTANGA_YOGA;
                                        case 303:
                                            return IYENGAR_YOGA;
                                        case 304:
                                            return FLIGHT_YOGA;
                                        case 305:
                                            return HATHA_YOGA;
                                        case 306:
                                            return AERIAL_YOGA;
                                        case 307:
                                            return PHYSIASTRICS_YOGA;
                                        case 308:
                                            return FLOW_YOGA;
                                        case 309:
                                            return MEDITATION;
                                        case 310:
                                            return VIPASSANA_YOGA;
                                        case 311:
                                            return PILATES;
                                        case 312:
                                            return YIN_YOGA;
                                        case 313:
                                            return PREGNANCY_YOGA;
                                        default:
                                            switch (i) {
                                                case 401:
                                                    return BALLET;
                                                case 402:
                                                    return DISCO;
                                                case 403:
                                                    return BELLY_DANCE;
                                                case 404:
                                                    return SQUARE_DANCING;
                                                case 405:
                                                    return WALTZ;
                                                case 406:
                                                    return STREET_DANCE;
                                                case 407:
                                                    return JAZZINESS;
                                                case 408:
                                                    return LATIN_DANCE;
                                                case 409:
                                                    return TANGO;
                                                case 410:
                                                    return TAP_DANCE;
                                                default:
                                                    switch (i) {
                                                        case 501:
                                                            return BUNGEE_JUMPING;
                                                        case 502:
                                                            return SLIDING_PLATE;
                                                        case 503:
                                                            return ROLLER_SKATING;
                                                        case 504:
                                                            return ROCK_CLIMBING;
                                                        case 505:
                                                            return PARKOUR;
                                                        case 506:
                                                            return PEDESTRIANISM;
                                                        default:
                                                            switch (i) {
                                                                case 601:
                                                                    return CRICKET;
                                                                case 602:
                                                                    return BASEBALL;
                                                                case 603:
                                                                    return RUGBY;
                                                                case 604:
                                                                    return BASKETBALL;
                                                                case 605:
                                                                    return SOFTBALL;
                                                                case 606:
                                                                    return GATEBALL;
                                                                case 607:
                                                                    return VOLLEYBALL;
                                                                case 608:
                                                                    return TABLE_TENNIS;
                                                                case 609:
                                                                    return HOCKEY;
                                                                case 610:
                                                                    return TENNIS;
                                                                case 611:
                                                                    return FOOTBALL;
                                                                case 612:
                                                                    return PICKLEBALL;
                                                                default:
                                                                    switch (i) {
                                                                        case 701:
                                                                            return CURLING;
                                                                        case 702:
                                                                            return ICE_HOCKEY;
                                                                        case BIATHLON_VALUE:
                                                                            return BIATHLON;
                                                                        case 704:
                                                                            return SKATING;
                                                                        case 705:
                                                                            return SKIING;
                                                                        case 706:
                                                                            return BOBSLEIGH;
                                                                        case 707:
                                                                            return SLEIGH;
                                                                        default:
                                                                            switch (i) {
                                                                                case SURFING_VALUE:
                                                                                    return SURFING;
                                                                                case SAILBOAT_VALUE:
                                                                                    return SAILBOAT;
                                                                                case MOTORBOAT_VALUE:
                                                                                    return MOTORBOAT;
                                                                                case CANOE_AND_KAYAK_VALUE:
                                                                                    return CANOE_AND_KAYAK;
                                                                                case DRIFTING_VALUE:
                                                                                    return DRIFTING;
                                                                                case ROWING_VALUE:
                                                                                    return ROWING;
                                                                                case WATER_POLO_VALUE:
                                                                                    return WATER_POLO;
                                                                                case DIVING_VALUE:
                                                                                    return DIVING;
                                                                                case OPEN_WATER_SWIMMING_VALUE:
                                                                                    return OPEN_WATER_SWIMMING;
                                                                                default:
                                                                                    return null;
                                                                            }
                                                                    }
                                                            }
                                                    }
                                            }
                                    }
                            }
                    }
            }
        }

        public static Internal.EnumLiteMap<OPPO_SPORT_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return OPPO_SPORT_TYPEVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static OPPO_SPORT_TYPE valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class ScreenMirrorBaseResponse extends GeneratedMessageLite<ScreenMirrorBaseResponse, Builder> implements ScreenMirrorBaseResponseOrBuilder {
        private static final ScreenMirrorBaseResponse DEFAULT_INSTANCE;
        public static final int HEADER_FIELD_NUMBER = 1;
        private static volatile Parser<ScreenMirrorBaseResponse> PARSER = null;
        public static final int RESULT_CODE_FIELD_NUMBER = 2;
        public static final int SPORT_FIELD_NUMBER = 3;
        private int bitField0_;
        private ScreenMirrorHeader header_;
        private int resultCode_;
        private ScreenMirrorSportInfo sport_;

        public static final class Builder extends GeneratedMessageLite.Builder<ScreenMirrorBaseResponse, Builder> implements ScreenMirrorBaseResponseOrBuilder {
            public Builder clearHeader() {
                copyOnWrite();
                ((ScreenMirrorBaseResponse) this.instance).clearHeader();
                return this;
            }

            public Builder clearResultCode() {
                copyOnWrite();
                ((ScreenMirrorBaseResponse) this.instance).clearResultCode();
                return this;
            }

            public Builder clearSport() {
                copyOnWrite();
                ((ScreenMirrorBaseResponse) this.instance).clearSport();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseResponseOrBuilder
            public ScreenMirrorHeader getHeader() {
                return ((ScreenMirrorBaseResponse) this.instance).getHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseResponseOrBuilder
            public ScreenMirrorResultCode getResultCode() {
                return ((ScreenMirrorBaseResponse) this.instance).getResultCode();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseResponseOrBuilder
            public int getResultCodeValue() {
                return ((ScreenMirrorBaseResponse) this.instance).getResultCodeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseResponseOrBuilder
            public ScreenMirrorSportInfo getSport() {
                return ((ScreenMirrorBaseResponse) this.instance).getSport();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseResponseOrBuilder
            public boolean hasHeader() {
                return ((ScreenMirrorBaseResponse) this.instance).hasHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseResponseOrBuilder
            public boolean hasSport() {
                return ((ScreenMirrorBaseResponse) this.instance).hasSport();
            }

            public Builder mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ScreenMirrorBaseResponse) this.instance).mergeHeader(screenMirrorHeader);
                return this;
            }

            public Builder mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ScreenMirrorBaseResponse) this.instance).mergeSport(screenMirrorSportInfo);
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ScreenMirrorBaseResponse) this.instance).setHeader(screenMirrorHeader);
                return this;
            }

            public Builder setResultCode(ScreenMirrorResultCode screenMirrorResultCode) {
                copyOnWrite();
                ((ScreenMirrorBaseResponse) this.instance).setResultCode(screenMirrorResultCode);
                return this;
            }

            public Builder setResultCodeValue(int i) {
                copyOnWrite();
                ((ScreenMirrorBaseResponse) this.instance).setResultCodeValue(i);
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ScreenMirrorBaseResponse) this.instance).setSport(screenMirrorSportInfo);
                return this;
            }

            private Builder() {
                super(ScreenMirrorBaseResponse.DEFAULT_INSTANCE);
            }

            public Builder setHeader(ScreenMirrorHeader.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorBaseResponse) this.instance).setHeader(builder.build());
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorBaseResponse) this.instance).setSport(builder.build());
                return this;
            }
        }

        static {
            ScreenMirrorBaseResponse screenMirrorBaseResponse = new ScreenMirrorBaseResponse();
            DEFAULT_INSTANCE = screenMirrorBaseResponse;
            GeneratedMessageLite.registerDefaultInstance(ScreenMirrorBaseResponse.class, screenMirrorBaseResponse);
        }

        private ScreenMirrorBaseResponse() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResultCode() {
            this.resultCode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSport() {
            this.sport_ = null;
            this.bitField0_ &= -3;
        }

        public static ScreenMirrorBaseResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            ScreenMirrorHeader screenMirrorHeader2 = this.header_;
            if (screenMirrorHeader2 == null || screenMirrorHeader2 == ScreenMirrorHeader.getDefaultInstance()) {
                this.header_ = screenMirrorHeader;
            } else {
                this.header_ = ScreenMirrorHeader.newBuilder(this.header_).mergeFrom((ScreenMirrorHeader.Builder) screenMirrorHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            ScreenMirrorSportInfo screenMirrorSportInfo2 = this.sport_;
            if (screenMirrorSportInfo2 == null || screenMirrorSportInfo2 == ScreenMirrorSportInfo.getDefaultInstance()) {
                this.sport_ = screenMirrorSportInfo;
            } else {
                this.sport_ = ScreenMirrorSportInfo.newBuilder(this.sport_).mergeFrom((ScreenMirrorSportInfo.Builder) screenMirrorSportInfo).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ScreenMirrorBaseResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorBaseResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorBaseResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ScreenMirrorBaseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ScreenMirrorBaseResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            this.header_ = screenMirrorHeader;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResultCode(ScreenMirrorResultCode screenMirrorResultCode) {
            this.resultCode_ = screenMirrorResultCode.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResultCodeValue(int i) {
            this.resultCode_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            this.sport_ = screenMirrorSportInfo;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ScreenMirrorBaseResponse();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001", new Object[]{"bitField0_", "header_", "resultCode_", "sport_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ScreenMirrorBaseResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ScreenMirrorBaseResponse.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseResponseOrBuilder
        public ScreenMirrorHeader getHeader() {
            ScreenMirrorHeader screenMirrorHeader = this.header_;
            return screenMirrorHeader == null ? ScreenMirrorHeader.getDefaultInstance() : screenMirrorHeader;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseResponseOrBuilder
        public ScreenMirrorResultCode getResultCode() {
            ScreenMirrorResultCode screenMirrorResultCodeForNumber = ScreenMirrorResultCode.forNumber(this.resultCode_);
            return screenMirrorResultCodeForNumber == null ? ScreenMirrorResultCode.UNRECOGNIZED : screenMirrorResultCodeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseResponseOrBuilder
        public int getResultCodeValue() {
            return this.resultCode_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseResponseOrBuilder
        public ScreenMirrorSportInfo getSport() {
            ScreenMirrorSportInfo screenMirrorSportInfo = this.sport_;
            return screenMirrorSportInfo == null ? ScreenMirrorSportInfo.getDefaultInstance() : screenMirrorSportInfo;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseResponseOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseResponseOrBuilder
        public boolean hasSport() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(ScreenMirrorBaseResponse screenMirrorBaseResponse) {
            return DEFAULT_INSTANCE.createBuilder(screenMirrorBaseResponse);
        }

        public static ScreenMirrorBaseResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorBaseResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorBaseResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorBaseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ScreenMirrorBaseResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ScreenMirrorBaseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ScreenMirrorBaseResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorBaseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ScreenMirrorBaseResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ScreenMirrorBaseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ScreenMirrorBaseResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorBaseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ScreenMirrorBaseResponse parseFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorBaseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorBaseResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorBaseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorBaseResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ScreenMirrorBaseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ScreenMirrorBaseResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorBaseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ScreenMirrorBaseResponseOrBuilder extends MessageLiteOrBuilder {
        ScreenMirrorHeader getHeader();

        ScreenMirrorResultCode getResultCode();

        int getResultCodeValue();

        ScreenMirrorSportInfo getSport();

        boolean hasHeader();

        boolean hasSport();
    }

    public static final class ScreenMirrorBaseSportInfo extends GeneratedMessageLite<ScreenMirrorBaseSportInfo, Builder> implements ScreenMirrorBaseSportInfoOrBuilder {
        public static final int COURSE_NAME_FIELD_NUMBER = 2;
        private static final ScreenMirrorBaseSportInfo DEFAULT_INSTANCE;
        public static final int FAT_MAX_FIELD_NUMBER = 8;
        public static final int FAT_ZONES_FIELD_NUMBER = 4;
        public static final int GOAL_DATA_FIELD_NUMBER = 7;
        public static final int HR_ZONES_FIELD_NUMBER = 3;
        public static final int MAX_HEARTRATE_FIELD_NUMBER = 6;
        private static volatile Parser<ScreenMirrorBaseSportInfo> PARSER = null;
        public static final int REST_HEARTRATE_FIELD_NUMBER = 5;
        public static final int SPORT_NAME_FIELD_NUMBER = 1;
        private int bitField0_;
        private int fatMax_;
        private GoalConfig goalData_;
        private int maxHeartrate_;
        private int restHeartrate_;
        private String sportName_ = "";
        private String courseName_ = "";
        private Internal.ProtobufList<ScreenMirrorZoneRange> hrZones_ = GeneratedMessageLite.emptyProtobufList();
        private Internal.ProtobufList<ScreenMirrorZoneRange> fatZones_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<ScreenMirrorBaseSportInfo, Builder> implements ScreenMirrorBaseSportInfoOrBuilder {
            public Builder addAllFatZones(Iterable<? extends ScreenMirrorZoneRange> iterable) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).addAllFatZones(iterable);
                return this;
            }

            public Builder addAllHrZones(Iterable<? extends ScreenMirrorZoneRange> iterable) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).addAllHrZones(iterable);
                return this;
            }

            public Builder addFatZones(ScreenMirrorZoneRange screenMirrorZoneRange) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).addFatZones(screenMirrorZoneRange);
                return this;
            }

            public Builder addHrZones(ScreenMirrorZoneRange screenMirrorZoneRange) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).addHrZones(screenMirrorZoneRange);
                return this;
            }

            public Builder clearCourseName() {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).clearCourseName();
                return this;
            }

            public Builder clearFatMax() {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).clearFatMax();
                return this;
            }

            public Builder clearFatZones() {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).clearFatZones();
                return this;
            }

            public Builder clearGoalData() {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).clearGoalData();
                return this;
            }

            public Builder clearHrZones() {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).clearHrZones();
                return this;
            }

            public Builder clearMaxHeartrate() {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).clearMaxHeartrate();
                return this;
            }

            public Builder clearRestHeartrate() {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).clearRestHeartrate();
                return this;
            }

            public Builder clearSportName() {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).clearSportName();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public String getCourseName() {
                return ((ScreenMirrorBaseSportInfo) this.instance).getCourseName();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public ByteString getCourseNameBytes() {
                return ((ScreenMirrorBaseSportInfo) this.instance).getCourseNameBytes();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public int getFatMax() {
                return ((ScreenMirrorBaseSportInfo) this.instance).getFatMax();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public ScreenMirrorZoneRange getFatZones(int i) {
                return ((ScreenMirrorBaseSportInfo) this.instance).getFatZones(i);
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public int getFatZonesCount() {
                return ((ScreenMirrorBaseSportInfo) this.instance).getFatZonesCount();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public List<ScreenMirrorZoneRange> getFatZonesList() {
                return Collections.unmodifiableList(((ScreenMirrorBaseSportInfo) this.instance).getFatZonesList());
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public GoalConfig getGoalData() {
                return ((ScreenMirrorBaseSportInfo) this.instance).getGoalData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public ScreenMirrorZoneRange getHrZones(int i) {
                return ((ScreenMirrorBaseSportInfo) this.instance).getHrZones(i);
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public int getHrZonesCount() {
                return ((ScreenMirrorBaseSportInfo) this.instance).getHrZonesCount();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public List<ScreenMirrorZoneRange> getHrZonesList() {
                return Collections.unmodifiableList(((ScreenMirrorBaseSportInfo) this.instance).getHrZonesList());
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public int getMaxHeartrate() {
                return ((ScreenMirrorBaseSportInfo) this.instance).getMaxHeartrate();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public int getRestHeartrate() {
                return ((ScreenMirrorBaseSportInfo) this.instance).getRestHeartrate();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public String getSportName() {
                return ((ScreenMirrorBaseSportInfo) this.instance).getSportName();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public ByteString getSportNameBytes() {
                return ((ScreenMirrorBaseSportInfo) this.instance).getSportNameBytes();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public boolean hasCourseName() {
                return ((ScreenMirrorBaseSportInfo) this.instance).hasCourseName();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public boolean hasFatMax() {
                return ((ScreenMirrorBaseSportInfo) this.instance).hasFatMax();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public boolean hasGoalData() {
                return ((ScreenMirrorBaseSportInfo) this.instance).hasGoalData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public boolean hasMaxHeartrate() {
                return ((ScreenMirrorBaseSportInfo) this.instance).hasMaxHeartrate();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public boolean hasRestHeartrate() {
                return ((ScreenMirrorBaseSportInfo) this.instance).hasRestHeartrate();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
            public boolean hasSportName() {
                return ((ScreenMirrorBaseSportInfo) this.instance).hasSportName();
            }

            public Builder mergeGoalData(GoalConfig goalConfig) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).mergeGoalData(goalConfig);
                return this;
            }

            public Builder removeFatZones(int i) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).removeFatZones(i);
                return this;
            }

            public Builder removeHrZones(int i) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).removeHrZones(i);
                return this;
            }

            public Builder setCourseName(String str) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).setCourseName(str);
                return this;
            }

            public Builder setCourseNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).setCourseNameBytes(byteString);
                return this;
            }

            public Builder setFatMax(int i) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).setFatMax(i);
                return this;
            }

            public Builder setFatZones(int i, ScreenMirrorZoneRange screenMirrorZoneRange) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).setFatZones(i, screenMirrorZoneRange);
                return this;
            }

            public Builder setGoalData(GoalConfig goalConfig) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).setGoalData(goalConfig);
                return this;
            }

            public Builder setHrZones(int i, ScreenMirrorZoneRange screenMirrorZoneRange) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).setHrZones(i, screenMirrorZoneRange);
                return this;
            }

            public Builder setMaxHeartrate(int i) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).setMaxHeartrate(i);
                return this;
            }

            public Builder setRestHeartrate(int i) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).setRestHeartrate(i);
                return this;
            }

            public Builder setSportName(String str) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).setSportName(str);
                return this;
            }

            public Builder setSportNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).setSportNameBytes(byteString);
                return this;
            }

            private Builder() {
                super(ScreenMirrorBaseSportInfo.DEFAULT_INSTANCE);
            }

            public Builder addFatZones(int i, ScreenMirrorZoneRange screenMirrorZoneRange) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).addFatZones(i, screenMirrorZoneRange);
                return this;
            }

            public Builder addHrZones(int i, ScreenMirrorZoneRange screenMirrorZoneRange) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).addHrZones(i, screenMirrorZoneRange);
                return this;
            }

            public Builder setFatZones(int i, ScreenMirrorZoneRange.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).setFatZones(i, builder.build());
                return this;
            }

            public Builder setGoalData(GoalConfig.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).setGoalData(builder.build());
                return this;
            }

            public Builder setHrZones(int i, ScreenMirrorZoneRange.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).setHrZones(i, builder.build());
                return this;
            }

            public Builder addFatZones(ScreenMirrorZoneRange.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).addFatZones(builder.build());
                return this;
            }

            public Builder addHrZones(ScreenMirrorZoneRange.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).addHrZones(builder.build());
                return this;
            }

            public Builder addFatZones(int i, ScreenMirrorZoneRange.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).addFatZones(i, builder.build());
                return this;
            }

            public Builder addHrZones(int i, ScreenMirrorZoneRange.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorBaseSportInfo) this.instance).addHrZones(i, builder.build());
                return this;
            }
        }

        static {
            ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo = new ScreenMirrorBaseSportInfo();
            DEFAULT_INSTANCE = screenMirrorBaseSportInfo;
            GeneratedMessageLite.registerDefaultInstance(ScreenMirrorBaseSportInfo.class, screenMirrorBaseSportInfo);
        }

        private ScreenMirrorBaseSportInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllFatZones(Iterable<? extends ScreenMirrorZoneRange> iterable) {
            ensureFatZonesIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.fatZones_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllHrZones(Iterable<? extends ScreenMirrorZoneRange> iterable) {
            ensureHrZonesIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.hrZones_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addFatZones(ScreenMirrorZoneRange screenMirrorZoneRange) {
            screenMirrorZoneRange.getClass();
            ensureFatZonesIsMutable();
            this.fatZones_.add(screenMirrorZoneRange);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addHrZones(ScreenMirrorZoneRange screenMirrorZoneRange) {
            screenMirrorZoneRange.getClass();
            ensureHrZonesIsMutable();
            this.hrZones_.add(screenMirrorZoneRange);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCourseName() {
            this.bitField0_ &= -3;
            this.courseName_ = getDefaultInstance().getCourseName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFatMax() {
            this.bitField0_ &= -33;
            this.fatMax_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFatZones() {
            this.fatZones_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGoalData() {
            this.goalData_ = null;
            this.bitField0_ &= -17;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHrZones() {
            this.hrZones_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMaxHeartrate() {
            this.bitField0_ &= -9;
            this.maxHeartrate_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRestHeartrate() {
            this.bitField0_ &= -5;
            this.restHeartrate_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSportName() {
            this.bitField0_ &= -2;
            this.sportName_ = getDefaultInstance().getSportName();
        }

        private void ensureFatZonesIsMutable() {
            Internal.ProtobufList<ScreenMirrorZoneRange> protobufList = this.fatZones_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.fatZones_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        private void ensureHrZonesIsMutable() {
            Internal.ProtobufList<ScreenMirrorZoneRange> protobufList = this.hrZones_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.hrZones_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static ScreenMirrorBaseSportInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeGoalData(GoalConfig goalConfig) {
            goalConfig.getClass();
            GoalConfig goalConfig2 = this.goalData_;
            if (goalConfig2 == null || goalConfig2 == GoalConfig.getDefaultInstance()) {
                this.goalData_ = goalConfig;
            } else {
                this.goalData_ = GoalConfig.newBuilder(this.goalData_).mergeFrom((GoalConfig.Builder) goalConfig).buildPartial();
            }
            this.bitField0_ |= 16;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ScreenMirrorBaseSportInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorBaseSportInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorBaseSportInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ScreenMirrorBaseSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ScreenMirrorBaseSportInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeFatZones(int i) {
            ensureFatZonesIsMutable();
            this.fatZones_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeHrZones(int i) {
            ensureHrZonesIsMutable();
            this.hrZones_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCourseName(String str) {
            str.getClass();
            this.bitField0_ |= 2;
            this.courseName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCourseNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.courseName_ = byteString.toStringUtf8();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFatMax(int i) {
            this.bitField0_ |= 32;
            this.fatMax_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFatZones(int i, ScreenMirrorZoneRange screenMirrorZoneRange) {
            screenMirrorZoneRange.getClass();
            ensureFatZonesIsMutable();
            this.fatZones_.set(i, screenMirrorZoneRange);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGoalData(GoalConfig goalConfig) {
            goalConfig.getClass();
            this.goalData_ = goalConfig;
            this.bitField0_ |= 16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHrZones(int i, ScreenMirrorZoneRange screenMirrorZoneRange) {
            screenMirrorZoneRange.getClass();
            ensureHrZonesIsMutable();
            this.hrZones_.set(i, screenMirrorZoneRange);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMaxHeartrate(int i) {
            this.bitField0_ |= 8;
            this.maxHeartrate_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRestHeartrate(int i) {
            this.bitField0_ |= 4;
            this.restHeartrate_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSportName(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.sportName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSportNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.sportName_ = byteString.toStringUtf8();
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ScreenMirrorBaseSportInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003\u001b\u0004\u001b\u0005င\u0002\u0006င\u0003\u0007ဉ\u0004\bဋ\u0005", new Object[]{"bitField0_", "sportName_", "courseName_", "hrZones_", ScreenMirrorZoneRange.class, "fatZones_", ScreenMirrorZoneRange.class, "restHeartrate_", "maxHeartrate_", "goalData_", "fatMax_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ScreenMirrorBaseSportInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ScreenMirrorBaseSportInfo.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public String getCourseName() {
            return this.courseName_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public ByteString getCourseNameBytes() {
            return ByteString.copyFromUtf8(this.courseName_);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public int getFatMax() {
            return this.fatMax_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public ScreenMirrorZoneRange getFatZones(int i) {
            return this.fatZones_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public int getFatZonesCount() {
            return this.fatZones_.size();
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public List<ScreenMirrorZoneRange> getFatZonesList() {
            return this.fatZones_;
        }

        public ScreenMirrorZoneRangeOrBuilder getFatZonesOrBuilder(int i) {
            return this.fatZones_.get(i);
        }

        public List<? extends ScreenMirrorZoneRangeOrBuilder> getFatZonesOrBuilderList() {
            return this.fatZones_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public GoalConfig getGoalData() {
            GoalConfig goalConfig = this.goalData_;
            return goalConfig == null ? GoalConfig.getDefaultInstance() : goalConfig;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public ScreenMirrorZoneRange getHrZones(int i) {
            return this.hrZones_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public int getHrZonesCount() {
            return this.hrZones_.size();
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public List<ScreenMirrorZoneRange> getHrZonesList() {
            return this.hrZones_;
        }

        public ScreenMirrorZoneRangeOrBuilder getHrZonesOrBuilder(int i) {
            return this.hrZones_.get(i);
        }

        public List<? extends ScreenMirrorZoneRangeOrBuilder> getHrZonesOrBuilderList() {
            return this.hrZones_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public int getMaxHeartrate() {
            return this.maxHeartrate_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public int getRestHeartrate() {
            return this.restHeartrate_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public String getSportName() {
            return this.sportName_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public ByteString getSportNameBytes() {
            return ByteString.copyFromUtf8(this.sportName_);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public boolean hasCourseName() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public boolean hasFatMax() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public boolean hasGoalData() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public boolean hasMaxHeartrate() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public boolean hasRestHeartrate() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorBaseSportInfoOrBuilder
        public boolean hasSportName() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo) {
            return DEFAULT_INSTANCE.createBuilder(screenMirrorBaseSportInfo);
        }

        public static ScreenMirrorBaseSportInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorBaseSportInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorBaseSportInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorBaseSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ScreenMirrorBaseSportInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ScreenMirrorBaseSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addFatZones(int i, ScreenMirrorZoneRange screenMirrorZoneRange) {
            screenMirrorZoneRange.getClass();
            ensureFatZonesIsMutable();
            this.fatZones_.add(i, screenMirrorZoneRange);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addHrZones(int i, ScreenMirrorZoneRange screenMirrorZoneRange) {
            screenMirrorZoneRange.getClass();
            ensureHrZonesIsMutable();
            this.hrZones_.add(i, screenMirrorZoneRange);
        }

        public static ScreenMirrorBaseSportInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorBaseSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ScreenMirrorBaseSportInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ScreenMirrorBaseSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ScreenMirrorBaseSportInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorBaseSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ScreenMirrorBaseSportInfo parseFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorBaseSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorBaseSportInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorBaseSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorBaseSportInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ScreenMirrorBaseSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ScreenMirrorBaseSportInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorBaseSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ScreenMirrorBaseSportInfoOrBuilder extends MessageLiteOrBuilder {
        String getCourseName();

        ByteString getCourseNameBytes();

        int getFatMax();

        ScreenMirrorZoneRange getFatZones(int i);

        int getFatZonesCount();

        List<ScreenMirrorZoneRange> getFatZonesList();

        GoalConfig getGoalData();

        ScreenMirrorZoneRange getHrZones(int i);

        int getHrZonesCount();

        List<ScreenMirrorZoneRange> getHrZonesList();

        int getMaxHeartrate();

        int getRestHeartrate();

        String getSportName();

        ByteString getSportNameBytes();

        boolean hasCourseName();

        boolean hasFatMax();

        boolean hasGoalData();

        boolean hasMaxHeartrate();

        boolean hasRestHeartrate();

        boolean hasSportName();
    }

    public enum ScreenMirrorCastState implements Internal.EnumLite {
        SCREEN_MIRROR_CAST_STATE_UNKNOWN(0),
        SCREEN_MIRROR_CAST_STATE_ON(1),
        SCREEN_MIRROR_CAST_STATE_OFF(2),
        UNRECOGNIZED(-1);

        public static final int SCREEN_MIRROR_CAST_STATE_OFF_VALUE = 2;
        public static final int SCREEN_MIRROR_CAST_STATE_ON_VALUE = 1;
        public static final int SCREEN_MIRROR_CAST_STATE_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<ScreenMirrorCastState> internalValueMap = new Internal.EnumLiteMap<ScreenMirrorCastState>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorCastState.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ScreenMirrorCastState findValueByNumber(int i) {
                return ScreenMirrorCastState.forNumber(i);
            }
        };
        private final int value;

        public static final class ScreenMirrorCastStateVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ScreenMirrorCastStateVerifier();

            private ScreenMirrorCastStateVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ScreenMirrorCastState.forNumber(i) != null;
            }
        }

        ScreenMirrorCastState(int i) {
            this.value = i;
        }

        public static ScreenMirrorCastState forNumber(int i) {
            if (i == 0) {
                return SCREEN_MIRROR_CAST_STATE_UNKNOWN;
            }
            if (i == 1) {
                return SCREEN_MIRROR_CAST_STATE_ON;
            }
            if (i != 2) {
                return null;
            }
            return SCREEN_MIRROR_CAST_STATE_OFF;
        }

        public static Internal.EnumLiteMap<ScreenMirrorCastState> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ScreenMirrorCastStateVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ScreenMirrorCastState valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum ScreenMirrorCommandId implements Internal.EnumLite {
        SCREEN_MIRROR_COMMAND_ID_UNKNOWN(0),
        SCREEN_MIRROR_COMMAND_ID_CAPABILITY(1),
        SCREEN_MIRROR_COMMAND_ID_START_EXERCISE(2),
        SCREEN_MIRROR_COMMAND_ID_REGISTER(3),
        SCREEN_MIRROR_COMMAND_ID_CONTROL(4),
        SCREEN_MIRROR_COMMAND_ID_END(5),
        SCREEN_MIRROR_COMMAND_ID_STATUS_NOTIFY(6),
        SCREEN_MIRROR_COMMAND_ID_SAMPLE_DATA(7),
        SCREEN_MIRROR_COMMAND_ID_DATA_SYNC(8),
        SCREEN_MIRROR_COMMAND_ID_STATS_DATA(9),
        SCREEN_MIRROR_COMMAND_ID_STATE_QUERY(10),
        SCREEN_MIRROR_COMMAND_ID_GOAL_REMIND(11),
        UNRECOGNIZED(-1);

        public static final int SCREEN_MIRROR_COMMAND_ID_CAPABILITY_VALUE = 1;
        public static final int SCREEN_MIRROR_COMMAND_ID_CONTROL_VALUE = 4;
        public static final int SCREEN_MIRROR_COMMAND_ID_DATA_SYNC_VALUE = 8;
        public static final int SCREEN_MIRROR_COMMAND_ID_END_VALUE = 5;
        public static final int SCREEN_MIRROR_COMMAND_ID_GOAL_REMIND_VALUE = 11;
        public static final int SCREEN_MIRROR_COMMAND_ID_REGISTER_VALUE = 3;
        public static final int SCREEN_MIRROR_COMMAND_ID_SAMPLE_DATA_VALUE = 7;
        public static final int SCREEN_MIRROR_COMMAND_ID_START_EXERCISE_VALUE = 2;
        public static final int SCREEN_MIRROR_COMMAND_ID_STATE_QUERY_VALUE = 10;
        public static final int SCREEN_MIRROR_COMMAND_ID_STATS_DATA_VALUE = 9;
        public static final int SCREEN_MIRROR_COMMAND_ID_STATUS_NOTIFY_VALUE = 6;
        public static final int SCREEN_MIRROR_COMMAND_ID_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<ScreenMirrorCommandId> internalValueMap = new Internal.EnumLiteMap<ScreenMirrorCommandId>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorCommandId.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ScreenMirrorCommandId findValueByNumber(int i) {
                return ScreenMirrorCommandId.forNumber(i);
            }
        };
        private final int value;

        public static final class ScreenMirrorCommandIdVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ScreenMirrorCommandIdVerifier();

            private ScreenMirrorCommandIdVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ScreenMirrorCommandId.forNumber(i) != null;
            }
        }

        ScreenMirrorCommandId(int i) {
            this.value = i;
        }

        public static ScreenMirrorCommandId forNumber(int i) {
            switch (i) {
                case 0:
                    return SCREEN_MIRROR_COMMAND_ID_UNKNOWN;
                case 1:
                    return SCREEN_MIRROR_COMMAND_ID_CAPABILITY;
                case 2:
                    return SCREEN_MIRROR_COMMAND_ID_START_EXERCISE;
                case 3:
                    return SCREEN_MIRROR_COMMAND_ID_REGISTER;
                case 4:
                    return SCREEN_MIRROR_COMMAND_ID_CONTROL;
                case 5:
                    return SCREEN_MIRROR_COMMAND_ID_END;
                case 6:
                    return SCREEN_MIRROR_COMMAND_ID_STATUS_NOTIFY;
                case 7:
                    return SCREEN_MIRROR_COMMAND_ID_SAMPLE_DATA;
                case 8:
                    return SCREEN_MIRROR_COMMAND_ID_DATA_SYNC;
                case 9:
                    return SCREEN_MIRROR_COMMAND_ID_STATS_DATA;
                case 10:
                    return SCREEN_MIRROR_COMMAND_ID_STATE_QUERY;
                case 11:
                    return SCREEN_MIRROR_COMMAND_ID_GOAL_REMIND;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<ScreenMirrorCommandId> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ScreenMirrorCommandIdVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ScreenMirrorCommandId valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class ScreenMirrorDataSync extends GeneratedMessageLite<ScreenMirrorDataSync, Builder> implements ScreenMirrorDataSyncOrBuilder {
        private static final ScreenMirrorDataSync DEFAULT_INSTANCE;
        public static final int HEADER_FIELD_NUMBER = 1;
        public static final int MULTI_DATA_FIELD_NUMBER = 4;
        public static final int OPTYPE_FIELD_NUMBER = 3;
        private static volatile Parser<ScreenMirrorDataSync> PARSER = null;
        public static final int SPORT_FIELD_NUMBER = 2;
        public static final int SYNC_STATUS_FIELD_NUMBER = 5;
        private int bitField0_;
        private ScreenMirrorHeader header_;
        private DataMultiCellArr multiData_;
        private int optype_;
        private ScreenMirrorSportInfo sport_;
        private int syncStatus_;

        public static final class Builder extends GeneratedMessageLite.Builder<ScreenMirrorDataSync, Builder> implements ScreenMirrorDataSyncOrBuilder {
            public Builder clearHeader() {
                copyOnWrite();
                ((ScreenMirrorDataSync) this.instance).clearHeader();
                return this;
            }

            public Builder clearMultiData() {
                copyOnWrite();
                ((ScreenMirrorDataSync) this.instance).clearMultiData();
                return this;
            }

            public Builder clearOptype() {
                copyOnWrite();
                ((ScreenMirrorDataSync) this.instance).clearOptype();
                return this;
            }

            public Builder clearSport() {
                copyOnWrite();
                ((ScreenMirrorDataSync) this.instance).clearSport();
                return this;
            }

            public Builder clearSyncStatus() {
                copyOnWrite();
                ((ScreenMirrorDataSync) this.instance).clearSyncStatus();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
            public ScreenMirrorHeader getHeader() {
                return ((ScreenMirrorDataSync) this.instance).getHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
            public DataMultiCellArr getMultiData() {
                return ((ScreenMirrorDataSync) this.instance).getMultiData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
            public ScreenMirrorSyncOperatorType getOptype() {
                return ((ScreenMirrorDataSync) this.instance).getOptype();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
            public int getOptypeValue() {
                return ((ScreenMirrorDataSync) this.instance).getOptypeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
            public ScreenMirrorSportInfo getSport() {
                return ((ScreenMirrorDataSync) this.instance).getSport();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
            public ScreenMirrorSyncStatus getSyncStatus() {
                return ((ScreenMirrorDataSync) this.instance).getSyncStatus();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
            public int getSyncStatusValue() {
                return ((ScreenMirrorDataSync) this.instance).getSyncStatusValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
            public boolean hasHeader() {
                return ((ScreenMirrorDataSync) this.instance).hasHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
            public boolean hasMultiData() {
                return ((ScreenMirrorDataSync) this.instance).hasMultiData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
            public boolean hasSport() {
                return ((ScreenMirrorDataSync) this.instance).hasSport();
            }

            public Builder mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ScreenMirrorDataSync) this.instance).mergeHeader(screenMirrorHeader);
                return this;
            }

            public Builder mergeMultiData(DataMultiCellArr dataMultiCellArr) {
                copyOnWrite();
                ((ScreenMirrorDataSync) this.instance).mergeMultiData(dataMultiCellArr);
                return this;
            }

            public Builder mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ScreenMirrorDataSync) this.instance).mergeSport(screenMirrorSportInfo);
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ScreenMirrorDataSync) this.instance).setHeader(screenMirrorHeader);
                return this;
            }

            public Builder setMultiData(DataMultiCellArr dataMultiCellArr) {
                copyOnWrite();
                ((ScreenMirrorDataSync) this.instance).setMultiData(dataMultiCellArr);
                return this;
            }

            public Builder setOptype(ScreenMirrorSyncOperatorType screenMirrorSyncOperatorType) {
                copyOnWrite();
                ((ScreenMirrorDataSync) this.instance).setOptype(screenMirrorSyncOperatorType);
                return this;
            }

            public Builder setOptypeValue(int i) {
                copyOnWrite();
                ((ScreenMirrorDataSync) this.instance).setOptypeValue(i);
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ScreenMirrorDataSync) this.instance).setSport(screenMirrorSportInfo);
                return this;
            }

            public Builder setSyncStatus(ScreenMirrorSyncStatus screenMirrorSyncStatus) {
                copyOnWrite();
                ((ScreenMirrorDataSync) this.instance).setSyncStatus(screenMirrorSyncStatus);
                return this;
            }

            public Builder setSyncStatusValue(int i) {
                copyOnWrite();
                ((ScreenMirrorDataSync) this.instance).setSyncStatusValue(i);
                return this;
            }

            private Builder() {
                super(ScreenMirrorDataSync.DEFAULT_INSTANCE);
            }

            public Builder setHeader(ScreenMirrorHeader.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorDataSync) this.instance).setHeader(builder.build());
                return this;
            }

            public Builder setMultiData(DataMultiCellArr.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorDataSync) this.instance).setMultiData(builder.build());
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorDataSync) this.instance).setSport(builder.build());
                return this;
            }
        }

        static {
            ScreenMirrorDataSync screenMirrorDataSync = new ScreenMirrorDataSync();
            DEFAULT_INSTANCE = screenMirrorDataSync;
            GeneratedMessageLite.registerDefaultInstance(ScreenMirrorDataSync.class, screenMirrorDataSync);
        }

        private ScreenMirrorDataSync() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMultiData() {
            this.multiData_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptype() {
            this.optype_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSport() {
            this.sport_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSyncStatus() {
            this.syncStatus_ = 0;
        }

        public static ScreenMirrorDataSync getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            ScreenMirrorHeader screenMirrorHeader2 = this.header_;
            if (screenMirrorHeader2 == null || screenMirrorHeader2 == ScreenMirrorHeader.getDefaultInstance()) {
                this.header_ = screenMirrorHeader;
            } else {
                this.header_ = ScreenMirrorHeader.newBuilder(this.header_).mergeFrom((ScreenMirrorHeader.Builder) screenMirrorHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeMultiData(DataMultiCellArr dataMultiCellArr) {
            dataMultiCellArr.getClass();
            DataMultiCellArr dataMultiCellArr2 = this.multiData_;
            if (dataMultiCellArr2 == null || dataMultiCellArr2 == DataMultiCellArr.getDefaultInstance()) {
                this.multiData_ = dataMultiCellArr;
            } else {
                this.multiData_ = DataMultiCellArr.newBuilder(this.multiData_).mergeFrom((DataMultiCellArr.Builder) dataMultiCellArr).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            ScreenMirrorSportInfo screenMirrorSportInfo2 = this.sport_;
            if (screenMirrorSportInfo2 == null || screenMirrorSportInfo2 == ScreenMirrorSportInfo.getDefaultInstance()) {
                this.sport_ = screenMirrorSportInfo;
            } else {
                this.sport_ = ScreenMirrorSportInfo.newBuilder(this.sport_).mergeFrom((ScreenMirrorSportInfo.Builder) screenMirrorSportInfo).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ScreenMirrorDataSync parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorDataSync) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorDataSync parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ScreenMirrorDataSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ScreenMirrorDataSync> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            this.header_ = screenMirrorHeader;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMultiData(DataMultiCellArr dataMultiCellArr) {
            dataMultiCellArr.getClass();
            this.multiData_ = dataMultiCellArr;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptype(ScreenMirrorSyncOperatorType screenMirrorSyncOperatorType) {
            this.optype_ = screenMirrorSyncOperatorType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptypeValue(int i) {
            this.optype_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            this.sport_ = screenMirrorSportInfo;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSyncStatus(ScreenMirrorSyncStatus screenMirrorSyncStatus) {
            this.syncStatus_ = screenMirrorSyncStatus.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSyncStatusValue(int i) {
            this.syncStatus_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ScreenMirrorDataSync();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\f\u0004ဉ\u0002\u0005\f", new Object[]{"bitField0_", "header_", "sport_", "optype_", "multiData_", "syncStatus_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ScreenMirrorDataSync> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ScreenMirrorDataSync.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
        public ScreenMirrorHeader getHeader() {
            ScreenMirrorHeader screenMirrorHeader = this.header_;
            return screenMirrorHeader == null ? ScreenMirrorHeader.getDefaultInstance() : screenMirrorHeader;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
        public DataMultiCellArr getMultiData() {
            DataMultiCellArr dataMultiCellArr = this.multiData_;
            return dataMultiCellArr == null ? DataMultiCellArr.getDefaultInstance() : dataMultiCellArr;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
        public ScreenMirrorSyncOperatorType getOptype() {
            ScreenMirrorSyncOperatorType screenMirrorSyncOperatorTypeForNumber = ScreenMirrorSyncOperatorType.forNumber(this.optype_);
            return screenMirrorSyncOperatorTypeForNumber == null ? ScreenMirrorSyncOperatorType.UNRECOGNIZED : screenMirrorSyncOperatorTypeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
        public int getOptypeValue() {
            return this.optype_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
        public ScreenMirrorSportInfo getSport() {
            ScreenMirrorSportInfo screenMirrorSportInfo = this.sport_;
            return screenMirrorSportInfo == null ? ScreenMirrorSportInfo.getDefaultInstance() : screenMirrorSportInfo;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
        public ScreenMirrorSyncStatus getSyncStatus() {
            ScreenMirrorSyncStatus screenMirrorSyncStatusForNumber = ScreenMirrorSyncStatus.forNumber(this.syncStatus_);
            return screenMirrorSyncStatusForNumber == null ? ScreenMirrorSyncStatus.UNRECOGNIZED : screenMirrorSyncStatusForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
        public int getSyncStatusValue() {
            return this.syncStatus_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
        public boolean hasMultiData() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncOrBuilder
        public boolean hasSport() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(ScreenMirrorDataSync screenMirrorDataSync) {
            return DEFAULT_INSTANCE.createBuilder(screenMirrorDataSync);
        }

        public static ScreenMirrorDataSync parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorDataSync) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorDataSync parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorDataSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ScreenMirrorDataSync parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ScreenMirrorDataSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ScreenMirrorDataSync parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorDataSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ScreenMirrorDataSync parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ScreenMirrorDataSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ScreenMirrorDataSync parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorDataSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ScreenMirrorDataSync parseFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorDataSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorDataSync parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorDataSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorDataSync parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ScreenMirrorDataSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ScreenMirrorDataSync parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorDataSync) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ScreenMirrorDataSyncOrBuilder extends MessageLiteOrBuilder {
        ScreenMirrorHeader getHeader();

        DataMultiCellArr getMultiData();

        ScreenMirrorSyncOperatorType getOptype();

        int getOptypeValue();

        ScreenMirrorSportInfo getSport();

        ScreenMirrorSyncStatus getSyncStatus();

        int getSyncStatusValue();

        boolean hasHeader();

        boolean hasMultiData();

        boolean hasSport();
    }

    public static final class ScreenMirrorDataSyncResponse extends GeneratedMessageLite<ScreenMirrorDataSyncResponse, Builder> implements ScreenMirrorDataSyncResponseOrBuilder {
        public static final int CORRECT_SEQ_FIELD_NUMBER = 4;
        private static final ScreenMirrorDataSyncResponse DEFAULT_INSTANCE;
        public static final int HEADER_FIELD_NUMBER = 1;
        private static volatile Parser<ScreenMirrorDataSyncResponse> PARSER = null;
        public static final int RESULT_CODE_FIELD_NUMBER = 2;
        public static final int STATE_FIELD_NUMBER = 3;
        private int bitField0_;
        private int correctSeq_;
        private ScreenMirrorHeader header_;
        private int resultCode_;
        private int state_;

        public static final class Builder extends GeneratedMessageLite.Builder<ScreenMirrorDataSyncResponse, Builder> implements ScreenMirrorDataSyncResponseOrBuilder {
            public Builder clearCorrectSeq() {
                copyOnWrite();
                ((ScreenMirrorDataSyncResponse) this.instance).clearCorrectSeq();
                return this;
            }

            public Builder clearHeader() {
                copyOnWrite();
                ((ScreenMirrorDataSyncResponse) this.instance).clearHeader();
                return this;
            }

            public Builder clearResultCode() {
                copyOnWrite();
                ((ScreenMirrorDataSyncResponse) this.instance).clearResultCode();
                return this;
            }

            public Builder clearState() {
                copyOnWrite();
                ((ScreenMirrorDataSyncResponse) this.instance).clearState();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncResponseOrBuilder
            public int getCorrectSeq() {
                return ((ScreenMirrorDataSyncResponse) this.instance).getCorrectSeq();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncResponseOrBuilder
            public ScreenMirrorHeader getHeader() {
                return ((ScreenMirrorDataSyncResponse) this.instance).getHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncResponseOrBuilder
            public ScreenMirrorResultCode getResultCode() {
                return ((ScreenMirrorDataSyncResponse) this.instance).getResultCode();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncResponseOrBuilder
            public int getResultCodeValue() {
                return ((ScreenMirrorDataSyncResponse) this.instance).getResultCodeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncResponseOrBuilder
            public ScreenMirrorReceiveState getState() {
                return ((ScreenMirrorDataSyncResponse) this.instance).getState();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncResponseOrBuilder
            public int getStateValue() {
                return ((ScreenMirrorDataSyncResponse) this.instance).getStateValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncResponseOrBuilder
            public boolean hasHeader() {
                return ((ScreenMirrorDataSyncResponse) this.instance).hasHeader();
            }

            public Builder mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ScreenMirrorDataSyncResponse) this.instance).mergeHeader(screenMirrorHeader);
                return this;
            }

            public Builder setCorrectSeq(int i) {
                copyOnWrite();
                ((ScreenMirrorDataSyncResponse) this.instance).setCorrectSeq(i);
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ScreenMirrorDataSyncResponse) this.instance).setHeader(screenMirrorHeader);
                return this;
            }

            public Builder setResultCode(ScreenMirrorResultCode screenMirrorResultCode) {
                copyOnWrite();
                ((ScreenMirrorDataSyncResponse) this.instance).setResultCode(screenMirrorResultCode);
                return this;
            }

            public Builder setResultCodeValue(int i) {
                copyOnWrite();
                ((ScreenMirrorDataSyncResponse) this.instance).setResultCodeValue(i);
                return this;
            }

            public Builder setState(ScreenMirrorReceiveState screenMirrorReceiveState) {
                copyOnWrite();
                ((ScreenMirrorDataSyncResponse) this.instance).setState(screenMirrorReceiveState);
                return this;
            }

            public Builder setStateValue(int i) {
                copyOnWrite();
                ((ScreenMirrorDataSyncResponse) this.instance).setStateValue(i);
                return this;
            }

            private Builder() {
                super(ScreenMirrorDataSyncResponse.DEFAULT_INSTANCE);
            }

            public Builder setHeader(ScreenMirrorHeader.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorDataSyncResponse) this.instance).setHeader(builder.build());
                return this;
            }
        }

        static {
            ScreenMirrorDataSyncResponse screenMirrorDataSyncResponse = new ScreenMirrorDataSyncResponse();
            DEFAULT_INSTANCE = screenMirrorDataSyncResponse;
            GeneratedMessageLite.registerDefaultInstance(ScreenMirrorDataSyncResponse.class, screenMirrorDataSyncResponse);
        }

        private ScreenMirrorDataSyncResponse() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCorrectSeq() {
            this.correctSeq_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResultCode() {
            this.resultCode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearState() {
            this.state_ = 0;
        }

        public static ScreenMirrorDataSyncResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            ScreenMirrorHeader screenMirrorHeader2 = this.header_;
            if (screenMirrorHeader2 == null || screenMirrorHeader2 == ScreenMirrorHeader.getDefaultInstance()) {
                this.header_ = screenMirrorHeader;
            } else {
                this.header_ = ScreenMirrorHeader.newBuilder(this.header_).mergeFrom((ScreenMirrorHeader.Builder) screenMirrorHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ScreenMirrorDataSyncResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorDataSyncResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorDataSyncResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ScreenMirrorDataSyncResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ScreenMirrorDataSyncResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCorrectSeq(int i) {
            this.correctSeq_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            this.header_ = screenMirrorHeader;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResultCode(ScreenMirrorResultCode screenMirrorResultCode) {
            this.resultCode_ = screenMirrorResultCode.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResultCodeValue(int i) {
            this.resultCode_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setState(ScreenMirrorReceiveState screenMirrorReceiveState) {
            this.state_ = screenMirrorReceiveState.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStateValue(int i) {
            this.state_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ScreenMirrorDataSyncResponse();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\f\u0004\u000b", new Object[]{"bitField0_", "header_", "resultCode_", "state_", "correctSeq_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ScreenMirrorDataSyncResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ScreenMirrorDataSyncResponse.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncResponseOrBuilder
        public int getCorrectSeq() {
            return this.correctSeq_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncResponseOrBuilder
        public ScreenMirrorHeader getHeader() {
            ScreenMirrorHeader screenMirrorHeader = this.header_;
            return screenMirrorHeader == null ? ScreenMirrorHeader.getDefaultInstance() : screenMirrorHeader;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncResponseOrBuilder
        public ScreenMirrorResultCode getResultCode() {
            ScreenMirrorResultCode screenMirrorResultCodeForNumber = ScreenMirrorResultCode.forNumber(this.resultCode_);
            return screenMirrorResultCodeForNumber == null ? ScreenMirrorResultCode.UNRECOGNIZED : screenMirrorResultCodeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncResponseOrBuilder
        public int getResultCodeValue() {
            return this.resultCode_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncResponseOrBuilder
        public ScreenMirrorReceiveState getState() {
            ScreenMirrorReceiveState screenMirrorReceiveStateForNumber = ScreenMirrorReceiveState.forNumber(this.state_);
            return screenMirrorReceiveStateForNumber == null ? ScreenMirrorReceiveState.UNRECOGNIZED : screenMirrorReceiveStateForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncResponseOrBuilder
        public int getStateValue() {
            return this.state_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorDataSyncResponseOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(ScreenMirrorDataSyncResponse screenMirrorDataSyncResponse) {
            return DEFAULT_INSTANCE.createBuilder(screenMirrorDataSyncResponse);
        }

        public static ScreenMirrorDataSyncResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorDataSyncResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorDataSyncResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorDataSyncResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ScreenMirrorDataSyncResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ScreenMirrorDataSyncResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ScreenMirrorDataSyncResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorDataSyncResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ScreenMirrorDataSyncResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ScreenMirrorDataSyncResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ScreenMirrorDataSyncResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorDataSyncResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ScreenMirrorDataSyncResponse parseFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorDataSyncResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorDataSyncResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorDataSyncResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorDataSyncResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ScreenMirrorDataSyncResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ScreenMirrorDataSyncResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorDataSyncResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ScreenMirrorDataSyncResponseOrBuilder extends MessageLiteOrBuilder {
        int getCorrectSeq();

        ScreenMirrorHeader getHeader();

        ScreenMirrorResultCode getResultCode();

        int getResultCodeValue();

        ScreenMirrorReceiveState getState();

        int getStateValue();

        boolean hasHeader();
    }

    public static final class ScreenMirrorFeatureConfig extends GeneratedMessageLite<ScreenMirrorFeatureConfig, Builder> implements ScreenMirrorFeatureConfigOrBuilder {
        public static final int CALIBRATION_DATA_TYPE_FIELD_NUMBER = 4;
        public static final int CALIBRATION_SUPPORT_OPTION_FIELD_NUMBER = 3;
        public static final int COUNTDOWN_321_OPTION_FIELD_NUMBER = 2;
        private static final ScreenMirrorFeatureConfig DEFAULT_INSTANCE;
        public static final int GPS_SUPPORT_OPTION_FIELD_NUMBER = 1;
        public static final int HR_ZONES_VERSION_FIELD_NUMBER = 5;
        private static volatile Parser<ScreenMirrorFeatureConfig> PARSER;
        private int bitField0_;
        private int calibrationDataType_;
        private int calibrationSupportOption_;
        private int countdown321Option_;
        private int gpsSupportOption_;
        private int hrZonesVersion_;

        public static final class Builder extends GeneratedMessageLite.Builder<ScreenMirrorFeatureConfig, Builder> implements ScreenMirrorFeatureConfigOrBuilder {
            public Builder clearCalibrationDataType() {
                copyOnWrite();
                ((ScreenMirrorFeatureConfig) this.instance).clearCalibrationDataType();
                return this;
            }

            public Builder clearCalibrationSupportOption() {
                copyOnWrite();
                ((ScreenMirrorFeatureConfig) this.instance).clearCalibrationSupportOption();
                return this;
            }

            public Builder clearCountdown321Option() {
                copyOnWrite();
                ((ScreenMirrorFeatureConfig) this.instance).clearCountdown321Option();
                return this;
            }

            public Builder clearGpsSupportOption() {
                copyOnWrite();
                ((ScreenMirrorFeatureConfig) this.instance).clearGpsSupportOption();
                return this;
            }

            public Builder clearHrZonesVersion() {
                copyOnWrite();
                ((ScreenMirrorFeatureConfig) this.instance).clearHrZonesVersion();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFeatureConfigOrBuilder
            public DataType getCalibrationDataType() {
                return ((ScreenMirrorFeatureConfig) this.instance).getCalibrationDataType();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFeatureConfigOrBuilder
            public int getCalibrationDataTypeValue() {
                return ((ScreenMirrorFeatureConfig) this.instance).getCalibrationDataTypeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFeatureConfigOrBuilder
            public int getCalibrationSupportOption() {
                return ((ScreenMirrorFeatureConfig) this.instance).getCalibrationSupportOption();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFeatureConfigOrBuilder
            public int getCountdown321Option() {
                return ((ScreenMirrorFeatureConfig) this.instance).getCountdown321Option();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFeatureConfigOrBuilder
            public int getGpsSupportOption() {
                return ((ScreenMirrorFeatureConfig) this.instance).getGpsSupportOption();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFeatureConfigOrBuilder
            public int getHrZonesVersion() {
                return ((ScreenMirrorFeatureConfig) this.instance).getHrZonesVersion();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFeatureConfigOrBuilder
            public boolean hasCalibrationDataType() {
                return ((ScreenMirrorFeatureConfig) this.instance).hasCalibrationDataType();
            }

            public Builder setCalibrationDataType(DataType dataType) {
                copyOnWrite();
                ((ScreenMirrorFeatureConfig) this.instance).setCalibrationDataType(dataType);
                return this;
            }

            public Builder setCalibrationDataTypeValue(int i) {
                copyOnWrite();
                ((ScreenMirrorFeatureConfig) this.instance).setCalibrationDataTypeValue(i);
                return this;
            }

            public Builder setCalibrationSupportOption(int i) {
                copyOnWrite();
                ((ScreenMirrorFeatureConfig) this.instance).setCalibrationSupportOption(i);
                return this;
            }

            public Builder setCountdown321Option(int i) {
                copyOnWrite();
                ((ScreenMirrorFeatureConfig) this.instance).setCountdown321Option(i);
                return this;
            }

            public Builder setGpsSupportOption(int i) {
                copyOnWrite();
                ((ScreenMirrorFeatureConfig) this.instance).setGpsSupportOption(i);
                return this;
            }

            public Builder setHrZonesVersion(int i) {
                copyOnWrite();
                ((ScreenMirrorFeatureConfig) this.instance).setHrZonesVersion(i);
                return this;
            }

            private Builder() {
                super(ScreenMirrorFeatureConfig.DEFAULT_INSTANCE);
            }
        }

        static {
            ScreenMirrorFeatureConfig screenMirrorFeatureConfig = new ScreenMirrorFeatureConfig();
            DEFAULT_INSTANCE = screenMirrorFeatureConfig;
            GeneratedMessageLite.registerDefaultInstance(ScreenMirrorFeatureConfig.class, screenMirrorFeatureConfig);
        }

        private ScreenMirrorFeatureConfig() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCalibrationDataType() {
            this.bitField0_ &= -2;
            this.calibrationDataType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCalibrationSupportOption() {
            this.calibrationSupportOption_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCountdown321Option() {
            this.countdown321Option_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGpsSupportOption() {
            this.gpsSupportOption_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHrZonesVersion() {
            this.hrZonesVersion_ = 0;
        }

        public static ScreenMirrorFeatureConfig getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ScreenMirrorFeatureConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorFeatureConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorFeatureConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ScreenMirrorFeatureConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ScreenMirrorFeatureConfig> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCalibrationDataType(DataType dataType) {
            this.calibrationDataType_ = dataType.getNumber();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCalibrationDataTypeValue(int i) {
            this.bitField0_ |= 1;
            this.calibrationDataType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCalibrationSupportOption(int i) {
            this.calibrationSupportOption_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCountdown321Option(int i) {
            this.countdown321Option_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGpsSupportOption(int i) {
            this.gpsSupportOption_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHrZonesVersion(int i) {
            this.hrZonesVersion_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ScreenMirrorFeatureConfig();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\u000b\u0004ဌ\u0000\u0005\u000b", new Object[]{"bitField0_", "gpsSupportOption_", "countdown321Option_", "calibrationSupportOption_", "calibrationDataType_", "hrZonesVersion_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ScreenMirrorFeatureConfig> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ScreenMirrorFeatureConfig.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFeatureConfigOrBuilder
        public DataType getCalibrationDataType() {
            DataType dataTypeForNumber = DataType.forNumber(this.calibrationDataType_);
            return dataTypeForNumber == null ? DataType.UNRECOGNIZED : dataTypeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFeatureConfigOrBuilder
        public int getCalibrationDataTypeValue() {
            return this.calibrationDataType_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFeatureConfigOrBuilder
        public int getCalibrationSupportOption() {
            return this.calibrationSupportOption_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFeatureConfigOrBuilder
        public int getCountdown321Option() {
            return this.countdown321Option_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFeatureConfigOrBuilder
        public int getGpsSupportOption() {
            return this.gpsSupportOption_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFeatureConfigOrBuilder
        public int getHrZonesVersion() {
            return this.hrZonesVersion_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFeatureConfigOrBuilder
        public boolean hasCalibrationDataType() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(ScreenMirrorFeatureConfig screenMirrorFeatureConfig) {
            return DEFAULT_INSTANCE.createBuilder(screenMirrorFeatureConfig);
        }

        public static ScreenMirrorFeatureConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorFeatureConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorFeatureConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorFeatureConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ScreenMirrorFeatureConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ScreenMirrorFeatureConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ScreenMirrorFeatureConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorFeatureConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ScreenMirrorFeatureConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ScreenMirrorFeatureConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ScreenMirrorFeatureConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorFeatureConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ScreenMirrorFeatureConfig parseFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorFeatureConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorFeatureConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorFeatureConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorFeatureConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ScreenMirrorFeatureConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ScreenMirrorFeatureConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorFeatureConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ScreenMirrorFeatureConfigOrBuilder extends MessageLiteOrBuilder {
        DataType getCalibrationDataType();

        int getCalibrationDataTypeValue();

        int getCalibrationSupportOption();

        int getCountdown321Option();

        int getGpsSupportOption();

        int getHrZonesVersion();

        boolean hasCalibrationDataType();
    }

    public static final class ScreenMirrorFullDataChunk extends GeneratedMessageLite<ScreenMirrorFullDataChunk, Builder> implements ScreenMirrorFullDataChunkOrBuilder {
        public static final int DATA_FIELD_NUMBER = 1;
        private static final ScreenMirrorFullDataChunk DEFAULT_INSTANCE;
        private static volatile Parser<ScreenMirrorFullDataChunk> PARSER;
        private Internal.ProtobufList<DataMultiCell> data_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<ScreenMirrorFullDataChunk, Builder> implements ScreenMirrorFullDataChunkOrBuilder {
            public Builder addAllData(Iterable<? extends DataMultiCell> iterable) {
                copyOnWrite();
                ((ScreenMirrorFullDataChunk) this.instance).addAllData(iterable);
                return this;
            }

            public Builder addData(DataMultiCell dataMultiCell) {
                copyOnWrite();
                ((ScreenMirrorFullDataChunk) this.instance).addData(dataMultiCell);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((ScreenMirrorFullDataChunk) this.instance).clearData();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFullDataChunkOrBuilder
            public DataMultiCell getData(int i) {
                return ((ScreenMirrorFullDataChunk) this.instance).getData(i);
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFullDataChunkOrBuilder
            public int getDataCount() {
                return ((ScreenMirrorFullDataChunk) this.instance).getDataCount();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFullDataChunkOrBuilder
            public List<DataMultiCell> getDataList() {
                return Collections.unmodifiableList(((ScreenMirrorFullDataChunk) this.instance).getDataList());
            }

            public Builder removeData(int i) {
                copyOnWrite();
                ((ScreenMirrorFullDataChunk) this.instance).removeData(i);
                return this;
            }

            public Builder setData(int i, DataMultiCell dataMultiCell) {
                copyOnWrite();
                ((ScreenMirrorFullDataChunk) this.instance).setData(i, dataMultiCell);
                return this;
            }

            private Builder() {
                super(ScreenMirrorFullDataChunk.DEFAULT_INSTANCE);
            }

            public Builder addData(int i, DataMultiCell dataMultiCell) {
                copyOnWrite();
                ((ScreenMirrorFullDataChunk) this.instance).addData(i, dataMultiCell);
                return this;
            }

            public Builder setData(int i, DataMultiCell.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorFullDataChunk) this.instance).setData(i, builder.build());
                return this;
            }

            public Builder addData(DataMultiCell.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorFullDataChunk) this.instance).addData(builder.build());
                return this;
            }

            public Builder addData(int i, DataMultiCell.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorFullDataChunk) this.instance).addData(i, builder.build());
                return this;
            }
        }

        static {
            ScreenMirrorFullDataChunk screenMirrorFullDataChunk = new ScreenMirrorFullDataChunk();
            DEFAULT_INSTANCE = screenMirrorFullDataChunk;
            GeneratedMessageLite.registerDefaultInstance(ScreenMirrorFullDataChunk.class, screenMirrorFullDataChunk);
        }

        private ScreenMirrorFullDataChunk() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllData(Iterable<? extends DataMultiCell> iterable) {
            ensureDataIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addData(DataMultiCell dataMultiCell) {
            dataMultiCell.getClass();
            ensureDataIsMutable();
            this.data_.add(dataMultiCell);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureDataIsMutable() {
            Internal.ProtobufList<DataMultiCell> protobufList = this.data_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static ScreenMirrorFullDataChunk getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ScreenMirrorFullDataChunk parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorFullDataChunk) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorFullDataChunk parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ScreenMirrorFullDataChunk) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ScreenMirrorFullDataChunk> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeData(int i) {
            ensureDataIsMutable();
            this.data_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(int i, DataMultiCell dataMultiCell) {
            dataMultiCell.getClass();
            ensureDataIsMutable();
            this.data_.set(i, dataMultiCell);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ScreenMirrorFullDataChunk();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", DataMultiCell.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ScreenMirrorFullDataChunk> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ScreenMirrorFullDataChunk.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFullDataChunkOrBuilder
        public DataMultiCell getData(int i) {
            return this.data_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFullDataChunkOrBuilder
        public int getDataCount() {
            return this.data_.size();
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorFullDataChunkOrBuilder
        public List<DataMultiCell> getDataList() {
            return this.data_;
        }

        public DataMultiCellOrBuilder getDataOrBuilder(int i) {
            return this.data_.get(i);
        }

        public List<? extends DataMultiCellOrBuilder> getDataOrBuilderList() {
            return this.data_;
        }

        public static Builder newBuilder(ScreenMirrorFullDataChunk screenMirrorFullDataChunk) {
            return DEFAULT_INSTANCE.createBuilder(screenMirrorFullDataChunk);
        }

        public static ScreenMirrorFullDataChunk parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorFullDataChunk) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorFullDataChunk parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorFullDataChunk) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ScreenMirrorFullDataChunk parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ScreenMirrorFullDataChunk) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addData(int i, DataMultiCell dataMultiCell) {
            dataMultiCell.getClass();
            ensureDataIsMutable();
            this.data_.add(i, dataMultiCell);
        }

        public static ScreenMirrorFullDataChunk parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorFullDataChunk) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ScreenMirrorFullDataChunk parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ScreenMirrorFullDataChunk) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ScreenMirrorFullDataChunk parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorFullDataChunk) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ScreenMirrorFullDataChunk parseFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorFullDataChunk) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorFullDataChunk parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorFullDataChunk) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorFullDataChunk parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ScreenMirrorFullDataChunk) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ScreenMirrorFullDataChunk parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorFullDataChunk) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ScreenMirrorFullDataChunkOrBuilder extends MessageLiteOrBuilder {
        DataMultiCell getData(int i);

        int getDataCount();

        List<DataMultiCell> getDataList();
    }

    public static final class ScreenMirrorGoalRemindNotify extends GeneratedMessageLite<ScreenMirrorGoalRemindNotify, Builder> implements ScreenMirrorGoalRemindNotifyOrBuilder {
        public static final int DATA_FIELD_NUMBER = 4;
        private static final ScreenMirrorGoalRemindNotify DEFAULT_INSTANCE;
        public static final int HEADER_FIELD_NUMBER = 1;
        private static volatile Parser<ScreenMirrorGoalRemindNotify> PARSER = null;
        public static final int REMIND_TYPE_FIELD_NUMBER = 3;
        public static final int SPORT_FIELD_NUMBER = 2;
        private int bitField0_;
        private DataCellArr data_;
        private ScreenMirrorHeader header_;
        private int remindType_;
        private ScreenMirrorSportInfo sport_;

        public static final class Builder extends GeneratedMessageLite.Builder<ScreenMirrorGoalRemindNotify, Builder> implements ScreenMirrorGoalRemindNotifyOrBuilder {
            public Builder clearData() {
                copyOnWrite();
                ((ScreenMirrorGoalRemindNotify) this.instance).clearData();
                return this;
            }

            public Builder clearHeader() {
                copyOnWrite();
                ((ScreenMirrorGoalRemindNotify) this.instance).clearHeader();
                return this;
            }

            public Builder clearRemindType() {
                copyOnWrite();
                ((ScreenMirrorGoalRemindNotify) this.instance).clearRemindType();
                return this;
            }

            public Builder clearSport() {
                copyOnWrite();
                ((ScreenMirrorGoalRemindNotify) this.instance).clearSport();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorGoalRemindNotifyOrBuilder
            public DataCellArr getData() {
                return ((ScreenMirrorGoalRemindNotify) this.instance).getData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorGoalRemindNotifyOrBuilder
            public ScreenMirrorHeader getHeader() {
                return ((ScreenMirrorGoalRemindNotify) this.instance).getHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorGoalRemindNotifyOrBuilder
            public ScreenMirrorGoalRemindType getRemindType() {
                return ((ScreenMirrorGoalRemindNotify) this.instance).getRemindType();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorGoalRemindNotifyOrBuilder
            public int getRemindTypeValue() {
                return ((ScreenMirrorGoalRemindNotify) this.instance).getRemindTypeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorGoalRemindNotifyOrBuilder
            public ScreenMirrorSportInfo getSport() {
                return ((ScreenMirrorGoalRemindNotify) this.instance).getSport();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorGoalRemindNotifyOrBuilder
            public boolean hasData() {
                return ((ScreenMirrorGoalRemindNotify) this.instance).hasData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorGoalRemindNotifyOrBuilder
            public boolean hasHeader() {
                return ((ScreenMirrorGoalRemindNotify) this.instance).hasHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorGoalRemindNotifyOrBuilder
            public boolean hasSport() {
                return ((ScreenMirrorGoalRemindNotify) this.instance).hasSport();
            }

            public Builder mergeData(DataCellArr dataCellArr) {
                copyOnWrite();
                ((ScreenMirrorGoalRemindNotify) this.instance).mergeData(dataCellArr);
                return this;
            }

            public Builder mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ScreenMirrorGoalRemindNotify) this.instance).mergeHeader(screenMirrorHeader);
                return this;
            }

            public Builder mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ScreenMirrorGoalRemindNotify) this.instance).mergeSport(screenMirrorSportInfo);
                return this;
            }

            public Builder setData(DataCellArr dataCellArr) {
                copyOnWrite();
                ((ScreenMirrorGoalRemindNotify) this.instance).setData(dataCellArr);
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ScreenMirrorGoalRemindNotify) this.instance).setHeader(screenMirrorHeader);
                return this;
            }

            public Builder setRemindType(ScreenMirrorGoalRemindType screenMirrorGoalRemindType) {
                copyOnWrite();
                ((ScreenMirrorGoalRemindNotify) this.instance).setRemindType(screenMirrorGoalRemindType);
                return this;
            }

            public Builder setRemindTypeValue(int i) {
                copyOnWrite();
                ((ScreenMirrorGoalRemindNotify) this.instance).setRemindTypeValue(i);
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ScreenMirrorGoalRemindNotify) this.instance).setSport(screenMirrorSportInfo);
                return this;
            }

            private Builder() {
                super(ScreenMirrorGoalRemindNotify.DEFAULT_INSTANCE);
            }

            public Builder setData(DataCellArr.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorGoalRemindNotify) this.instance).setData(builder.build());
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorGoalRemindNotify) this.instance).setHeader(builder.build());
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorGoalRemindNotify) this.instance).setSport(builder.build());
                return this;
            }
        }

        static {
            ScreenMirrorGoalRemindNotify screenMirrorGoalRemindNotify = new ScreenMirrorGoalRemindNotify();
            DEFAULT_INSTANCE = screenMirrorGoalRemindNotify;
            GeneratedMessageLite.registerDefaultInstance(ScreenMirrorGoalRemindNotify.class, screenMirrorGoalRemindNotify);
        }

        private ScreenMirrorGoalRemindNotify() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRemindType() {
            this.remindType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSport() {
            this.sport_ = null;
            this.bitField0_ &= -3;
        }

        public static ScreenMirrorGoalRemindNotify getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeData(DataCellArr dataCellArr) {
            dataCellArr.getClass();
            DataCellArr dataCellArr2 = this.data_;
            if (dataCellArr2 == null || dataCellArr2 == DataCellArr.getDefaultInstance()) {
                this.data_ = dataCellArr;
            } else {
                this.data_ = DataCellArr.newBuilder(this.data_).mergeFrom((DataCellArr.Builder) dataCellArr).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            ScreenMirrorHeader screenMirrorHeader2 = this.header_;
            if (screenMirrorHeader2 == null || screenMirrorHeader2 == ScreenMirrorHeader.getDefaultInstance()) {
                this.header_ = screenMirrorHeader;
            } else {
                this.header_ = ScreenMirrorHeader.newBuilder(this.header_).mergeFrom((ScreenMirrorHeader.Builder) screenMirrorHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            ScreenMirrorSportInfo screenMirrorSportInfo2 = this.sport_;
            if (screenMirrorSportInfo2 == null || screenMirrorSportInfo2 == ScreenMirrorSportInfo.getDefaultInstance()) {
                this.sport_ = screenMirrorSportInfo;
            } else {
                this.sport_ = ScreenMirrorSportInfo.newBuilder(this.sport_).mergeFrom((ScreenMirrorSportInfo.Builder) screenMirrorSportInfo).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ScreenMirrorGoalRemindNotify parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorGoalRemindNotify) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorGoalRemindNotify parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ScreenMirrorGoalRemindNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ScreenMirrorGoalRemindNotify> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(DataCellArr dataCellArr) {
            dataCellArr.getClass();
            this.data_ = dataCellArr;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            this.header_ = screenMirrorHeader;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRemindType(ScreenMirrorGoalRemindType screenMirrorGoalRemindType) {
            this.remindType_ = screenMirrorGoalRemindType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRemindTypeValue(int i) {
            this.remindType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            this.sport_ = screenMirrorSportInfo;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ScreenMirrorGoalRemindNotify();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\f\u0004ဉ\u0002", new Object[]{"bitField0_", "header_", "sport_", "remindType_", "data_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ScreenMirrorGoalRemindNotify> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ScreenMirrorGoalRemindNotify.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorGoalRemindNotifyOrBuilder
        public DataCellArr getData() {
            DataCellArr dataCellArr = this.data_;
            return dataCellArr == null ? DataCellArr.getDefaultInstance() : dataCellArr;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorGoalRemindNotifyOrBuilder
        public ScreenMirrorHeader getHeader() {
            ScreenMirrorHeader screenMirrorHeader = this.header_;
            return screenMirrorHeader == null ? ScreenMirrorHeader.getDefaultInstance() : screenMirrorHeader;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorGoalRemindNotifyOrBuilder
        public ScreenMirrorGoalRemindType getRemindType() {
            ScreenMirrorGoalRemindType screenMirrorGoalRemindTypeForNumber = ScreenMirrorGoalRemindType.forNumber(this.remindType_);
            return screenMirrorGoalRemindTypeForNumber == null ? ScreenMirrorGoalRemindType.UNRECOGNIZED : screenMirrorGoalRemindTypeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorGoalRemindNotifyOrBuilder
        public int getRemindTypeValue() {
            return this.remindType_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorGoalRemindNotifyOrBuilder
        public ScreenMirrorSportInfo getSport() {
            ScreenMirrorSportInfo screenMirrorSportInfo = this.sport_;
            return screenMirrorSportInfo == null ? ScreenMirrorSportInfo.getDefaultInstance() : screenMirrorSportInfo;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorGoalRemindNotifyOrBuilder
        public boolean hasData() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorGoalRemindNotifyOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorGoalRemindNotifyOrBuilder
        public boolean hasSport() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(ScreenMirrorGoalRemindNotify screenMirrorGoalRemindNotify) {
            return DEFAULT_INSTANCE.createBuilder(screenMirrorGoalRemindNotify);
        }

        public static ScreenMirrorGoalRemindNotify parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorGoalRemindNotify) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorGoalRemindNotify parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorGoalRemindNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ScreenMirrorGoalRemindNotify parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ScreenMirrorGoalRemindNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ScreenMirrorGoalRemindNotify parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorGoalRemindNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ScreenMirrorGoalRemindNotify parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ScreenMirrorGoalRemindNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ScreenMirrorGoalRemindNotify parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorGoalRemindNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ScreenMirrorGoalRemindNotify parseFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorGoalRemindNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorGoalRemindNotify parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorGoalRemindNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorGoalRemindNotify parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ScreenMirrorGoalRemindNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ScreenMirrorGoalRemindNotify parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorGoalRemindNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ScreenMirrorGoalRemindNotifyOrBuilder extends MessageLiteOrBuilder {
        DataCellArr getData();

        ScreenMirrorHeader getHeader();

        ScreenMirrorGoalRemindType getRemindType();

        int getRemindTypeValue();

        ScreenMirrorSportInfo getSport();

        boolean hasData();

        boolean hasHeader();

        boolean hasSport();
    }

    public enum ScreenMirrorGoalRemindType implements Internal.EnumLite {
        SCREEN_MIRROR_GOAL_REMIND_UNKNOWN(0),
        SCREEN_MIRROR_GOAL_REMIND_HALF_GOAL(1),
        SCREEN_MIRROR_GOAL_REMIND_COMPLETE_GOAL(2),
        UNRECOGNIZED(-1);

        public static final int SCREEN_MIRROR_GOAL_REMIND_COMPLETE_GOAL_VALUE = 2;
        public static final int SCREEN_MIRROR_GOAL_REMIND_HALF_GOAL_VALUE = 1;
        public static final int SCREEN_MIRROR_GOAL_REMIND_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<ScreenMirrorGoalRemindType> internalValueMap = new Internal.EnumLiteMap<ScreenMirrorGoalRemindType>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorGoalRemindType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ScreenMirrorGoalRemindType findValueByNumber(int i) {
                return ScreenMirrorGoalRemindType.forNumber(i);
            }
        };
        private final int value;

        public static final class ScreenMirrorGoalRemindTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ScreenMirrorGoalRemindTypeVerifier();

            private ScreenMirrorGoalRemindTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ScreenMirrorGoalRemindType.forNumber(i) != null;
            }
        }

        ScreenMirrorGoalRemindType(int i) {
            this.value = i;
        }

        public static ScreenMirrorGoalRemindType forNumber(int i) {
            if (i == 0) {
                return SCREEN_MIRROR_GOAL_REMIND_UNKNOWN;
            }
            if (i == 1) {
                return SCREEN_MIRROR_GOAL_REMIND_HALF_GOAL;
            }
            if (i != 2) {
                return null;
            }
            return SCREEN_MIRROR_GOAL_REMIND_COMPLETE_GOAL;
        }

        public static Internal.EnumLiteMap<ScreenMirrorGoalRemindType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ScreenMirrorGoalRemindTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ScreenMirrorGoalRemindType valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum ScreenMirrorGpsStatus implements Internal.EnumLite {
        SCREEN_MIRROR_GPS_STATUS_UNKNOWN(0),
        UNRECOGNIZED(-1);

        public static final int SCREEN_MIRROR_GPS_STATUS_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<ScreenMirrorGpsStatus> internalValueMap = new Internal.EnumLiteMap<ScreenMirrorGpsStatus>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorGpsStatus.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ScreenMirrorGpsStatus findValueByNumber(int i) {
                return ScreenMirrorGpsStatus.forNumber(i);
            }
        };
        private final int value;

        public static final class ScreenMirrorGpsStatusVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ScreenMirrorGpsStatusVerifier();

            private ScreenMirrorGpsStatusVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ScreenMirrorGpsStatus.forNumber(i) != null;
            }
        }

        ScreenMirrorGpsStatus(int i) {
            this.value = i;
        }

        public static ScreenMirrorGpsStatus forNumber(int i) {
            if (i != 0) {
                return null;
            }
            return SCREEN_MIRROR_GPS_STATUS_UNKNOWN;
        }

        public static Internal.EnumLiteMap<ScreenMirrorGpsStatus> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ScreenMirrorGpsStatusVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ScreenMirrorGpsStatus valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class ScreenMirrorHeader extends GeneratedMessageLite<ScreenMirrorHeader, Builder> implements ScreenMirrorHeaderOrBuilder {
        private static final ScreenMirrorHeader DEFAULT_INSTANCE;
        private static volatile Parser<ScreenMirrorHeader> PARSER = null;
        public static final int PROTOCOL_VERSION_FIELD_NUMBER = 1;
        public static final int SESSION_ID_FIELD_NUMBER = 2;
        public static final int TIMESTAMP_FIELD_NUMBER = 3;
        private int protocolVersion_;
        private int sessionId_;
        private int timestamp_;

        public static final class Builder extends GeneratedMessageLite.Builder<ScreenMirrorHeader, Builder> implements ScreenMirrorHeaderOrBuilder {
            public Builder clearProtocolVersion() {
                copyOnWrite();
                ((ScreenMirrorHeader) this.instance).clearProtocolVersion();
                return this;
            }

            public Builder clearSessionId() {
                copyOnWrite();
                ((ScreenMirrorHeader) this.instance).clearSessionId();
                return this;
            }

            public Builder clearTimestamp() {
                copyOnWrite();
                ((ScreenMirrorHeader) this.instance).clearTimestamp();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorHeaderOrBuilder
            public int getProtocolVersion() {
                return ((ScreenMirrorHeader) this.instance).getProtocolVersion();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorHeaderOrBuilder
            public int getSessionId() {
                return ((ScreenMirrorHeader) this.instance).getSessionId();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorHeaderOrBuilder
            public int getTimestamp() {
                return ((ScreenMirrorHeader) this.instance).getTimestamp();
            }

            public Builder setProtocolVersion(int i) {
                copyOnWrite();
                ((ScreenMirrorHeader) this.instance).setProtocolVersion(i);
                return this;
            }

            public Builder setSessionId(int i) {
                copyOnWrite();
                ((ScreenMirrorHeader) this.instance).setSessionId(i);
                return this;
            }

            public Builder setTimestamp(int i) {
                copyOnWrite();
                ((ScreenMirrorHeader) this.instance).setTimestamp(i);
                return this;
            }

            private Builder() {
                super(ScreenMirrorHeader.DEFAULT_INSTANCE);
            }
        }

        static {
            ScreenMirrorHeader screenMirrorHeader = new ScreenMirrorHeader();
            DEFAULT_INSTANCE = screenMirrorHeader;
            GeneratedMessageLite.registerDefaultInstance(ScreenMirrorHeader.class, screenMirrorHeader);
        }

        private ScreenMirrorHeader() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearProtocolVersion() {
            this.protocolVersion_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSessionId() {
            this.sessionId_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTimestamp() {
            this.timestamp_ = 0;
        }

        public static ScreenMirrorHeader getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ScreenMirrorHeader parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorHeader) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorHeader parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ScreenMirrorHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ScreenMirrorHeader> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProtocolVersion(int i) {
            this.protocolVersion_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionId(int i) {
            this.sessionId_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTimestamp(int i) {
            this.timestamp_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ScreenMirrorHeader();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\u000b", new Object[]{"protocolVersion_", "sessionId_", "timestamp_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ScreenMirrorHeader> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ScreenMirrorHeader.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorHeaderOrBuilder
        public int getProtocolVersion() {
            return this.protocolVersion_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorHeaderOrBuilder
        public int getSessionId() {
            return this.sessionId_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorHeaderOrBuilder
        public int getTimestamp() {
            return this.timestamp_;
        }

        public static Builder newBuilder(ScreenMirrorHeader screenMirrorHeader) {
            return DEFAULT_INSTANCE.createBuilder(screenMirrorHeader);
        }

        public static ScreenMirrorHeader parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorHeader) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorHeader parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ScreenMirrorHeader parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ScreenMirrorHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ScreenMirrorHeader parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ScreenMirrorHeader parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ScreenMirrorHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ScreenMirrorHeader parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ScreenMirrorHeader parseFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorHeader parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorHeader parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ScreenMirrorHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ScreenMirrorHeader parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ScreenMirrorHeaderOrBuilder extends MessageLiteOrBuilder {
        int getProtocolVersion();

        int getSessionId();

        int getTimestamp();
    }

    public enum ScreenMirrorLimit implements Internal.EnumLite {
        SCREEN_MIRROR_LIMIT_UNSPECIFIED(0),
        SCREEN_MIRROR_LIMIT_GOAL_CONFIG_MAX(5),
        SCREEN_MIRROR_LIMIT_DATA_CELL_ARR_MAX(20),
        SCREEN_MIRROR_LIMIT_DATA_TYPE_LIST_MAX(32),
        SCREEN_MIRROR_LIMIT_SPORT_NAME_BYTES_MAX(24),
        SCREEN_MIRROR_LIMIT_COURSE_NAME_BYTES_MAX(64),
        SCREEN_MIRROR_LIMIT_DATA_MULTI_CELL_VALUE_MAX(120),
        SCREEN_MIRROR_LIMIT_END_TINT_MESSAGE_BYTES_MAX(256),
        SCREEN_MIRROR_LIMIT_STATS_DATA_BYTES_MAX(SCREEN_MIRROR_LIMIT_STATS_DATA_BYTES_MAX_VALUE),
        UNRECOGNIZED(-1);

        public static final int SCREEN_MIRROR_LIMIT_COURSE_NAME_BYTES_MAX_VALUE = 64;
        public static final int SCREEN_MIRROR_LIMIT_DATA_CELL_ARR_MAX_VALUE = 20;
        public static final int SCREEN_MIRROR_LIMIT_DATA_MULTI_CELL_VALUE_MAX_VALUE = 120;
        public static final int SCREEN_MIRROR_LIMIT_DATA_TYPE_LIST_MAX_VALUE = 32;
        public static final int SCREEN_MIRROR_LIMIT_END_TINT_MESSAGE_BYTES_MAX_VALUE = 256;
        public static final int SCREEN_MIRROR_LIMIT_GOAL_CONFIG_MAX_VALUE = 5;
        public static final int SCREEN_MIRROR_LIMIT_SPORT_NAME_BYTES_MAX_VALUE = 24;
        public static final int SCREEN_MIRROR_LIMIT_STATS_DATA_BYTES_MAX_VALUE = 15360;
        public static final int SCREEN_MIRROR_LIMIT_UNSPECIFIED_VALUE = 0;
        private static final Internal.EnumLiteMap<ScreenMirrorLimit> internalValueMap = new Internal.EnumLiteMap<ScreenMirrorLimit>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorLimit.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ScreenMirrorLimit findValueByNumber(int i) {
                return ScreenMirrorLimit.forNumber(i);
            }
        };
        private final int value;

        public static final class ScreenMirrorLimitVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ScreenMirrorLimitVerifier();

            private ScreenMirrorLimitVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ScreenMirrorLimit.forNumber(i) != null;
            }
        }

        ScreenMirrorLimit(int i) {
            this.value = i;
        }

        public static ScreenMirrorLimit forNumber(int i) {
            if (i == 0) {
                return SCREEN_MIRROR_LIMIT_UNSPECIFIED;
            }
            if (i == 5) {
                return SCREEN_MIRROR_LIMIT_GOAL_CONFIG_MAX;
            }
            if (i == 20) {
                return SCREEN_MIRROR_LIMIT_DATA_CELL_ARR_MAX;
            }
            if (i == 24) {
                return SCREEN_MIRROR_LIMIT_SPORT_NAME_BYTES_MAX;
            }
            if (i == 32) {
                return SCREEN_MIRROR_LIMIT_DATA_TYPE_LIST_MAX;
            }
            if (i == 64) {
                return SCREEN_MIRROR_LIMIT_COURSE_NAME_BYTES_MAX;
            }
            if (i == 120) {
                return SCREEN_MIRROR_LIMIT_DATA_MULTI_CELL_VALUE_MAX;
            }
            if (i == 256) {
                return SCREEN_MIRROR_LIMIT_END_TINT_MESSAGE_BYTES_MAX;
            }
            if (i != 15360) {
                return null;
            }
            return SCREEN_MIRROR_LIMIT_STATS_DATA_BYTES_MAX;
        }

        public static Internal.EnumLiteMap<ScreenMirrorLimit> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ScreenMirrorLimitVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ScreenMirrorLimit valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum ScreenMirrorOperateSource implements Internal.EnumLite {
        SCREEN_MIRROR_SOURCE_UNKNOWN(0),
        SCREEN_MIRROR_SOURCE_AUTO(1),
        SCREEN_MIRROR_SOURCE_USER(2),
        SCREEN_MIRROR_SOURCE_APP(3),
        UNRECOGNIZED(-1);

        public static final int SCREEN_MIRROR_SOURCE_APP_VALUE = 3;
        public static final int SCREEN_MIRROR_SOURCE_AUTO_VALUE = 1;
        public static final int SCREEN_MIRROR_SOURCE_UNKNOWN_VALUE = 0;
        public static final int SCREEN_MIRROR_SOURCE_USER_VALUE = 2;
        private static final Internal.EnumLiteMap<ScreenMirrorOperateSource> internalValueMap = new Internal.EnumLiteMap<ScreenMirrorOperateSource>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorOperateSource.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ScreenMirrorOperateSource findValueByNumber(int i) {
                return ScreenMirrorOperateSource.forNumber(i);
            }
        };
        private final int value;

        public static final class ScreenMirrorOperateSourceVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ScreenMirrorOperateSourceVerifier();

            private ScreenMirrorOperateSourceVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ScreenMirrorOperateSource.forNumber(i) != null;
            }
        }

        ScreenMirrorOperateSource(int i) {
            this.value = i;
        }

        public static ScreenMirrorOperateSource forNumber(int i) {
            if (i == 0) {
                return SCREEN_MIRROR_SOURCE_UNKNOWN;
            }
            if (i == 1) {
                return SCREEN_MIRROR_SOURCE_AUTO;
            }
            if (i == 2) {
                return SCREEN_MIRROR_SOURCE_USER;
            }
            if (i != 3) {
                return null;
            }
            return SCREEN_MIRROR_SOURCE_APP;
        }

        public static Internal.EnumLiteMap<ScreenMirrorOperateSource> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ScreenMirrorOperateSourceVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ScreenMirrorOperateSource valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum ScreenMirrorReceiveState implements Internal.EnumLite {
        SCREEN_MIRROR_RECEIVE_STATE_UNKNOWN(0),
        SCREEN_MIRROR_RECEIVE_STATE_SUCCESS(1),
        SCREEN_MIRROR_RECEIVE_STATE_SEQ_ERROR(2),
        SCREEN_MIRROR_RECEIVE_STATE_UNSUPPORTED(3),
        SCREEN_MIRROR_RECEIVE_STATE_DATA_CLEARED(4),
        SCREEN_MIRROR_RECEIVE_STATE_INDEX_ERROR(5),
        SCREEN_MIRROR_RECEIVE_STATE_CRC_ERROR(6),
        SCREEN_MIRROR_RECEIVE_STATE_LENGTH_ERROR(7),
        UNRECOGNIZED(-1);

        public static final int SCREEN_MIRROR_RECEIVE_STATE_CRC_ERROR_VALUE = 6;
        public static final int SCREEN_MIRROR_RECEIVE_STATE_DATA_CLEARED_VALUE = 4;
        public static final int SCREEN_MIRROR_RECEIVE_STATE_INDEX_ERROR_VALUE = 5;
        public static final int SCREEN_MIRROR_RECEIVE_STATE_LENGTH_ERROR_VALUE = 7;
        public static final int SCREEN_MIRROR_RECEIVE_STATE_SEQ_ERROR_VALUE = 2;
        public static final int SCREEN_MIRROR_RECEIVE_STATE_SUCCESS_VALUE = 1;
        public static final int SCREEN_MIRROR_RECEIVE_STATE_UNKNOWN_VALUE = 0;
        public static final int SCREEN_MIRROR_RECEIVE_STATE_UNSUPPORTED_VALUE = 3;
        private static final Internal.EnumLiteMap<ScreenMirrorReceiveState> internalValueMap = new Internal.EnumLiteMap<ScreenMirrorReceiveState>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorReceiveState.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ScreenMirrorReceiveState findValueByNumber(int i) {
                return ScreenMirrorReceiveState.forNumber(i);
            }
        };
        private final int value;

        public static final class ScreenMirrorReceiveStateVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ScreenMirrorReceiveStateVerifier();

            private ScreenMirrorReceiveStateVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ScreenMirrorReceiveState.forNumber(i) != null;
            }
        }

        ScreenMirrorReceiveState(int i) {
            this.value = i;
        }

        public static ScreenMirrorReceiveState forNumber(int i) {
            switch (i) {
                case 0:
                    return SCREEN_MIRROR_RECEIVE_STATE_UNKNOWN;
                case 1:
                    return SCREEN_MIRROR_RECEIVE_STATE_SUCCESS;
                case 2:
                    return SCREEN_MIRROR_RECEIVE_STATE_SEQ_ERROR;
                case 3:
                    return SCREEN_MIRROR_RECEIVE_STATE_UNSUPPORTED;
                case 4:
                    return SCREEN_MIRROR_RECEIVE_STATE_DATA_CLEARED;
                case 5:
                    return SCREEN_MIRROR_RECEIVE_STATE_INDEX_ERROR;
                case 6:
                    return SCREEN_MIRROR_RECEIVE_STATE_CRC_ERROR;
                case 7:
                    return SCREEN_MIRROR_RECEIVE_STATE_LENGTH_ERROR;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<ScreenMirrorReceiveState> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ScreenMirrorReceiveStateVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ScreenMirrorReceiveState valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum ScreenMirrorRegisterAction implements Internal.EnumLite {
        SCREEN_MIRROR_REGISTER_ACTION_NONE(0),
        SCREEN_MIRROR_REGISTER_ACTION_REGISTER(1),
        SCREEN_MIRROR_REGISTER_ACTION_UNREGISTER(2),
        SCREEN_MIRROR_REGISTER_ACTION_UPDATE(3),
        SCREEN_MIRROR_REGISTER_TRANPORT_STATE_UPDATE(4),
        UNRECOGNIZED(-1);

        public static final int SCREEN_MIRROR_REGISTER_ACTION_NONE_VALUE = 0;
        public static final int SCREEN_MIRROR_REGISTER_ACTION_REGISTER_VALUE = 1;
        public static final int SCREEN_MIRROR_REGISTER_ACTION_UNREGISTER_VALUE = 2;
        public static final int SCREEN_MIRROR_REGISTER_ACTION_UPDATE_VALUE = 3;
        public static final int SCREEN_MIRROR_REGISTER_TRANPORT_STATE_UPDATE_VALUE = 4;
        private static final Internal.EnumLiteMap<ScreenMirrorRegisterAction> internalValueMap = new Internal.EnumLiteMap<ScreenMirrorRegisterAction>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterAction.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ScreenMirrorRegisterAction findValueByNumber(int i) {
                return ScreenMirrorRegisterAction.forNumber(i);
            }
        };
        private final int value;

        public static final class ScreenMirrorRegisterActionVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ScreenMirrorRegisterActionVerifier();

            private ScreenMirrorRegisterActionVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ScreenMirrorRegisterAction.forNumber(i) != null;
            }
        }

        ScreenMirrorRegisterAction(int i) {
            this.value = i;
        }

        public static ScreenMirrorRegisterAction forNumber(int i) {
            if (i == 0) {
                return SCREEN_MIRROR_REGISTER_ACTION_NONE;
            }
            if (i == 1) {
                return SCREEN_MIRROR_REGISTER_ACTION_REGISTER;
            }
            if (i == 2) {
                return SCREEN_MIRROR_REGISTER_ACTION_UNREGISTER;
            }
            if (i == 3) {
                return SCREEN_MIRROR_REGISTER_ACTION_UPDATE;
            }
            if (i != 4) {
                return null;
            }
            return SCREEN_MIRROR_REGISTER_TRANPORT_STATE_UPDATE;
        }

        public static Internal.EnumLiteMap<ScreenMirrorRegisterAction> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ScreenMirrorRegisterActionVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ScreenMirrorRegisterAction valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class ScreenMirrorRegisterParams extends GeneratedMessageLite<ScreenMirrorRegisterParams, Builder> implements ScreenMirrorRegisterParamsOrBuilder {
        private static final ScreenMirrorRegisterParams DEFAULT_INSTANCE;
        public static final int FULL_DATA_FIELD_NUMBER = 2;
        private static volatile Parser<ScreenMirrorRegisterParams> PARSER = null;
        public static final int REALTIME_DATA_FIELD_NUMBER = 1;
        public static final int TRANSPORT_STATE_FIELD_NUMBER = 3;
        private int bitField0_;
        private DataTypeList fullData_;
        private DataTypeList realtimeData_;
        private int transportState_;

        public static final class Builder extends GeneratedMessageLite.Builder<ScreenMirrorRegisterParams, Builder> implements ScreenMirrorRegisterParamsOrBuilder {
            public Builder clearFullData() {
                copyOnWrite();
                ((ScreenMirrorRegisterParams) this.instance).clearFullData();
                return this;
            }

            public Builder clearRealtimeData() {
                copyOnWrite();
                ((ScreenMirrorRegisterParams) this.instance).clearRealtimeData();
                return this;
            }

            public Builder clearTransportState() {
                copyOnWrite();
                ((ScreenMirrorRegisterParams) this.instance).clearTransportState();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterParamsOrBuilder
            public DataTypeList getFullData() {
                return ((ScreenMirrorRegisterParams) this.instance).getFullData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterParamsOrBuilder
            public DataTypeList getRealtimeData() {
                return ((ScreenMirrorRegisterParams) this.instance).getRealtimeData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterParamsOrBuilder
            public ScreenMirrorTransportState getTransportState() {
                return ((ScreenMirrorRegisterParams) this.instance).getTransportState();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterParamsOrBuilder
            public int getTransportStateValue() {
                return ((ScreenMirrorRegisterParams) this.instance).getTransportStateValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterParamsOrBuilder
            public boolean hasFullData() {
                return ((ScreenMirrorRegisterParams) this.instance).hasFullData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterParamsOrBuilder
            public boolean hasRealtimeData() {
                return ((ScreenMirrorRegisterParams) this.instance).hasRealtimeData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterParamsOrBuilder
            public boolean hasTransportState() {
                return ((ScreenMirrorRegisterParams) this.instance).hasTransportState();
            }

            public Builder mergeFullData(DataTypeList dataTypeList) {
                copyOnWrite();
                ((ScreenMirrorRegisterParams) this.instance).mergeFullData(dataTypeList);
                return this;
            }

            public Builder mergeRealtimeData(DataTypeList dataTypeList) {
                copyOnWrite();
                ((ScreenMirrorRegisterParams) this.instance).mergeRealtimeData(dataTypeList);
                return this;
            }

            public Builder setFullData(DataTypeList dataTypeList) {
                copyOnWrite();
                ((ScreenMirrorRegisterParams) this.instance).setFullData(dataTypeList);
                return this;
            }

            public Builder setRealtimeData(DataTypeList dataTypeList) {
                copyOnWrite();
                ((ScreenMirrorRegisterParams) this.instance).setRealtimeData(dataTypeList);
                return this;
            }

            public Builder setTransportState(ScreenMirrorTransportState screenMirrorTransportState) {
                copyOnWrite();
                ((ScreenMirrorRegisterParams) this.instance).setTransportState(screenMirrorTransportState);
                return this;
            }

            public Builder setTransportStateValue(int i) {
                copyOnWrite();
                ((ScreenMirrorRegisterParams) this.instance).setTransportStateValue(i);
                return this;
            }

            private Builder() {
                super(ScreenMirrorRegisterParams.DEFAULT_INSTANCE);
            }

            public Builder setFullData(DataTypeList.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorRegisterParams) this.instance).setFullData(builder.build());
                return this;
            }

            public Builder setRealtimeData(DataTypeList.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorRegisterParams) this.instance).setRealtimeData(builder.build());
                return this;
            }
        }

        static {
            ScreenMirrorRegisterParams screenMirrorRegisterParams = new ScreenMirrorRegisterParams();
            DEFAULT_INSTANCE = screenMirrorRegisterParams;
            GeneratedMessageLite.registerDefaultInstance(ScreenMirrorRegisterParams.class, screenMirrorRegisterParams);
        }

        private ScreenMirrorRegisterParams() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFullData() {
            this.fullData_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRealtimeData() {
            this.realtimeData_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTransportState() {
            this.bitField0_ &= -5;
            this.transportState_ = 0;
        }

        public static ScreenMirrorRegisterParams getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeFullData(DataTypeList dataTypeList) {
            dataTypeList.getClass();
            DataTypeList dataTypeList2 = this.fullData_;
            if (dataTypeList2 == null || dataTypeList2 == DataTypeList.getDefaultInstance()) {
                this.fullData_ = dataTypeList;
            } else {
                this.fullData_ = DataTypeList.newBuilder(this.fullData_).mergeFrom((DataTypeList.Builder) dataTypeList).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeRealtimeData(DataTypeList dataTypeList) {
            dataTypeList.getClass();
            DataTypeList dataTypeList2 = this.realtimeData_;
            if (dataTypeList2 == null || dataTypeList2 == DataTypeList.getDefaultInstance()) {
                this.realtimeData_ = dataTypeList;
            } else {
                this.realtimeData_ = DataTypeList.newBuilder(this.realtimeData_).mergeFrom((DataTypeList.Builder) dataTypeList).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ScreenMirrorRegisterParams parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorRegisterParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorRegisterParams parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ScreenMirrorRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ScreenMirrorRegisterParams> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFullData(DataTypeList dataTypeList) {
            dataTypeList.getClass();
            this.fullData_ = dataTypeList;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRealtimeData(DataTypeList dataTypeList) {
            dataTypeList.getClass();
            this.realtimeData_ = dataTypeList;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTransportState(ScreenMirrorTransportState screenMirrorTransportState) {
            this.transportState_ = screenMirrorTransportState.getNumber();
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTransportStateValue(int i) {
            this.bitField0_ |= 4;
            this.transportState_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ScreenMirrorRegisterParams();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဌ\u0002", new Object[]{"bitField0_", "realtimeData_", "fullData_", "transportState_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ScreenMirrorRegisterParams> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ScreenMirrorRegisterParams.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterParamsOrBuilder
        public DataTypeList getFullData() {
            DataTypeList dataTypeList = this.fullData_;
            return dataTypeList == null ? DataTypeList.getDefaultInstance() : dataTypeList;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterParamsOrBuilder
        public DataTypeList getRealtimeData() {
            DataTypeList dataTypeList = this.realtimeData_;
            return dataTypeList == null ? DataTypeList.getDefaultInstance() : dataTypeList;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterParamsOrBuilder
        public ScreenMirrorTransportState getTransportState() {
            ScreenMirrorTransportState screenMirrorTransportStateForNumber = ScreenMirrorTransportState.forNumber(this.transportState_);
            return screenMirrorTransportStateForNumber == null ? ScreenMirrorTransportState.UNRECOGNIZED : screenMirrorTransportStateForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterParamsOrBuilder
        public int getTransportStateValue() {
            return this.transportState_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterParamsOrBuilder
        public boolean hasFullData() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterParamsOrBuilder
        public boolean hasRealtimeData() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterParamsOrBuilder
        public boolean hasTransportState() {
            return (this.bitField0_ & 4) != 0;
        }

        public static Builder newBuilder(ScreenMirrorRegisterParams screenMirrorRegisterParams) {
            return DEFAULT_INSTANCE.createBuilder(screenMirrorRegisterParams);
        }

        public static ScreenMirrorRegisterParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorRegisterParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorRegisterParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ScreenMirrorRegisterParams parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ScreenMirrorRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ScreenMirrorRegisterParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ScreenMirrorRegisterParams parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ScreenMirrorRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ScreenMirrorRegisterParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ScreenMirrorRegisterParams parseFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorRegisterParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorRegisterParams parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ScreenMirrorRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ScreenMirrorRegisterParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ScreenMirrorRegisterParamsOrBuilder extends MessageLiteOrBuilder {
        DataTypeList getFullData();

        DataTypeList getRealtimeData();

        ScreenMirrorTransportState getTransportState();

        int getTransportStateValue();

        boolean hasFullData();

        boolean hasRealtimeData();

        boolean hasTransportState();
    }

    public static final class ScreenMirrorRegisterRequest extends GeneratedMessageLite<ScreenMirrorRegisterRequest, Builder> implements ScreenMirrorRegisterRequestOrBuilder {
        public static final int ACTION_FIELD_NUMBER = 2;
        private static final ScreenMirrorRegisterRequest DEFAULT_INSTANCE;
        public static final int HEADER_FIELD_NUMBER = 1;
        public static final int PARAMS_FIELD_NUMBER = 4;
        private static volatile Parser<ScreenMirrorRegisterRequest> PARSER = null;
        public static final int SPORT_FIELD_NUMBER = 3;
        private int action_;
        private int bitField0_;
        private ScreenMirrorHeader header_;
        private ScreenMirrorRegisterParams params_;
        private ScreenMirrorSportInfo sport_;

        public static final class Builder extends GeneratedMessageLite.Builder<ScreenMirrorRegisterRequest, Builder> implements ScreenMirrorRegisterRequestOrBuilder {
            public Builder clearAction() {
                copyOnWrite();
                ((ScreenMirrorRegisterRequest) this.instance).clearAction();
                return this;
            }

            public Builder clearHeader() {
                copyOnWrite();
                ((ScreenMirrorRegisterRequest) this.instance).clearHeader();
                return this;
            }

            public Builder clearParams() {
                copyOnWrite();
                ((ScreenMirrorRegisterRequest) this.instance).clearParams();
                return this;
            }

            public Builder clearSport() {
                copyOnWrite();
                ((ScreenMirrorRegisterRequest) this.instance).clearSport();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterRequestOrBuilder
            public ScreenMirrorRegisterAction getAction() {
                return ((ScreenMirrorRegisterRequest) this.instance).getAction();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterRequestOrBuilder
            public int getActionValue() {
                return ((ScreenMirrorRegisterRequest) this.instance).getActionValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterRequestOrBuilder
            public ScreenMirrorHeader getHeader() {
                return ((ScreenMirrorRegisterRequest) this.instance).getHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterRequestOrBuilder
            public ScreenMirrorRegisterParams getParams() {
                return ((ScreenMirrorRegisterRequest) this.instance).getParams();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterRequestOrBuilder
            public ScreenMirrorSportInfo getSport() {
                return ((ScreenMirrorRegisterRequest) this.instance).getSport();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterRequestOrBuilder
            public boolean hasHeader() {
                return ((ScreenMirrorRegisterRequest) this.instance).hasHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterRequestOrBuilder
            public boolean hasParams() {
                return ((ScreenMirrorRegisterRequest) this.instance).hasParams();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterRequestOrBuilder
            public boolean hasSport() {
                return ((ScreenMirrorRegisterRequest) this.instance).hasSport();
            }

            public Builder mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ScreenMirrorRegisterRequest) this.instance).mergeHeader(screenMirrorHeader);
                return this;
            }

            public Builder mergeParams(ScreenMirrorRegisterParams screenMirrorRegisterParams) {
                copyOnWrite();
                ((ScreenMirrorRegisterRequest) this.instance).mergeParams(screenMirrorRegisterParams);
                return this;
            }

            public Builder mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ScreenMirrorRegisterRequest) this.instance).mergeSport(screenMirrorSportInfo);
                return this;
            }

            public Builder setAction(ScreenMirrorRegisterAction screenMirrorRegisterAction) {
                copyOnWrite();
                ((ScreenMirrorRegisterRequest) this.instance).setAction(screenMirrorRegisterAction);
                return this;
            }

            public Builder setActionValue(int i) {
                copyOnWrite();
                ((ScreenMirrorRegisterRequest) this.instance).setActionValue(i);
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ScreenMirrorRegisterRequest) this.instance).setHeader(screenMirrorHeader);
                return this;
            }

            public Builder setParams(ScreenMirrorRegisterParams screenMirrorRegisterParams) {
                copyOnWrite();
                ((ScreenMirrorRegisterRequest) this.instance).setParams(screenMirrorRegisterParams);
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ScreenMirrorRegisterRequest) this.instance).setSport(screenMirrorSportInfo);
                return this;
            }

            private Builder() {
                super(ScreenMirrorRegisterRequest.DEFAULT_INSTANCE);
            }

            public Builder setHeader(ScreenMirrorHeader.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorRegisterRequest) this.instance).setHeader(builder.build());
                return this;
            }

            public Builder setParams(ScreenMirrorRegisterParams.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorRegisterRequest) this.instance).setParams(builder.build());
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorRegisterRequest) this.instance).setSport(builder.build());
                return this;
            }
        }

        static {
            ScreenMirrorRegisterRequest screenMirrorRegisterRequest = new ScreenMirrorRegisterRequest();
            DEFAULT_INSTANCE = screenMirrorRegisterRequest;
            GeneratedMessageLite.registerDefaultInstance(ScreenMirrorRegisterRequest.class, screenMirrorRegisterRequest);
        }

        private ScreenMirrorRegisterRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAction() {
            this.action_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearParams() {
            this.params_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSport() {
            this.sport_ = null;
            this.bitField0_ &= -3;
        }

        public static ScreenMirrorRegisterRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            ScreenMirrorHeader screenMirrorHeader2 = this.header_;
            if (screenMirrorHeader2 == null || screenMirrorHeader2 == ScreenMirrorHeader.getDefaultInstance()) {
                this.header_ = screenMirrorHeader;
            } else {
                this.header_ = ScreenMirrorHeader.newBuilder(this.header_).mergeFrom((ScreenMirrorHeader.Builder) screenMirrorHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeParams(ScreenMirrorRegisterParams screenMirrorRegisterParams) {
            screenMirrorRegisterParams.getClass();
            ScreenMirrorRegisterParams screenMirrorRegisterParams2 = this.params_;
            if (screenMirrorRegisterParams2 == null || screenMirrorRegisterParams2 == ScreenMirrorRegisterParams.getDefaultInstance()) {
                this.params_ = screenMirrorRegisterParams;
            } else {
                this.params_ = ScreenMirrorRegisterParams.newBuilder(this.params_).mergeFrom((ScreenMirrorRegisterParams.Builder) screenMirrorRegisterParams).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            ScreenMirrorSportInfo screenMirrorSportInfo2 = this.sport_;
            if (screenMirrorSportInfo2 == null || screenMirrorSportInfo2 == ScreenMirrorSportInfo.getDefaultInstance()) {
                this.sport_ = screenMirrorSportInfo;
            } else {
                this.sport_ = ScreenMirrorSportInfo.newBuilder(this.sport_).mergeFrom((ScreenMirrorSportInfo.Builder) screenMirrorSportInfo).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ScreenMirrorRegisterRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorRegisterRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorRegisterRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ScreenMirrorRegisterRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ScreenMirrorRegisterRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAction(ScreenMirrorRegisterAction screenMirrorRegisterAction) {
            this.action_ = screenMirrorRegisterAction.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActionValue(int i) {
            this.action_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            this.header_ = screenMirrorHeader;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setParams(ScreenMirrorRegisterParams screenMirrorRegisterParams) {
            screenMirrorRegisterParams.getClass();
            this.params_ = screenMirrorRegisterParams;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            this.sport_ = screenMirrorSportInfo;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ScreenMirrorRegisterRequest();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001\u0004ဉ\u0002", new Object[]{"bitField0_", "header_", "action_", "sport_", "params_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ScreenMirrorRegisterRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ScreenMirrorRegisterRequest.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterRequestOrBuilder
        public ScreenMirrorRegisterAction getAction() {
            ScreenMirrorRegisterAction screenMirrorRegisterActionForNumber = ScreenMirrorRegisterAction.forNumber(this.action_);
            return screenMirrorRegisterActionForNumber == null ? ScreenMirrorRegisterAction.UNRECOGNIZED : screenMirrorRegisterActionForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterRequestOrBuilder
        public int getActionValue() {
            return this.action_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterRequestOrBuilder
        public ScreenMirrorHeader getHeader() {
            ScreenMirrorHeader screenMirrorHeader = this.header_;
            return screenMirrorHeader == null ? ScreenMirrorHeader.getDefaultInstance() : screenMirrorHeader;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterRequestOrBuilder
        public ScreenMirrorRegisterParams getParams() {
            ScreenMirrorRegisterParams screenMirrorRegisterParams = this.params_;
            return screenMirrorRegisterParams == null ? ScreenMirrorRegisterParams.getDefaultInstance() : screenMirrorRegisterParams;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterRequestOrBuilder
        public ScreenMirrorSportInfo getSport() {
            ScreenMirrorSportInfo screenMirrorSportInfo = this.sport_;
            return screenMirrorSportInfo == null ? ScreenMirrorSportInfo.getDefaultInstance() : screenMirrorSportInfo;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterRequestOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterRequestOrBuilder
        public boolean hasParams() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterRequestOrBuilder
        public boolean hasSport() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(ScreenMirrorRegisterRequest screenMirrorRegisterRequest) {
            return DEFAULT_INSTANCE.createBuilder(screenMirrorRegisterRequest);
        }

        public static ScreenMirrorRegisterRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorRegisterRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorRegisterRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorRegisterRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ScreenMirrorRegisterRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ScreenMirrorRegisterRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ScreenMirrorRegisterRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorRegisterRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ScreenMirrorRegisterRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ScreenMirrorRegisterRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ScreenMirrorRegisterRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorRegisterRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ScreenMirrorRegisterRequest parseFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorRegisterRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorRegisterRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorRegisterRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorRegisterRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ScreenMirrorRegisterRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ScreenMirrorRegisterRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorRegisterRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ScreenMirrorRegisterRequestOrBuilder extends MessageLiteOrBuilder {
        ScreenMirrorRegisterAction getAction();

        int getActionValue();

        ScreenMirrorHeader getHeader();

        ScreenMirrorRegisterParams getParams();

        ScreenMirrorSportInfo getSport();

        boolean hasHeader();

        boolean hasParams();

        boolean hasSport();
    }

    public static final class ScreenMirrorRegisterResponse extends GeneratedMessageLite<ScreenMirrorRegisterResponse, Builder> implements ScreenMirrorRegisterResponseOrBuilder {
        public static final int ACTION_FIELD_NUMBER = 3;
        private static final ScreenMirrorRegisterResponse DEFAULT_INSTANCE;
        public static final int HEADER_FIELD_NUMBER = 1;
        private static volatile Parser<ScreenMirrorRegisterResponse> PARSER = null;
        public static final int RESULT_CODE_FIELD_NUMBER = 2;
        private int action_;
        private int bitField0_;
        private ScreenMirrorHeader header_;
        private int resultCode_;

        public static final class Builder extends GeneratedMessageLite.Builder<ScreenMirrorRegisterResponse, Builder> implements ScreenMirrorRegisterResponseOrBuilder {
            public Builder clearAction() {
                copyOnWrite();
                ((ScreenMirrorRegisterResponse) this.instance).clearAction();
                return this;
            }

            public Builder clearHeader() {
                copyOnWrite();
                ((ScreenMirrorRegisterResponse) this.instance).clearHeader();
                return this;
            }

            public Builder clearResultCode() {
                copyOnWrite();
                ((ScreenMirrorRegisterResponse) this.instance).clearResultCode();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterResponseOrBuilder
            public ScreenMirrorRegisterAction getAction() {
                return ((ScreenMirrorRegisterResponse) this.instance).getAction();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterResponseOrBuilder
            public int getActionValue() {
                return ((ScreenMirrorRegisterResponse) this.instance).getActionValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterResponseOrBuilder
            public ScreenMirrorHeader getHeader() {
                return ((ScreenMirrorRegisterResponse) this.instance).getHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterResponseOrBuilder
            public ScreenMirrorResultCode getResultCode() {
                return ((ScreenMirrorRegisterResponse) this.instance).getResultCode();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterResponseOrBuilder
            public int getResultCodeValue() {
                return ((ScreenMirrorRegisterResponse) this.instance).getResultCodeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterResponseOrBuilder
            public boolean hasHeader() {
                return ((ScreenMirrorRegisterResponse) this.instance).hasHeader();
            }

            public Builder mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ScreenMirrorRegisterResponse) this.instance).mergeHeader(screenMirrorHeader);
                return this;
            }

            public Builder setAction(ScreenMirrorRegisterAction screenMirrorRegisterAction) {
                copyOnWrite();
                ((ScreenMirrorRegisterResponse) this.instance).setAction(screenMirrorRegisterAction);
                return this;
            }

            public Builder setActionValue(int i) {
                copyOnWrite();
                ((ScreenMirrorRegisterResponse) this.instance).setActionValue(i);
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ScreenMirrorRegisterResponse) this.instance).setHeader(screenMirrorHeader);
                return this;
            }

            public Builder setResultCode(ScreenMirrorResultCode screenMirrorResultCode) {
                copyOnWrite();
                ((ScreenMirrorRegisterResponse) this.instance).setResultCode(screenMirrorResultCode);
                return this;
            }

            public Builder setResultCodeValue(int i) {
                copyOnWrite();
                ((ScreenMirrorRegisterResponse) this.instance).setResultCodeValue(i);
                return this;
            }

            private Builder() {
                super(ScreenMirrorRegisterResponse.DEFAULT_INSTANCE);
            }

            public Builder setHeader(ScreenMirrorHeader.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorRegisterResponse) this.instance).setHeader(builder.build());
                return this;
            }
        }

        static {
            ScreenMirrorRegisterResponse screenMirrorRegisterResponse = new ScreenMirrorRegisterResponse();
            DEFAULT_INSTANCE = screenMirrorRegisterResponse;
            GeneratedMessageLite.registerDefaultInstance(ScreenMirrorRegisterResponse.class, screenMirrorRegisterResponse);
        }

        private ScreenMirrorRegisterResponse() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAction() {
            this.action_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResultCode() {
            this.resultCode_ = 0;
        }

        public static ScreenMirrorRegisterResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            ScreenMirrorHeader screenMirrorHeader2 = this.header_;
            if (screenMirrorHeader2 == null || screenMirrorHeader2 == ScreenMirrorHeader.getDefaultInstance()) {
                this.header_ = screenMirrorHeader;
            } else {
                this.header_ = ScreenMirrorHeader.newBuilder(this.header_).mergeFrom((ScreenMirrorHeader.Builder) screenMirrorHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ScreenMirrorRegisterResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorRegisterResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorRegisterResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ScreenMirrorRegisterResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ScreenMirrorRegisterResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAction(ScreenMirrorRegisterAction screenMirrorRegisterAction) {
            this.action_ = screenMirrorRegisterAction.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActionValue(int i) {
            this.action_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            this.header_ = screenMirrorHeader;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResultCode(ScreenMirrorResultCode screenMirrorResultCode) {
            this.resultCode_ = screenMirrorResultCode.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResultCodeValue(int i) {
            this.resultCode_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ScreenMirrorRegisterResponse();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\f", new Object[]{"bitField0_", "header_", "resultCode_", "action_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ScreenMirrorRegisterResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ScreenMirrorRegisterResponse.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterResponseOrBuilder
        public ScreenMirrorRegisterAction getAction() {
            ScreenMirrorRegisterAction screenMirrorRegisterActionForNumber = ScreenMirrorRegisterAction.forNumber(this.action_);
            return screenMirrorRegisterActionForNumber == null ? ScreenMirrorRegisterAction.UNRECOGNIZED : screenMirrorRegisterActionForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterResponseOrBuilder
        public int getActionValue() {
            return this.action_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterResponseOrBuilder
        public ScreenMirrorHeader getHeader() {
            ScreenMirrorHeader screenMirrorHeader = this.header_;
            return screenMirrorHeader == null ? ScreenMirrorHeader.getDefaultInstance() : screenMirrorHeader;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterResponseOrBuilder
        public ScreenMirrorResultCode getResultCode() {
            ScreenMirrorResultCode screenMirrorResultCodeForNumber = ScreenMirrorResultCode.forNumber(this.resultCode_);
            return screenMirrorResultCodeForNumber == null ? ScreenMirrorResultCode.UNRECOGNIZED : screenMirrorResultCodeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterResponseOrBuilder
        public int getResultCodeValue() {
            return this.resultCode_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorRegisterResponseOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(ScreenMirrorRegisterResponse screenMirrorRegisterResponse) {
            return DEFAULT_INSTANCE.createBuilder(screenMirrorRegisterResponse);
        }

        public static ScreenMirrorRegisterResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorRegisterResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorRegisterResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorRegisterResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ScreenMirrorRegisterResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ScreenMirrorRegisterResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ScreenMirrorRegisterResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorRegisterResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ScreenMirrorRegisterResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ScreenMirrorRegisterResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ScreenMirrorRegisterResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorRegisterResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ScreenMirrorRegisterResponse parseFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorRegisterResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorRegisterResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorRegisterResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorRegisterResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ScreenMirrorRegisterResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ScreenMirrorRegisterResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorRegisterResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ScreenMirrorRegisterResponseOrBuilder extends MessageLiteOrBuilder {
        ScreenMirrorRegisterAction getAction();

        int getActionValue();

        ScreenMirrorHeader getHeader();

        ScreenMirrorResultCode getResultCode();

        int getResultCodeValue();

        boolean hasHeader();
    }

    public enum ScreenMirrorResultCode implements Internal.EnumLite {
        SCREEN_MIRROR_RESULT_NONE(0),
        SCREEN_MIRROR_RESULT_SUCCESS(100000),
        SCREEN_MIRROR_RESULT_FAILED(SCREEN_MIRROR_RESULT_FAILED_VALUE),
        SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT(SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT_VALUE),
        SCREEN_MIRROR_RESULT_INVALID_PARAM(SCREEN_MIRROR_RESULT_INVALID_PARAM_VALUE),
        SCREEN_MIRROR_RESULT_UNSUPPORTED(SCREEN_MIRROR_RESULT_UNSUPPORTED_VALUE),
        SCREEN_MIRROR_RESULT_SESSION_MISMATCH(100005),
        SCREEN_MIRROR_RESULT_CRC_ERROR(SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE),
        SCREEN_MIRROR_RESULT_BUSY(SCREEN_MIRROR_RESULT_BUSY_VALUE),
        SCREEN_MIRROR_RESULT_SPORT_RUNNING(SCREEN_MIRROR_RESULT_SPORT_RUNNING_VALUE),
        SCREEN_MIRROR_RESULT_START_FAILED(SCREEN_MIRROR_RESULT_START_FAILED_VALUE),
        SCREEN_MIRROR_RESULT_NO_PERMISSION(SCREEN_MIRROR_RESULT_NO_PERMISSION_VALUE),
        SCREEN_MIRROR_RESULT_NO_RESPONSE(SCREEN_MIRROR_RESULT_NO_RESPONSE_VALUE),
        SCREEN_MIRROR_RESULT_TIMEOUT(SCREEN_MIRROR_RESULT_TIMEOUT_VALUE),
        SCREEN_MIRROR_RESULT_REMOTE_REJECTED(SCREEN_MIRROR_RESULT_REMOTE_REJECTED_VALUE),
        UNRECOGNIZED(-1);

        public static final int SCREEN_MIRROR_RESULT_BUSY_VALUE = 100007;
        public static final int SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE = 100006;
        public static final int SCREEN_MIRROR_RESULT_FAILED_VALUE = 100001;
        public static final int SCREEN_MIRROR_RESULT_INVALID_PARAM_VALUE = 100003;
        public static final int SCREEN_MIRROR_RESULT_NONE_VALUE = 0;
        public static final int SCREEN_MIRROR_RESULT_NO_PERMISSION_VALUE = 100010;
        public static final int SCREEN_MIRROR_RESULT_NO_RESPONSE_VALUE = 100011;
        public static final int SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT_VALUE = 100002;
        public static final int SCREEN_MIRROR_RESULT_REMOTE_REJECTED_VALUE = 100013;
        public static final int SCREEN_MIRROR_RESULT_SESSION_MISMATCH_VALUE = 100005;
        public static final int SCREEN_MIRROR_RESULT_SPORT_RUNNING_VALUE = 100008;
        public static final int SCREEN_MIRROR_RESULT_START_FAILED_VALUE = 100009;
        public static final int SCREEN_MIRROR_RESULT_SUCCESS_VALUE = 100000;
        public static final int SCREEN_MIRROR_RESULT_TIMEOUT_VALUE = 100012;
        public static final int SCREEN_MIRROR_RESULT_UNSUPPORTED_VALUE = 100004;
        private static final Internal.EnumLiteMap<ScreenMirrorResultCode> internalValueMap = new Internal.EnumLiteMap<ScreenMirrorResultCode>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorResultCode.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ScreenMirrorResultCode findValueByNumber(int i) {
                return ScreenMirrorResultCode.forNumber(i);
            }
        };
        private final int value;

        public static final class ScreenMirrorResultCodeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ScreenMirrorResultCodeVerifier();

            private ScreenMirrorResultCodeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ScreenMirrorResultCode.forNumber(i) != null;
            }
        }

        ScreenMirrorResultCode(int i) {
            this.value = i;
        }

        public static ScreenMirrorResultCode forNumber(int i) {
            if (i == 0) {
                return SCREEN_MIRROR_RESULT_NONE;
            }
            switch (i) {
                case 100000:
                    return SCREEN_MIRROR_RESULT_SUCCESS;
                case SCREEN_MIRROR_RESULT_FAILED_VALUE:
                    return SCREEN_MIRROR_RESULT_FAILED;
                case SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT_VALUE:
                    return SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT;
                case SCREEN_MIRROR_RESULT_INVALID_PARAM_VALUE:
                    return SCREEN_MIRROR_RESULT_INVALID_PARAM;
                case SCREEN_MIRROR_RESULT_UNSUPPORTED_VALUE:
                    return SCREEN_MIRROR_RESULT_UNSUPPORTED;
                case 100005:
                    return SCREEN_MIRROR_RESULT_SESSION_MISMATCH;
                case SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE:
                    return SCREEN_MIRROR_RESULT_CRC_ERROR;
                case SCREEN_MIRROR_RESULT_BUSY_VALUE:
                    return SCREEN_MIRROR_RESULT_BUSY;
                case SCREEN_MIRROR_RESULT_SPORT_RUNNING_VALUE:
                    return SCREEN_MIRROR_RESULT_SPORT_RUNNING;
                case SCREEN_MIRROR_RESULT_START_FAILED_VALUE:
                    return SCREEN_MIRROR_RESULT_START_FAILED;
                case SCREEN_MIRROR_RESULT_NO_PERMISSION_VALUE:
                    return SCREEN_MIRROR_RESULT_NO_PERMISSION;
                case SCREEN_MIRROR_RESULT_NO_RESPONSE_VALUE:
                    return SCREEN_MIRROR_RESULT_NO_RESPONSE;
                case SCREEN_MIRROR_RESULT_TIMEOUT_VALUE:
                    return SCREEN_MIRROR_RESULT_TIMEOUT;
                case SCREEN_MIRROR_RESULT_REMOTE_REJECTED_VALUE:
                    return SCREEN_MIRROR_RESULT_REMOTE_REJECTED;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<ScreenMirrorResultCode> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ScreenMirrorResultCodeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ScreenMirrorResultCode valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum ScreenMirrorResultDataStatus implements Internal.EnumLite {
        SCREEN_MIRROR_RESULT_DATA_IMPERFECT(0),
        SCREEN_MIRROR_RESULT_DATA_COMPLETE(1),
        UNRECOGNIZED(-1);

        public static final int SCREEN_MIRROR_RESULT_DATA_COMPLETE_VALUE = 1;
        public static final int SCREEN_MIRROR_RESULT_DATA_IMPERFECT_VALUE = 0;
        private static final Internal.EnumLiteMap<ScreenMirrorResultDataStatus> internalValueMap = new Internal.EnumLiteMap<ScreenMirrorResultDataStatus>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorResultDataStatus.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ScreenMirrorResultDataStatus findValueByNumber(int i) {
                return ScreenMirrorResultDataStatus.forNumber(i);
            }
        };
        private final int value;

        public static final class ScreenMirrorResultDataStatusVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ScreenMirrorResultDataStatusVerifier();

            private ScreenMirrorResultDataStatusVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ScreenMirrorResultDataStatus.forNumber(i) != null;
            }
        }

        ScreenMirrorResultDataStatus(int i) {
            this.value = i;
        }

        public static ScreenMirrorResultDataStatus forNumber(int i) {
            if (i == 0) {
                return SCREEN_MIRROR_RESULT_DATA_IMPERFECT;
            }
            if (i != 1) {
                return null;
            }
            return SCREEN_MIRROR_RESULT_DATA_COMPLETE;
        }

        public static Internal.EnumLiteMap<ScreenMirrorResultDataStatus> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ScreenMirrorResultDataStatusVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ScreenMirrorResultDataStatus valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum ScreenMirrorResultStage implements Internal.EnumLite {
        SCREEN_MIRROR_RESULT_STAGE_UNKNOWN(0),
        SCREEN_MIRROR_RESULT_STAGE_PRE_END(1),
        SCREEN_MIRROR_RESULT_STAGE_FINAL_END(2),
        UNRECOGNIZED(-1);

        public static final int SCREEN_MIRROR_RESULT_STAGE_FINAL_END_VALUE = 2;
        public static final int SCREEN_MIRROR_RESULT_STAGE_PRE_END_VALUE = 1;
        public static final int SCREEN_MIRROR_RESULT_STAGE_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<ScreenMirrorResultStage> internalValueMap = new Internal.EnumLiteMap<ScreenMirrorResultStage>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorResultStage.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ScreenMirrorResultStage findValueByNumber(int i) {
                return ScreenMirrorResultStage.forNumber(i);
            }
        };
        private final int value;

        public static final class ScreenMirrorResultStageVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ScreenMirrorResultStageVerifier();

            private ScreenMirrorResultStageVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ScreenMirrorResultStage.forNumber(i) != null;
            }
        }

        ScreenMirrorResultStage(int i) {
            this.value = i;
        }

        public static ScreenMirrorResultStage forNumber(int i) {
            if (i == 0) {
                return SCREEN_MIRROR_RESULT_STAGE_UNKNOWN;
            }
            if (i == 1) {
                return SCREEN_MIRROR_RESULT_STAGE_PRE_END;
            }
            if (i != 2) {
                return null;
            }
            return SCREEN_MIRROR_RESULT_STAGE_FINAL_END;
        }

        public static Internal.EnumLiteMap<ScreenMirrorResultStage> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ScreenMirrorResultStageVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ScreenMirrorResultStage valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum ScreenMirrorServiceId implements Internal.EnumLite {
        SCREEN_MIRROR_SERVICE_ID_UNKNOWN(0),
        SCREEN_MIRROR_SERVICE_ID_SPORT_CAST(45),
        UNRECOGNIZED(-1);

        public static final int SCREEN_MIRROR_SERVICE_ID_SPORT_CAST_VALUE = 45;
        public static final int SCREEN_MIRROR_SERVICE_ID_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<ScreenMirrorServiceId> internalValueMap = new Internal.EnumLiteMap<ScreenMirrorServiceId>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorServiceId.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ScreenMirrorServiceId findValueByNumber(int i) {
                return ScreenMirrorServiceId.forNumber(i);
            }
        };
        private final int value;

        public static final class ScreenMirrorServiceIdVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ScreenMirrorServiceIdVerifier();

            private ScreenMirrorServiceIdVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ScreenMirrorServiceId.forNumber(i) != null;
            }
        }

        ScreenMirrorServiceId(int i) {
            this.value = i;
        }

        public static ScreenMirrorServiceId forNumber(int i) {
            if (i == 0) {
                return SCREEN_MIRROR_SERVICE_ID_UNKNOWN;
            }
            if (i != 45) {
                return null;
            }
            return SCREEN_MIRROR_SERVICE_ID_SPORT_CAST;
        }

        public static Internal.EnumLiteMap<ScreenMirrorServiceId> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ScreenMirrorServiceIdVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ScreenMirrorServiceId valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class ScreenMirrorSportInfo extends GeneratedMessageLite<ScreenMirrorSportInfo, Builder> implements ScreenMirrorSportInfoOrBuilder {
        private static final ScreenMirrorSportInfo DEFAULT_INSTANCE;
        private static volatile Parser<ScreenMirrorSportInfo> PARSER = null;
        public static final int SOURCE_FIELD_NUMBER = 4;
        public static final int SPORT_DURATION_FIELD_NUMBER = 5;
        public static final int SPORT_NAME_FIELD_NUMBER = 3;
        public static final int SPORT_TYPE_FIELD_NUMBER = 1;
        private int bitField0_;
        private int source_;
        private int sportDuration_;
        private String sportName_ = "";
        private int sportType_;

        public static final class Builder extends GeneratedMessageLite.Builder<ScreenMirrorSportInfo, Builder> implements ScreenMirrorSportInfoOrBuilder {
            public Builder clearSource() {
                copyOnWrite();
                ((ScreenMirrorSportInfo) this.instance).clearSource();
                return this;
            }

            public Builder clearSportDuration() {
                copyOnWrite();
                ((ScreenMirrorSportInfo) this.instance).clearSportDuration();
                return this;
            }

            public Builder clearSportName() {
                copyOnWrite();
                ((ScreenMirrorSportInfo) this.instance).clearSportName();
                return this;
            }

            public Builder clearSportType() {
                copyOnWrite();
                ((ScreenMirrorSportInfo) this.instance).clearSportType();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportInfoOrBuilder
            public ScreenMirrorSportSource getSource() {
                return ((ScreenMirrorSportInfo) this.instance).getSource();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportInfoOrBuilder
            public int getSourceValue() {
                return ((ScreenMirrorSportInfo) this.instance).getSourceValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportInfoOrBuilder
            public int getSportDuration() {
                return ((ScreenMirrorSportInfo) this.instance).getSportDuration();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportInfoOrBuilder
            public String getSportName() {
                return ((ScreenMirrorSportInfo) this.instance).getSportName();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportInfoOrBuilder
            public ByteString getSportNameBytes() {
                return ((ScreenMirrorSportInfo) this.instance).getSportNameBytes();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportInfoOrBuilder
            public OPPO_SPORT_TYPE getSportType() {
                return ((ScreenMirrorSportInfo) this.instance).getSportType();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportInfoOrBuilder
            public int getSportTypeValue() {
                return ((ScreenMirrorSportInfo) this.instance).getSportTypeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportInfoOrBuilder
            public boolean hasSportDuration() {
                return ((ScreenMirrorSportInfo) this.instance).hasSportDuration();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportInfoOrBuilder
            public boolean hasSportName() {
                return ((ScreenMirrorSportInfo) this.instance).hasSportName();
            }

            public Builder setSource(ScreenMirrorSportSource screenMirrorSportSource) {
                copyOnWrite();
                ((ScreenMirrorSportInfo) this.instance).setSource(screenMirrorSportSource);
                return this;
            }

            public Builder setSourceValue(int i) {
                copyOnWrite();
                ((ScreenMirrorSportInfo) this.instance).setSourceValue(i);
                return this;
            }

            public Builder setSportDuration(int i) {
                copyOnWrite();
                ((ScreenMirrorSportInfo) this.instance).setSportDuration(i);
                return this;
            }

            public Builder setSportName(String str) {
                copyOnWrite();
                ((ScreenMirrorSportInfo) this.instance).setSportName(str);
                return this;
            }

            public Builder setSportNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((ScreenMirrorSportInfo) this.instance).setSportNameBytes(byteString);
                return this;
            }

            public Builder setSportType(OPPO_SPORT_TYPE oppo_sport_type) {
                copyOnWrite();
                ((ScreenMirrorSportInfo) this.instance).setSportType(oppo_sport_type);
                return this;
            }

            public Builder setSportTypeValue(int i) {
                copyOnWrite();
                ((ScreenMirrorSportInfo) this.instance).setSportTypeValue(i);
                return this;
            }

            private Builder() {
                super(ScreenMirrorSportInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            ScreenMirrorSportInfo screenMirrorSportInfo = new ScreenMirrorSportInfo();
            DEFAULT_INSTANCE = screenMirrorSportInfo;
            GeneratedMessageLite.registerDefaultInstance(ScreenMirrorSportInfo.class, screenMirrorSportInfo);
        }

        private ScreenMirrorSportInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSource() {
            this.source_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSportDuration() {
            this.bitField0_ &= -3;
            this.sportDuration_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSportName() {
            this.bitField0_ &= -2;
            this.sportName_ = getDefaultInstance().getSportName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSportType() {
            this.sportType_ = 0;
        }

        public static ScreenMirrorSportInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ScreenMirrorSportInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorSportInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorSportInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ScreenMirrorSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ScreenMirrorSportInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSource(ScreenMirrorSportSource screenMirrorSportSource) {
            this.source_ = screenMirrorSportSource.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSourceValue(int i) {
            this.source_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSportDuration(int i) {
            this.bitField0_ |= 2;
            this.sportDuration_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSportName(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.sportName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSportNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.sportName_ = byteString.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSportType(OPPO_SPORT_TYPE oppo_sport_type) {
            this.sportType_ = oppo_sport_type.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSportTypeValue(int i) {
            this.sportType_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ScreenMirrorSportInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001\f\u0003ለ\u0000\u0004\f\u0005ဋ\u0001", new Object[]{"bitField0_", "sportType_", "sportName_", "source_", "sportDuration_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ScreenMirrorSportInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ScreenMirrorSportInfo.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportInfoOrBuilder
        public ScreenMirrorSportSource getSource() {
            ScreenMirrorSportSource screenMirrorSportSourceForNumber = ScreenMirrorSportSource.forNumber(this.source_);
            return screenMirrorSportSourceForNumber == null ? ScreenMirrorSportSource.UNRECOGNIZED : screenMirrorSportSourceForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportInfoOrBuilder
        public int getSourceValue() {
            return this.source_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportInfoOrBuilder
        public int getSportDuration() {
            return this.sportDuration_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportInfoOrBuilder
        public String getSportName() {
            return this.sportName_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportInfoOrBuilder
        public ByteString getSportNameBytes() {
            return ByteString.copyFromUtf8(this.sportName_);
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportInfoOrBuilder
        public OPPO_SPORT_TYPE getSportType() {
            OPPO_SPORT_TYPE oppo_sport_typeForNumber = OPPO_SPORT_TYPE.forNumber(this.sportType_);
            return oppo_sport_typeForNumber == null ? OPPO_SPORT_TYPE.UNRECOGNIZED : oppo_sport_typeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportInfoOrBuilder
        public int getSportTypeValue() {
            return this.sportType_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportInfoOrBuilder
        public boolean hasSportDuration() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportInfoOrBuilder
        public boolean hasSportName() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(ScreenMirrorSportInfo screenMirrorSportInfo) {
            return DEFAULT_INSTANCE.createBuilder(screenMirrorSportInfo);
        }

        public static ScreenMirrorSportInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorSportInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorSportInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ScreenMirrorSportInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ScreenMirrorSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ScreenMirrorSportInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ScreenMirrorSportInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ScreenMirrorSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ScreenMirrorSportInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ScreenMirrorSportInfo parseFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorSportInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorSportInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ScreenMirrorSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ScreenMirrorSportInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorSportInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ScreenMirrorSportInfoOrBuilder extends MessageLiteOrBuilder {
        ScreenMirrorSportSource getSource();

        int getSourceValue();

        int getSportDuration();

        String getSportName();

        ByteString getSportNameBytes();

        OPPO_SPORT_TYPE getSportType();

        int getSportTypeValue();

        boolean hasSportDuration();

        boolean hasSportName();
    }

    public enum ScreenMirrorSportSource implements Internal.EnumLite {
        SCREEN_MIRROR_SPORT_SOURCE_UNKNOWN(0),
        SCREEN_MIRROR_SPORT_SOURCE_WATCH(1),
        SCREEN_MIRROR_SPORT_SOURCE_PHONE(2),
        SCREEN_MIRROR_SPORT_SOURCE_SECONDARY_PHONE(3),
        SCREEN_MIRROR_SPORT_SOURCE_TABLET(4),
        SCREEN_MIRROR_SPORT_SOURCE_OTHER(5),
        UNRECOGNIZED(-1);

        public static final int SCREEN_MIRROR_SPORT_SOURCE_OTHER_VALUE = 5;
        public static final int SCREEN_MIRROR_SPORT_SOURCE_PHONE_VALUE = 2;
        public static final int SCREEN_MIRROR_SPORT_SOURCE_SECONDARY_PHONE_VALUE = 3;
        public static final int SCREEN_MIRROR_SPORT_SOURCE_TABLET_VALUE = 4;
        public static final int SCREEN_MIRROR_SPORT_SOURCE_UNKNOWN_VALUE = 0;
        public static final int SCREEN_MIRROR_SPORT_SOURCE_WATCH_VALUE = 1;
        private static final Internal.EnumLiteMap<ScreenMirrorSportSource> internalValueMap = new Internal.EnumLiteMap<ScreenMirrorSportSource>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSportSource.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ScreenMirrorSportSource findValueByNumber(int i) {
                return ScreenMirrorSportSource.forNumber(i);
            }
        };
        private final int value;

        public static final class ScreenMirrorSportSourceVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ScreenMirrorSportSourceVerifier();

            private ScreenMirrorSportSourceVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ScreenMirrorSportSource.forNumber(i) != null;
            }
        }

        ScreenMirrorSportSource(int i) {
            this.value = i;
        }

        public static ScreenMirrorSportSource forNumber(int i) {
            if (i == 0) {
                return SCREEN_MIRROR_SPORT_SOURCE_UNKNOWN;
            }
            if (i == 1) {
                return SCREEN_MIRROR_SPORT_SOURCE_WATCH;
            }
            if (i == 2) {
                return SCREEN_MIRROR_SPORT_SOURCE_PHONE;
            }
            if (i == 3) {
                return SCREEN_MIRROR_SPORT_SOURCE_SECONDARY_PHONE;
            }
            if (i == 4) {
                return SCREEN_MIRROR_SPORT_SOURCE_TABLET;
            }
            if (i != 5) {
                return null;
            }
            return SCREEN_MIRROR_SPORT_SOURCE_OTHER;
        }

        public static Internal.EnumLiteMap<ScreenMirrorSportSource> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ScreenMirrorSportSourceVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ScreenMirrorSportSource valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class ScreenMirrorStatusNotify extends GeneratedMessageLite<ScreenMirrorStatusNotify, Builder> implements ScreenMirrorStatusNotifyOrBuilder {
        public static final int BASE_INFO_FIELD_NUMBER = 4;
        public static final int CAST_STATE_FIELD_NUMBER = 6;
        private static final ScreenMirrorStatusNotify DEFAULT_INSTANCE;
        public static final int END_CONFIRM_DECISION_FIELD_NUMBER = 8;
        public static final int END_REJECT_REASON_FIELD_NUMBER = 7;
        public static final int FEATURE_CONFIG_FIELD_NUMBER = 5;
        public static final int HEADER_FIELD_NUMBER = 1;
        public static final int OPERATE_SOURCE_FIELD_NUMBER = 9;
        private static volatile Parser<ScreenMirrorStatusNotify> PARSER = null;
        public static final int SPORT_FIELD_NUMBER = 2;
        public static final int STATUS_FIELD_NUMBER = 3;
        private ScreenMirrorBaseSportInfo baseInfo_;
        private int bitField0_;
        private int castState_;
        private int endConfirmDecision_;
        private DetailReasonCode endRejectReason_;
        private ScreenMirrorFeatureConfig featureConfig_;
        private ScreenMirrorHeader header_;
        private int operateSource_;
        private ScreenMirrorSportInfo sport_;
        private int status_;

        public static final class Builder extends GeneratedMessageLite.Builder<ScreenMirrorStatusNotify, Builder> implements ScreenMirrorStatusNotifyOrBuilder {
            public Builder clearBaseInfo() {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).clearBaseInfo();
                return this;
            }

            public Builder clearCastState() {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).clearCastState();
                return this;
            }

            public Builder clearEndConfirmDecision() {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).clearEndConfirmDecision();
                return this;
            }

            public Builder clearEndRejectReason() {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).clearEndRejectReason();
                return this;
            }

            public Builder clearFeatureConfig() {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).clearFeatureConfig();
                return this;
            }

            public Builder clearHeader() {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).clearHeader();
                return this;
            }

            public Builder clearOperateSource() {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).clearOperateSource();
                return this;
            }

            public Builder clearSport() {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).clearSport();
                return this;
            }

            public Builder clearStatus() {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).clearStatus();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public ScreenMirrorBaseSportInfo getBaseInfo() {
                return ((ScreenMirrorStatusNotify) this.instance).getBaseInfo();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public ScreenMirrorCastState getCastState() {
                return ((ScreenMirrorStatusNotify) this.instance).getCastState();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public int getCastStateValue() {
                return ((ScreenMirrorStatusNotify) this.instance).getCastStateValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public ExerciseEndConfirmDecision getEndConfirmDecision() {
                return ((ScreenMirrorStatusNotify) this.instance).getEndConfirmDecision();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public int getEndConfirmDecisionValue() {
                return ((ScreenMirrorStatusNotify) this.instance).getEndConfirmDecisionValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public DetailReasonCode getEndRejectReason() {
                return ((ScreenMirrorStatusNotify) this.instance).getEndRejectReason();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public ScreenMirrorFeatureConfig getFeatureConfig() {
                return ((ScreenMirrorStatusNotify) this.instance).getFeatureConfig();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public ScreenMirrorHeader getHeader() {
                return ((ScreenMirrorStatusNotify) this.instance).getHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public ScreenMirrorOperateSource getOperateSource() {
                return ((ScreenMirrorStatusNotify) this.instance).getOperateSource();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public int getOperateSourceValue() {
                return ((ScreenMirrorStatusNotify) this.instance).getOperateSourceValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public ScreenMirrorSportInfo getSport() {
                return ((ScreenMirrorStatusNotify) this.instance).getSport();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public ExerciseMCUState getStatus() {
                return ((ScreenMirrorStatusNotify) this.instance).getStatus();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public int getStatusValue() {
                return ((ScreenMirrorStatusNotify) this.instance).getStatusValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public boolean hasBaseInfo() {
                return ((ScreenMirrorStatusNotify) this.instance).hasBaseInfo();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public boolean hasCastState() {
                return ((ScreenMirrorStatusNotify) this.instance).hasCastState();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public boolean hasEndConfirmDecision() {
                return ((ScreenMirrorStatusNotify) this.instance).hasEndConfirmDecision();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public boolean hasEndRejectReason() {
                return ((ScreenMirrorStatusNotify) this.instance).hasEndRejectReason();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public boolean hasFeatureConfig() {
                return ((ScreenMirrorStatusNotify) this.instance).hasFeatureConfig();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public boolean hasHeader() {
                return ((ScreenMirrorStatusNotify) this.instance).hasHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public boolean hasOperateSource() {
                return ((ScreenMirrorStatusNotify) this.instance).hasOperateSource();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
            public boolean hasSport() {
                return ((ScreenMirrorStatusNotify) this.instance).hasSport();
            }

            public Builder mergeBaseInfo(ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).mergeBaseInfo(screenMirrorBaseSportInfo);
                return this;
            }

            public Builder mergeEndRejectReason(DetailReasonCode detailReasonCode) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).mergeEndRejectReason(detailReasonCode);
                return this;
            }

            public Builder mergeFeatureConfig(ScreenMirrorFeatureConfig screenMirrorFeatureConfig) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).mergeFeatureConfig(screenMirrorFeatureConfig);
                return this;
            }

            public Builder mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).mergeHeader(screenMirrorHeader);
                return this;
            }

            public Builder mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).mergeSport(screenMirrorSportInfo);
                return this;
            }

            public Builder setBaseInfo(ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).setBaseInfo(screenMirrorBaseSportInfo);
                return this;
            }

            public Builder setCastState(ScreenMirrorCastState screenMirrorCastState) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).setCastState(screenMirrorCastState);
                return this;
            }

            public Builder setCastStateValue(int i) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).setCastStateValue(i);
                return this;
            }

            public Builder setEndConfirmDecision(ExerciseEndConfirmDecision exerciseEndConfirmDecision) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).setEndConfirmDecision(exerciseEndConfirmDecision);
                return this;
            }

            public Builder setEndConfirmDecisionValue(int i) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).setEndConfirmDecisionValue(i);
                return this;
            }

            public Builder setEndRejectReason(DetailReasonCode detailReasonCode) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).setEndRejectReason(detailReasonCode);
                return this;
            }

            public Builder setFeatureConfig(ScreenMirrorFeatureConfig screenMirrorFeatureConfig) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).setFeatureConfig(screenMirrorFeatureConfig);
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).setHeader(screenMirrorHeader);
                return this;
            }

            public Builder setOperateSource(ScreenMirrorOperateSource screenMirrorOperateSource) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).setOperateSource(screenMirrorOperateSource);
                return this;
            }

            public Builder setOperateSourceValue(int i) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).setOperateSourceValue(i);
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).setSport(screenMirrorSportInfo);
                return this;
            }

            public Builder setStatus(ExerciseMCUState exerciseMCUState) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).setStatus(exerciseMCUState);
                return this;
            }

            public Builder setStatusValue(int i) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).setStatusValue(i);
                return this;
            }

            private Builder() {
                super(ScreenMirrorStatusNotify.DEFAULT_INSTANCE);
            }

            public Builder setBaseInfo(ScreenMirrorBaseSportInfo.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).setBaseInfo(builder.build());
                return this;
            }

            public Builder setEndRejectReason(DetailReasonCode.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).setEndRejectReason(builder.build());
                return this;
            }

            public Builder setFeatureConfig(ScreenMirrorFeatureConfig.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).setFeatureConfig(builder.build());
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).setHeader(builder.build());
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo.Builder builder) {
                copyOnWrite();
                ((ScreenMirrorStatusNotify) this.instance).setSport(builder.build());
                return this;
            }
        }

        static {
            ScreenMirrorStatusNotify screenMirrorStatusNotify = new ScreenMirrorStatusNotify();
            DEFAULT_INSTANCE = screenMirrorStatusNotify;
            GeneratedMessageLite.registerDefaultInstance(ScreenMirrorStatusNotify.class, screenMirrorStatusNotify);
        }

        private ScreenMirrorStatusNotify() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBaseInfo() {
            this.baseInfo_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCastState() {
            this.bitField0_ &= -17;
            this.castState_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEndConfirmDecision() {
            this.bitField0_ &= -65;
            this.endConfirmDecision_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEndRejectReason() {
            this.endRejectReason_ = null;
            this.bitField0_ &= -33;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFeatureConfig() {
            this.featureConfig_ = null;
            this.bitField0_ &= -9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOperateSource() {
            this.bitField0_ &= -129;
            this.operateSource_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSport() {
            this.sport_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStatus() {
            this.status_ = 0;
        }

        public static ScreenMirrorStatusNotify getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeBaseInfo(ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo) {
            screenMirrorBaseSportInfo.getClass();
            ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo2 = this.baseInfo_;
            if (screenMirrorBaseSportInfo2 == null || screenMirrorBaseSportInfo2 == ScreenMirrorBaseSportInfo.getDefaultInstance()) {
                this.baseInfo_ = screenMirrorBaseSportInfo;
            } else {
                this.baseInfo_ = ScreenMirrorBaseSportInfo.newBuilder(this.baseInfo_).mergeFrom((ScreenMirrorBaseSportInfo.Builder) screenMirrorBaseSportInfo).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeEndRejectReason(DetailReasonCode detailReasonCode) {
            detailReasonCode.getClass();
            DetailReasonCode detailReasonCode2 = this.endRejectReason_;
            if (detailReasonCode2 == null || detailReasonCode2 == DetailReasonCode.getDefaultInstance()) {
                this.endRejectReason_ = detailReasonCode;
            } else {
                this.endRejectReason_ = DetailReasonCode.newBuilder(this.endRejectReason_).mergeFrom((DetailReasonCode.Builder) detailReasonCode).buildPartial();
            }
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeFeatureConfig(ScreenMirrorFeatureConfig screenMirrorFeatureConfig) {
            screenMirrorFeatureConfig.getClass();
            ScreenMirrorFeatureConfig screenMirrorFeatureConfig2 = this.featureConfig_;
            if (screenMirrorFeatureConfig2 == null || screenMirrorFeatureConfig2 == ScreenMirrorFeatureConfig.getDefaultInstance()) {
                this.featureConfig_ = screenMirrorFeatureConfig;
            } else {
                this.featureConfig_ = ScreenMirrorFeatureConfig.newBuilder(this.featureConfig_).mergeFrom((ScreenMirrorFeatureConfig.Builder) screenMirrorFeatureConfig).buildPartial();
            }
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            ScreenMirrorHeader screenMirrorHeader2 = this.header_;
            if (screenMirrorHeader2 == null || screenMirrorHeader2 == ScreenMirrorHeader.getDefaultInstance()) {
                this.header_ = screenMirrorHeader;
            } else {
                this.header_ = ScreenMirrorHeader.newBuilder(this.header_).mergeFrom((ScreenMirrorHeader.Builder) screenMirrorHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            ScreenMirrorSportInfo screenMirrorSportInfo2 = this.sport_;
            if (screenMirrorSportInfo2 == null || screenMirrorSportInfo2 == ScreenMirrorSportInfo.getDefaultInstance()) {
                this.sport_ = screenMirrorSportInfo;
            } else {
                this.sport_ = ScreenMirrorSportInfo.newBuilder(this.sport_).mergeFrom((ScreenMirrorSportInfo.Builder) screenMirrorSportInfo).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ScreenMirrorStatusNotify parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorStatusNotify) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorStatusNotify parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ScreenMirrorStatusNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ScreenMirrorStatusNotify> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseInfo(ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo) {
            screenMirrorBaseSportInfo.getClass();
            this.baseInfo_ = screenMirrorBaseSportInfo;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCastState(ScreenMirrorCastState screenMirrorCastState) {
            this.castState_ = screenMirrorCastState.getNumber();
            this.bitField0_ |= 16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCastStateValue(int i) {
            this.bitField0_ |= 16;
            this.castState_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEndConfirmDecision(ExerciseEndConfirmDecision exerciseEndConfirmDecision) {
            this.endConfirmDecision_ = exerciseEndConfirmDecision.getNumber();
            this.bitField0_ |= 64;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEndConfirmDecisionValue(int i) {
            this.bitField0_ |= 64;
            this.endConfirmDecision_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEndRejectReason(DetailReasonCode detailReasonCode) {
            detailReasonCode.getClass();
            this.endRejectReason_ = detailReasonCode;
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeatureConfig(ScreenMirrorFeatureConfig screenMirrorFeatureConfig) {
            screenMirrorFeatureConfig.getClass();
            this.featureConfig_ = screenMirrorFeatureConfig;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            this.header_ = screenMirrorHeader;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOperateSource(ScreenMirrorOperateSource screenMirrorOperateSource) {
            this.operateSource_ = screenMirrorOperateSource.getNumber();
            this.bitField0_ |= 128;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOperateSourceValue(int i) {
            this.bitField0_ |= 128;
            this.operateSource_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            this.sport_ = screenMirrorSportInfo;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatus(ExerciseMCUState exerciseMCUState) {
            this.status_ = exerciseMCUState.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatusValue(int i) {
            this.status_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ScreenMirrorStatusNotify();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\f\u0004ဉ\u0002\u0005ဉ\u0003\u0006ဌ\u0004\u0007ဉ\u0005\bဌ\u0006\tဌ\u0007", new Object[]{"bitField0_", "header_", "sport_", "status_", "baseInfo_", "featureConfig_", "castState_", "endRejectReason_", "endConfirmDecision_", "operateSource_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ScreenMirrorStatusNotify> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ScreenMirrorStatusNotify.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public ScreenMirrorBaseSportInfo getBaseInfo() {
            ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo = this.baseInfo_;
            return screenMirrorBaseSportInfo == null ? ScreenMirrorBaseSportInfo.getDefaultInstance() : screenMirrorBaseSportInfo;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public ScreenMirrorCastState getCastState() {
            ScreenMirrorCastState screenMirrorCastStateForNumber = ScreenMirrorCastState.forNumber(this.castState_);
            return screenMirrorCastStateForNumber == null ? ScreenMirrorCastState.UNRECOGNIZED : screenMirrorCastStateForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public int getCastStateValue() {
            return this.castState_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public ExerciseEndConfirmDecision getEndConfirmDecision() {
            ExerciseEndConfirmDecision exerciseEndConfirmDecisionForNumber = ExerciseEndConfirmDecision.forNumber(this.endConfirmDecision_);
            return exerciseEndConfirmDecisionForNumber == null ? ExerciseEndConfirmDecision.UNRECOGNIZED : exerciseEndConfirmDecisionForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public int getEndConfirmDecisionValue() {
            return this.endConfirmDecision_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public DetailReasonCode getEndRejectReason() {
            DetailReasonCode detailReasonCode = this.endRejectReason_;
            return detailReasonCode == null ? DetailReasonCode.getDefaultInstance() : detailReasonCode;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public ScreenMirrorFeatureConfig getFeatureConfig() {
            ScreenMirrorFeatureConfig screenMirrorFeatureConfig = this.featureConfig_;
            return screenMirrorFeatureConfig == null ? ScreenMirrorFeatureConfig.getDefaultInstance() : screenMirrorFeatureConfig;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public ScreenMirrorHeader getHeader() {
            ScreenMirrorHeader screenMirrorHeader = this.header_;
            return screenMirrorHeader == null ? ScreenMirrorHeader.getDefaultInstance() : screenMirrorHeader;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public ScreenMirrorOperateSource getOperateSource() {
            ScreenMirrorOperateSource screenMirrorOperateSourceForNumber = ScreenMirrorOperateSource.forNumber(this.operateSource_);
            return screenMirrorOperateSourceForNumber == null ? ScreenMirrorOperateSource.UNRECOGNIZED : screenMirrorOperateSourceForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public int getOperateSourceValue() {
            return this.operateSource_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public ScreenMirrorSportInfo getSport() {
            ScreenMirrorSportInfo screenMirrorSportInfo = this.sport_;
            return screenMirrorSportInfo == null ? ScreenMirrorSportInfo.getDefaultInstance() : screenMirrorSportInfo;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public ExerciseMCUState getStatus() {
            ExerciseMCUState exerciseMCUStateForNumber = ExerciseMCUState.forNumber(this.status_);
            return exerciseMCUStateForNumber == null ? ExerciseMCUState.UNRECOGNIZED : exerciseMCUStateForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public int getStatusValue() {
            return this.status_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public boolean hasBaseInfo() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public boolean hasCastState() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public boolean hasEndConfirmDecision() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public boolean hasEndRejectReason() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public boolean hasFeatureConfig() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public boolean hasOperateSource() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorStatusNotifyOrBuilder
        public boolean hasSport() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(ScreenMirrorStatusNotify screenMirrorStatusNotify) {
            return DEFAULT_INSTANCE.createBuilder(screenMirrorStatusNotify);
        }

        public static ScreenMirrorStatusNotify parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorStatusNotify) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorStatusNotify parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorStatusNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ScreenMirrorStatusNotify parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ScreenMirrorStatusNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ScreenMirrorStatusNotify parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorStatusNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ScreenMirrorStatusNotify parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ScreenMirrorStatusNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ScreenMirrorStatusNotify parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorStatusNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ScreenMirrorStatusNotify parseFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorStatusNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorStatusNotify parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorStatusNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorStatusNotify parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ScreenMirrorStatusNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ScreenMirrorStatusNotify parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorStatusNotify) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ScreenMirrorStatusNotifyOrBuilder extends MessageLiteOrBuilder {
        ScreenMirrorBaseSportInfo getBaseInfo();

        ScreenMirrorCastState getCastState();

        int getCastStateValue();

        ExerciseEndConfirmDecision getEndConfirmDecision();

        int getEndConfirmDecisionValue();

        DetailReasonCode getEndRejectReason();

        ScreenMirrorFeatureConfig getFeatureConfig();

        ScreenMirrorHeader getHeader();

        ScreenMirrorOperateSource getOperateSource();

        int getOperateSourceValue();

        ScreenMirrorSportInfo getSport();

        ExerciseMCUState getStatus();

        int getStatusValue();

        boolean hasBaseInfo();

        boolean hasCastState();

        boolean hasEndConfirmDecision();

        boolean hasEndRejectReason();

        boolean hasFeatureConfig();

        boolean hasHeader();

        boolean hasOperateSource();

        boolean hasSport();
    }

    public enum ScreenMirrorSyncOperatorType implements Internal.EnumLite {
        SCREEN_MIRROR_SYNC_OPERATOR_UNKNOWN(0),
        SCREEN_MIRROR_SYNC_OPERATOR_APPEND(1),
        SCREEN_MIRROR_SYNC_OPERATOR_MODIFY(2),
        SCREEN_MIRROR_SYNC_OPERATOR_DELETE(3),
        UNRECOGNIZED(-1);

        public static final int SCREEN_MIRROR_SYNC_OPERATOR_APPEND_VALUE = 1;
        public static final int SCREEN_MIRROR_SYNC_OPERATOR_DELETE_VALUE = 3;
        public static final int SCREEN_MIRROR_SYNC_OPERATOR_MODIFY_VALUE = 2;
        public static final int SCREEN_MIRROR_SYNC_OPERATOR_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<ScreenMirrorSyncOperatorType> internalValueMap = new Internal.EnumLiteMap<ScreenMirrorSyncOperatorType>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSyncOperatorType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ScreenMirrorSyncOperatorType findValueByNumber(int i) {
                return ScreenMirrorSyncOperatorType.forNumber(i);
            }
        };
        private final int value;

        public static final class ScreenMirrorSyncOperatorTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ScreenMirrorSyncOperatorTypeVerifier();

            private ScreenMirrorSyncOperatorTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ScreenMirrorSyncOperatorType.forNumber(i) != null;
            }
        }

        ScreenMirrorSyncOperatorType(int i) {
            this.value = i;
        }

        public static ScreenMirrorSyncOperatorType forNumber(int i) {
            if (i == 0) {
                return SCREEN_MIRROR_SYNC_OPERATOR_UNKNOWN;
            }
            if (i == 1) {
                return SCREEN_MIRROR_SYNC_OPERATOR_APPEND;
            }
            if (i == 2) {
                return SCREEN_MIRROR_SYNC_OPERATOR_MODIFY;
            }
            if (i != 3) {
                return null;
            }
            return SCREEN_MIRROR_SYNC_OPERATOR_DELETE;
        }

        public static Internal.EnumLiteMap<ScreenMirrorSyncOperatorType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ScreenMirrorSyncOperatorTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ScreenMirrorSyncOperatorType valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum ScreenMirrorSyncStatus implements Internal.EnumLite {
        SCREEN_MIRROR_SYNC_STATUS_IMPERFECT(0),
        SCREEN_MIRROR_SYNC_STATUS_COMPLETE(1),
        SCREEN_MIRROR_SYNC_STATUS_END_STAGE(2),
        UNRECOGNIZED(-1);

        public static final int SCREEN_MIRROR_SYNC_STATUS_COMPLETE_VALUE = 1;
        public static final int SCREEN_MIRROR_SYNC_STATUS_END_STAGE_VALUE = 2;
        public static final int SCREEN_MIRROR_SYNC_STATUS_IMPERFECT_VALUE = 0;
        private static final Internal.EnumLiteMap<ScreenMirrorSyncStatus> internalValueMap = new Internal.EnumLiteMap<ScreenMirrorSyncStatus>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorSyncStatus.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ScreenMirrorSyncStatus findValueByNumber(int i) {
                return ScreenMirrorSyncStatus.forNumber(i);
            }
        };
        private final int value;

        public static final class ScreenMirrorSyncStatusVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ScreenMirrorSyncStatusVerifier();

            private ScreenMirrorSyncStatusVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ScreenMirrorSyncStatus.forNumber(i) != null;
            }
        }

        ScreenMirrorSyncStatus(int i) {
            this.value = i;
        }

        public static ScreenMirrorSyncStatus forNumber(int i) {
            if (i == 0) {
                return SCREEN_MIRROR_SYNC_STATUS_IMPERFECT;
            }
            if (i == 1) {
                return SCREEN_MIRROR_SYNC_STATUS_COMPLETE;
            }
            if (i != 2) {
                return null;
            }
            return SCREEN_MIRROR_SYNC_STATUS_END_STAGE;
        }

        public static Internal.EnumLiteMap<ScreenMirrorSyncStatus> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ScreenMirrorSyncStatusVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ScreenMirrorSyncStatus valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum ScreenMirrorTransportState implements Internal.EnumLite {
        SCREEN_MIRROR_TRANPORT_UNKNOWN(0),
        SCREEN_MIRROR_TRANPORT_PAUSE(1),
        SCREEN_MIRROR_TRANPORT_RESUME(2),
        UNRECOGNIZED(-1);

        public static final int SCREEN_MIRROR_TRANPORT_PAUSE_VALUE = 1;
        public static final int SCREEN_MIRROR_TRANPORT_RESUME_VALUE = 2;
        public static final int SCREEN_MIRROR_TRANPORT_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<ScreenMirrorTransportState> internalValueMap = new Internal.EnumLiteMap<ScreenMirrorTransportState>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorTransportState.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ScreenMirrorTransportState findValueByNumber(int i) {
                return ScreenMirrorTransportState.forNumber(i);
            }
        };
        private final int value;

        public static final class ScreenMirrorTransportStateVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ScreenMirrorTransportStateVerifier();

            private ScreenMirrorTransportStateVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ScreenMirrorTransportState.forNumber(i) != null;
            }
        }

        ScreenMirrorTransportState(int i) {
            this.value = i;
        }

        public static ScreenMirrorTransportState forNumber(int i) {
            if (i == 0) {
                return SCREEN_MIRROR_TRANPORT_UNKNOWN;
            }
            if (i == 1) {
                return SCREEN_MIRROR_TRANPORT_PAUSE;
            }
            if (i != 2) {
                return null;
            }
            return SCREEN_MIRROR_TRANPORT_RESUME;
        }

        public static Internal.EnumLiteMap<ScreenMirrorTransportState> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ScreenMirrorTransportStateVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ScreenMirrorTransportState valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class ScreenMirrorZoneRange extends GeneratedMessageLite<ScreenMirrorZoneRange, Builder> implements ScreenMirrorZoneRangeOrBuilder {
        private static final ScreenMirrorZoneRange DEFAULT_INSTANCE;
        public static final int LOWER_FIELD_NUMBER = 2;
        private static volatile Parser<ScreenMirrorZoneRange> PARSER = null;
        public static final int UPPER_FIELD_NUMBER = 3;
        public static final int ZONE_ID_FIELD_NUMBER = 1;
        private int lower_;
        private int upper_;
        private int zoneId_;

        public static final class Builder extends GeneratedMessageLite.Builder<ScreenMirrorZoneRange, Builder> implements ScreenMirrorZoneRangeOrBuilder {
            public Builder clearLower() {
                copyOnWrite();
                ((ScreenMirrorZoneRange) this.instance).clearLower();
                return this;
            }

            public Builder clearUpper() {
                copyOnWrite();
                ((ScreenMirrorZoneRange) this.instance).clearUpper();
                return this;
            }

            public Builder clearZoneId() {
                copyOnWrite();
                ((ScreenMirrorZoneRange) this.instance).clearZoneId();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorZoneRangeOrBuilder
            public int getLower() {
                return ((ScreenMirrorZoneRange) this.instance).getLower();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorZoneRangeOrBuilder
            public int getUpper() {
                return ((ScreenMirrorZoneRange) this.instance).getUpper();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorZoneRangeOrBuilder
            public int getZoneId() {
                return ((ScreenMirrorZoneRange) this.instance).getZoneId();
            }

            public Builder setLower(int i) {
                copyOnWrite();
                ((ScreenMirrorZoneRange) this.instance).setLower(i);
                return this;
            }

            public Builder setUpper(int i) {
                copyOnWrite();
                ((ScreenMirrorZoneRange) this.instance).setUpper(i);
                return this;
            }

            public Builder setZoneId(int i) {
                copyOnWrite();
                ((ScreenMirrorZoneRange) this.instance).setZoneId(i);
                return this;
            }

            private Builder() {
                super(ScreenMirrorZoneRange.DEFAULT_INSTANCE);
            }
        }

        static {
            ScreenMirrorZoneRange screenMirrorZoneRange = new ScreenMirrorZoneRange();
            DEFAULT_INSTANCE = screenMirrorZoneRange;
            GeneratedMessageLite.registerDefaultInstance(ScreenMirrorZoneRange.class, screenMirrorZoneRange);
        }

        private ScreenMirrorZoneRange() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLower() {
            this.lower_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUpper() {
            this.upper_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearZoneId() {
            this.zoneId_ = 0;
        }

        public static ScreenMirrorZoneRange getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ScreenMirrorZoneRange parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorZoneRange) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorZoneRange parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ScreenMirrorZoneRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ScreenMirrorZoneRange> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLower(int i) {
            this.lower_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUpper(int i) {
            this.upper_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setZoneId(int i) {
            this.zoneId_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ScreenMirrorZoneRange();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\u0004\u0003\u0004", new Object[]{"zoneId_", "lower_", "upper_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ScreenMirrorZoneRange> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ScreenMirrorZoneRange.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorZoneRangeOrBuilder
        public int getLower() {
            return this.lower_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorZoneRangeOrBuilder
        public int getUpper() {
            return this.upper_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.ScreenMirrorZoneRangeOrBuilder
        public int getZoneId() {
            return this.zoneId_;
        }

        public static Builder newBuilder(ScreenMirrorZoneRange screenMirrorZoneRange) {
            return DEFAULT_INSTANCE.createBuilder(screenMirrorZoneRange);
        }

        public static ScreenMirrorZoneRange parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorZoneRange) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorZoneRange parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorZoneRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ScreenMirrorZoneRange parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ScreenMirrorZoneRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ScreenMirrorZoneRange parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorZoneRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ScreenMirrorZoneRange parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ScreenMirrorZoneRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ScreenMirrorZoneRange parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ScreenMirrorZoneRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ScreenMirrorZoneRange parseFrom(InputStream inputStream) throws IOException {
            return (ScreenMirrorZoneRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScreenMirrorZoneRange parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorZoneRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ScreenMirrorZoneRange parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ScreenMirrorZoneRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ScreenMirrorZoneRange parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ScreenMirrorZoneRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ScreenMirrorZoneRangeOrBuilder extends MessageLiteOrBuilder {
        int getLower();

        int getUpper();

        int getZoneId();
    }

    public enum StartExerciseAction implements Internal.EnumLite {
        START_EXERCISE_ACTION_UNKNOWN(0),
        START_EXERCISE_ACTION_PREPARE(1),
        START_EXERCISE_ACTION_START(2),
        UNRECOGNIZED(-1);

        public static final int START_EXERCISE_ACTION_PREPARE_VALUE = 1;
        public static final int START_EXERCISE_ACTION_START_VALUE = 2;
        public static final int START_EXERCISE_ACTION_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<StartExerciseAction> internalValueMap = new Internal.EnumLiteMap<StartExerciseAction>() { // from class: com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseAction.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public StartExerciseAction findValueByNumber(int i) {
                return StartExerciseAction.forNumber(i);
            }
        };
        private final int value;

        public static final class StartExerciseActionVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new StartExerciseActionVerifier();

            private StartExerciseActionVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return StartExerciseAction.forNumber(i) != null;
            }
        }

        StartExerciseAction(int i) {
            this.value = i;
        }

        public static StartExerciseAction forNumber(int i) {
            if (i == 0) {
                return START_EXERCISE_ACTION_UNKNOWN;
            }
            if (i == 1) {
                return START_EXERCISE_ACTION_PREPARE;
            }
            if (i != 2) {
                return null;
            }
            return START_EXERCISE_ACTION_START;
        }

        public static Internal.EnumLiteMap<StartExerciseAction> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return StartExerciseActionVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static StartExerciseAction valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class StartExerciseRequest extends GeneratedMessageLite<StartExerciseRequest, Builder> implements StartExerciseRequestOrBuilder {
        public static final int ACTION_FIELD_NUMBER = 2;
        public static final int ACTION_TIMESTAMP_FIELD_NUMBER = 4;
        private static final StartExerciseRequest DEFAULT_INSTANCE;
        public static final int FEATURE_CONFIG_FIELD_NUMBER = 8;
        public static final int FULL_DATA_FIELD_NUMBER = 6;
        public static final int GOAL_DATA_FIELD_NUMBER = 7;
        public static final int HEADER_FIELD_NUMBER = 1;
        private static volatile Parser<StartExerciseRequest> PARSER = null;
        public static final int REALTIME_DATA_FIELD_NUMBER = 5;
        public static final int SPORT_FIELD_NUMBER = 3;
        private int actionTimestamp_;
        private int action_;
        private int bitField0_;
        private ScreenMirrorFeatureConfig featureConfig_;
        private DataTypeList fullData_;
        private GoalConfig goalData_;
        private ScreenMirrorHeader header_;
        private DataTypeList realtimeData_;
        private ScreenMirrorSportInfo sport_;

        public static final class Builder extends GeneratedMessageLite.Builder<StartExerciseRequest, Builder> implements StartExerciseRequestOrBuilder {
            public Builder clearAction() {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).clearAction();
                return this;
            }

            public Builder clearActionTimestamp() {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).clearActionTimestamp();
                return this;
            }

            public Builder clearFeatureConfig() {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).clearFeatureConfig();
                return this;
            }

            public Builder clearFullData() {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).clearFullData();
                return this;
            }

            public Builder clearGoalData() {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).clearGoalData();
                return this;
            }

            public Builder clearHeader() {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).clearHeader();
                return this;
            }

            public Builder clearRealtimeData() {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).clearRealtimeData();
                return this;
            }

            public Builder clearSport() {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).clearSport();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
            public StartExerciseAction getAction() {
                return ((StartExerciseRequest) this.instance).getAction();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
            public int getActionTimestamp() {
                return ((StartExerciseRequest) this.instance).getActionTimestamp();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
            public int getActionValue() {
                return ((StartExerciseRequest) this.instance).getActionValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
            public ScreenMirrorFeatureConfig getFeatureConfig() {
                return ((StartExerciseRequest) this.instance).getFeatureConfig();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
            public DataTypeList getFullData() {
                return ((StartExerciseRequest) this.instance).getFullData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
            public GoalConfig getGoalData() {
                return ((StartExerciseRequest) this.instance).getGoalData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
            public ScreenMirrorHeader getHeader() {
                return ((StartExerciseRequest) this.instance).getHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
            public DataTypeList getRealtimeData() {
                return ((StartExerciseRequest) this.instance).getRealtimeData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
            public ScreenMirrorSportInfo getSport() {
                return ((StartExerciseRequest) this.instance).getSport();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
            public boolean hasFeatureConfig() {
                return ((StartExerciseRequest) this.instance).hasFeatureConfig();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
            public boolean hasFullData() {
                return ((StartExerciseRequest) this.instance).hasFullData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
            public boolean hasGoalData() {
                return ((StartExerciseRequest) this.instance).hasGoalData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
            public boolean hasHeader() {
                return ((StartExerciseRequest) this.instance).hasHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
            public boolean hasRealtimeData() {
                return ((StartExerciseRequest) this.instance).hasRealtimeData();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
            public boolean hasSport() {
                return ((StartExerciseRequest) this.instance).hasSport();
            }

            public Builder mergeFeatureConfig(ScreenMirrorFeatureConfig screenMirrorFeatureConfig) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).mergeFeatureConfig(screenMirrorFeatureConfig);
                return this;
            }

            public Builder mergeFullData(DataTypeList dataTypeList) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).mergeFullData(dataTypeList);
                return this;
            }

            public Builder mergeGoalData(GoalConfig goalConfig) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).mergeGoalData(goalConfig);
                return this;
            }

            public Builder mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).mergeHeader(screenMirrorHeader);
                return this;
            }

            public Builder mergeRealtimeData(DataTypeList dataTypeList) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).mergeRealtimeData(dataTypeList);
                return this;
            }

            public Builder mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).mergeSport(screenMirrorSportInfo);
                return this;
            }

            public Builder setAction(StartExerciseAction startExerciseAction) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).setAction(startExerciseAction);
                return this;
            }

            public Builder setActionTimestamp(int i) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).setActionTimestamp(i);
                return this;
            }

            public Builder setActionValue(int i) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).setActionValue(i);
                return this;
            }

            public Builder setFeatureConfig(ScreenMirrorFeatureConfig screenMirrorFeatureConfig) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).setFeatureConfig(screenMirrorFeatureConfig);
                return this;
            }

            public Builder setFullData(DataTypeList dataTypeList) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).setFullData(dataTypeList);
                return this;
            }

            public Builder setGoalData(GoalConfig goalConfig) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).setGoalData(goalConfig);
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).setHeader(screenMirrorHeader);
                return this;
            }

            public Builder setRealtimeData(DataTypeList dataTypeList) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).setRealtimeData(dataTypeList);
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).setSport(screenMirrorSportInfo);
                return this;
            }

            private Builder() {
                super(StartExerciseRequest.DEFAULT_INSTANCE);
            }

            public Builder setFeatureConfig(ScreenMirrorFeatureConfig.Builder builder) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).setFeatureConfig(builder.build());
                return this;
            }

            public Builder setFullData(DataTypeList.Builder builder) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).setFullData(builder.build());
                return this;
            }

            public Builder setGoalData(GoalConfig.Builder builder) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).setGoalData(builder.build());
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader.Builder builder) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).setHeader(builder.build());
                return this;
            }

            public Builder setRealtimeData(DataTypeList.Builder builder) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).setRealtimeData(builder.build());
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo.Builder builder) {
                copyOnWrite();
                ((StartExerciseRequest) this.instance).setSport(builder.build());
                return this;
            }
        }

        static {
            StartExerciseRequest startExerciseRequest = new StartExerciseRequest();
            DEFAULT_INSTANCE = startExerciseRequest;
            GeneratedMessageLite.registerDefaultInstance(StartExerciseRequest.class, startExerciseRequest);
        }

        private StartExerciseRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAction() {
            this.action_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearActionTimestamp() {
            this.actionTimestamp_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFeatureConfig() {
            this.featureConfig_ = null;
            this.bitField0_ &= -33;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFullData() {
            this.fullData_ = null;
            this.bitField0_ &= -9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGoalData() {
            this.goalData_ = null;
            this.bitField0_ &= -17;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRealtimeData() {
            this.realtimeData_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSport() {
            this.sport_ = null;
            this.bitField0_ &= -3;
        }

        public static StartExerciseRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeFeatureConfig(ScreenMirrorFeatureConfig screenMirrorFeatureConfig) {
            screenMirrorFeatureConfig.getClass();
            ScreenMirrorFeatureConfig screenMirrorFeatureConfig2 = this.featureConfig_;
            if (screenMirrorFeatureConfig2 == null || screenMirrorFeatureConfig2 == ScreenMirrorFeatureConfig.getDefaultInstance()) {
                this.featureConfig_ = screenMirrorFeatureConfig;
            } else {
                this.featureConfig_ = ScreenMirrorFeatureConfig.newBuilder(this.featureConfig_).mergeFrom((ScreenMirrorFeatureConfig.Builder) screenMirrorFeatureConfig).buildPartial();
            }
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeFullData(DataTypeList dataTypeList) {
            dataTypeList.getClass();
            DataTypeList dataTypeList2 = this.fullData_;
            if (dataTypeList2 == null || dataTypeList2 == DataTypeList.getDefaultInstance()) {
                this.fullData_ = dataTypeList;
            } else {
                this.fullData_ = DataTypeList.newBuilder(this.fullData_).mergeFrom((DataTypeList.Builder) dataTypeList).buildPartial();
            }
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeGoalData(GoalConfig goalConfig) {
            goalConfig.getClass();
            GoalConfig goalConfig2 = this.goalData_;
            if (goalConfig2 == null || goalConfig2 == GoalConfig.getDefaultInstance()) {
                this.goalData_ = goalConfig;
            } else {
                this.goalData_ = GoalConfig.newBuilder(this.goalData_).mergeFrom((GoalConfig.Builder) goalConfig).buildPartial();
            }
            this.bitField0_ |= 16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            ScreenMirrorHeader screenMirrorHeader2 = this.header_;
            if (screenMirrorHeader2 == null || screenMirrorHeader2 == ScreenMirrorHeader.getDefaultInstance()) {
                this.header_ = screenMirrorHeader;
            } else {
                this.header_ = ScreenMirrorHeader.newBuilder(this.header_).mergeFrom((ScreenMirrorHeader.Builder) screenMirrorHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeRealtimeData(DataTypeList dataTypeList) {
            dataTypeList.getClass();
            DataTypeList dataTypeList2 = this.realtimeData_;
            if (dataTypeList2 == null || dataTypeList2 == DataTypeList.getDefaultInstance()) {
                this.realtimeData_ = dataTypeList;
            } else {
                this.realtimeData_ = DataTypeList.newBuilder(this.realtimeData_).mergeFrom((DataTypeList.Builder) dataTypeList).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            ScreenMirrorSportInfo screenMirrorSportInfo2 = this.sport_;
            if (screenMirrorSportInfo2 == null || screenMirrorSportInfo2 == ScreenMirrorSportInfo.getDefaultInstance()) {
                this.sport_ = screenMirrorSportInfo;
            } else {
                this.sport_ = ScreenMirrorSportInfo.newBuilder(this.sport_).mergeFrom((ScreenMirrorSportInfo.Builder) screenMirrorSportInfo).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static StartExerciseRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (StartExerciseRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static StartExerciseRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (StartExerciseRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<StartExerciseRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAction(StartExerciseAction startExerciseAction) {
            this.action_ = startExerciseAction.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActionTimestamp(int i) {
            this.actionTimestamp_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActionValue(int i) {
            this.action_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeatureConfig(ScreenMirrorFeatureConfig screenMirrorFeatureConfig) {
            screenMirrorFeatureConfig.getClass();
            this.featureConfig_ = screenMirrorFeatureConfig;
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFullData(DataTypeList dataTypeList) {
            dataTypeList.getClass();
            this.fullData_ = dataTypeList;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGoalData(GoalConfig goalConfig) {
            goalConfig.getClass();
            this.goalData_ = goalConfig;
            this.bitField0_ |= 16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            this.header_ = screenMirrorHeader;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRealtimeData(DataTypeList dataTypeList) {
            dataTypeList.getClass();
            this.realtimeData_ = dataTypeList;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            this.sport_ = screenMirrorSportInfo;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new StartExerciseRequest();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001\u0004\u000b\u0005ဉ\u0002\u0006ဉ\u0003\u0007ဉ\u0004\bဉ\u0005", new Object[]{"bitField0_", "header_", "action_", "sport_", "actionTimestamp_", "realtimeData_", "fullData_", "goalData_", "featureConfig_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<StartExerciseRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (StartExerciseRequest.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
        public StartExerciseAction getAction() {
            StartExerciseAction startExerciseActionForNumber = StartExerciseAction.forNumber(this.action_);
            return startExerciseActionForNumber == null ? StartExerciseAction.UNRECOGNIZED : startExerciseActionForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
        public int getActionTimestamp() {
            return this.actionTimestamp_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
        public int getActionValue() {
            return this.action_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
        public ScreenMirrorFeatureConfig getFeatureConfig() {
            ScreenMirrorFeatureConfig screenMirrorFeatureConfig = this.featureConfig_;
            return screenMirrorFeatureConfig == null ? ScreenMirrorFeatureConfig.getDefaultInstance() : screenMirrorFeatureConfig;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
        public DataTypeList getFullData() {
            DataTypeList dataTypeList = this.fullData_;
            return dataTypeList == null ? DataTypeList.getDefaultInstance() : dataTypeList;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
        public GoalConfig getGoalData() {
            GoalConfig goalConfig = this.goalData_;
            return goalConfig == null ? GoalConfig.getDefaultInstance() : goalConfig;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
        public ScreenMirrorHeader getHeader() {
            ScreenMirrorHeader screenMirrorHeader = this.header_;
            return screenMirrorHeader == null ? ScreenMirrorHeader.getDefaultInstance() : screenMirrorHeader;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
        public DataTypeList getRealtimeData() {
            DataTypeList dataTypeList = this.realtimeData_;
            return dataTypeList == null ? DataTypeList.getDefaultInstance() : dataTypeList;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
        public ScreenMirrorSportInfo getSport() {
            ScreenMirrorSportInfo screenMirrorSportInfo = this.sport_;
            return screenMirrorSportInfo == null ? ScreenMirrorSportInfo.getDefaultInstance() : screenMirrorSportInfo;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
        public boolean hasFeatureConfig() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
        public boolean hasFullData() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
        public boolean hasGoalData() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
        public boolean hasRealtimeData() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseRequestOrBuilder
        public boolean hasSport() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(StartExerciseRequest startExerciseRequest) {
            return DEFAULT_INSTANCE.createBuilder(startExerciseRequest);
        }

        public static StartExerciseRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (StartExerciseRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static StartExerciseRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StartExerciseRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static StartExerciseRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (StartExerciseRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static StartExerciseRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StartExerciseRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static StartExerciseRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (StartExerciseRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static StartExerciseRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StartExerciseRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static StartExerciseRequest parseFrom(InputStream inputStream) throws IOException {
            return (StartExerciseRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static StartExerciseRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (StartExerciseRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static StartExerciseRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (StartExerciseRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static StartExerciseRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (StartExerciseRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface StartExerciseRequestOrBuilder extends MessageLiteOrBuilder {
        StartExerciseAction getAction();

        int getActionTimestamp();

        int getActionValue();

        ScreenMirrorFeatureConfig getFeatureConfig();

        DataTypeList getFullData();

        GoalConfig getGoalData();

        ScreenMirrorHeader getHeader();

        DataTypeList getRealtimeData();

        ScreenMirrorSportInfo getSport();

        boolean hasFeatureConfig();

        boolean hasFullData();

        boolean hasGoalData();

        boolean hasHeader();

        boolean hasRealtimeData();

        boolean hasSport();
    }

    public static final class StartExerciseResponse extends GeneratedMessageLite<StartExerciseResponse, Builder> implements StartExerciseResponseOrBuilder {
        public static final int ACTION_FIELD_NUMBER = 4;
        public static final int BASE_INFO_FIELD_NUMBER = 6;
        private static final StartExerciseResponse DEFAULT_INSTANCE;
        public static final int FEATURE_CONFIG_FIELD_NUMBER = 7;
        public static final int HEADER_FIELD_NUMBER = 1;
        private static volatile Parser<StartExerciseResponse> PARSER = null;
        public static final int RESULT_CODE_FIELD_NUMBER = 2;
        public static final int SPORT_FIELD_NUMBER = 3;
        public static final int STATUS_FIELD_NUMBER = 5;
        private int action_;
        private ScreenMirrorBaseSportInfo baseInfo_;
        private int bitField0_;
        private ScreenMirrorFeatureConfig featureConfig_;
        private ScreenMirrorHeader header_;
        private int resultCode_;
        private ScreenMirrorSportInfo sport_;
        private int status_;

        public static final class Builder extends GeneratedMessageLite.Builder<StartExerciseResponse, Builder> implements StartExerciseResponseOrBuilder {
            public Builder clearAction() {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).clearAction();
                return this;
            }

            public Builder clearBaseInfo() {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).clearBaseInfo();
                return this;
            }

            public Builder clearFeatureConfig() {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).clearFeatureConfig();
                return this;
            }

            public Builder clearHeader() {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).clearHeader();
                return this;
            }

            public Builder clearResultCode() {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).clearResultCode();
                return this;
            }

            public Builder clearSport() {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).clearSport();
                return this;
            }

            public Builder clearStatus() {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).clearStatus();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
            public StartExerciseAction getAction() {
                return ((StartExerciseResponse) this.instance).getAction();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
            public int getActionValue() {
                return ((StartExerciseResponse) this.instance).getActionValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
            public ScreenMirrorBaseSportInfo getBaseInfo() {
                return ((StartExerciseResponse) this.instance).getBaseInfo();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
            public ScreenMirrorFeatureConfig getFeatureConfig() {
                return ((StartExerciseResponse) this.instance).getFeatureConfig();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
            public ScreenMirrorHeader getHeader() {
                return ((StartExerciseResponse) this.instance).getHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
            public ScreenMirrorResultCode getResultCode() {
                return ((StartExerciseResponse) this.instance).getResultCode();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
            public int getResultCodeValue() {
                return ((StartExerciseResponse) this.instance).getResultCodeValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
            public ScreenMirrorSportInfo getSport() {
                return ((StartExerciseResponse) this.instance).getSport();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
            public ExerciseMCUState getStatus() {
                return ((StartExerciseResponse) this.instance).getStatus();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
            public int getStatusValue() {
                return ((StartExerciseResponse) this.instance).getStatusValue();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
            public boolean hasBaseInfo() {
                return ((StartExerciseResponse) this.instance).hasBaseInfo();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
            public boolean hasFeatureConfig() {
                return ((StartExerciseResponse) this.instance).hasFeatureConfig();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
            public boolean hasHeader() {
                return ((StartExerciseResponse) this.instance).hasHeader();
            }

            @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
            public boolean hasSport() {
                return ((StartExerciseResponse) this.instance).hasSport();
            }

            public Builder mergeBaseInfo(ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo) {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).mergeBaseInfo(screenMirrorBaseSportInfo);
                return this;
            }

            public Builder mergeFeatureConfig(ScreenMirrorFeatureConfig screenMirrorFeatureConfig) {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).mergeFeatureConfig(screenMirrorFeatureConfig);
                return this;
            }

            public Builder mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).mergeHeader(screenMirrorHeader);
                return this;
            }

            public Builder mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).mergeSport(screenMirrorSportInfo);
                return this;
            }

            public Builder setAction(StartExerciseAction startExerciseAction) {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).setAction(startExerciseAction);
                return this;
            }

            public Builder setActionValue(int i) {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).setActionValue(i);
                return this;
            }

            public Builder setBaseInfo(ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo) {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).setBaseInfo(screenMirrorBaseSportInfo);
                return this;
            }

            public Builder setFeatureConfig(ScreenMirrorFeatureConfig screenMirrorFeatureConfig) {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).setFeatureConfig(screenMirrorFeatureConfig);
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader screenMirrorHeader) {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).setHeader(screenMirrorHeader);
                return this;
            }

            public Builder setResultCode(ScreenMirrorResultCode screenMirrorResultCode) {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).setResultCode(screenMirrorResultCode);
                return this;
            }

            public Builder setResultCodeValue(int i) {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).setResultCodeValue(i);
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).setSport(screenMirrorSportInfo);
                return this;
            }

            public Builder setStatus(ExerciseMCUState exerciseMCUState) {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).setStatus(exerciseMCUState);
                return this;
            }

            public Builder setStatusValue(int i) {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).setStatusValue(i);
                return this;
            }

            private Builder() {
                super(StartExerciseResponse.DEFAULT_INSTANCE);
            }

            public Builder setBaseInfo(ScreenMirrorBaseSportInfo.Builder builder) {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).setBaseInfo(builder.build());
                return this;
            }

            public Builder setFeatureConfig(ScreenMirrorFeatureConfig.Builder builder) {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).setFeatureConfig(builder.build());
                return this;
            }

            public Builder setHeader(ScreenMirrorHeader.Builder builder) {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).setHeader(builder.build());
                return this;
            }

            public Builder setSport(ScreenMirrorSportInfo.Builder builder) {
                copyOnWrite();
                ((StartExerciseResponse) this.instance).setSport(builder.build());
                return this;
            }
        }

        static {
            StartExerciseResponse startExerciseResponse = new StartExerciseResponse();
            DEFAULT_INSTANCE = startExerciseResponse;
            GeneratedMessageLite.registerDefaultInstance(StartExerciseResponse.class, startExerciseResponse);
        }

        private StartExerciseResponse() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAction() {
            this.action_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBaseInfo() {
            this.baseInfo_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFeatureConfig() {
            this.featureConfig_ = null;
            this.bitField0_ &= -9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResultCode() {
            this.resultCode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSport() {
            this.sport_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStatus() {
            this.status_ = 0;
        }

        public static StartExerciseResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeBaseInfo(ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo) {
            screenMirrorBaseSportInfo.getClass();
            ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo2 = this.baseInfo_;
            if (screenMirrorBaseSportInfo2 == null || screenMirrorBaseSportInfo2 == ScreenMirrorBaseSportInfo.getDefaultInstance()) {
                this.baseInfo_ = screenMirrorBaseSportInfo;
            } else {
                this.baseInfo_ = ScreenMirrorBaseSportInfo.newBuilder(this.baseInfo_).mergeFrom((ScreenMirrorBaseSportInfo.Builder) screenMirrorBaseSportInfo).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeFeatureConfig(ScreenMirrorFeatureConfig screenMirrorFeatureConfig) {
            screenMirrorFeatureConfig.getClass();
            ScreenMirrorFeatureConfig screenMirrorFeatureConfig2 = this.featureConfig_;
            if (screenMirrorFeatureConfig2 == null || screenMirrorFeatureConfig2 == ScreenMirrorFeatureConfig.getDefaultInstance()) {
                this.featureConfig_ = screenMirrorFeatureConfig;
            } else {
                this.featureConfig_ = ScreenMirrorFeatureConfig.newBuilder(this.featureConfig_).mergeFrom((ScreenMirrorFeatureConfig.Builder) screenMirrorFeatureConfig).buildPartial();
            }
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            ScreenMirrorHeader screenMirrorHeader2 = this.header_;
            if (screenMirrorHeader2 == null || screenMirrorHeader2 == ScreenMirrorHeader.getDefaultInstance()) {
                this.header_ = screenMirrorHeader;
            } else {
                this.header_ = ScreenMirrorHeader.newBuilder(this.header_).mergeFrom((ScreenMirrorHeader.Builder) screenMirrorHeader).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            ScreenMirrorSportInfo screenMirrorSportInfo2 = this.sport_;
            if (screenMirrorSportInfo2 == null || screenMirrorSportInfo2 == ScreenMirrorSportInfo.getDefaultInstance()) {
                this.sport_ = screenMirrorSportInfo;
            } else {
                this.sport_ = ScreenMirrorSportInfo.newBuilder(this.sport_).mergeFrom((ScreenMirrorSportInfo.Builder) screenMirrorSportInfo).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static StartExerciseResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (StartExerciseResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static StartExerciseResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (StartExerciseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<StartExerciseResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAction(StartExerciseAction startExerciseAction) {
            this.action_ = startExerciseAction.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActionValue(int i) {
            this.action_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseInfo(ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo) {
            screenMirrorBaseSportInfo.getClass();
            this.baseInfo_ = screenMirrorBaseSportInfo;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeatureConfig(ScreenMirrorFeatureConfig screenMirrorFeatureConfig) {
            screenMirrorFeatureConfig.getClass();
            this.featureConfig_ = screenMirrorFeatureConfig;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(ScreenMirrorHeader screenMirrorHeader) {
            screenMirrorHeader.getClass();
            this.header_ = screenMirrorHeader;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResultCode(ScreenMirrorResultCode screenMirrorResultCode) {
            this.resultCode_ = screenMirrorResultCode.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResultCodeValue(int i) {
            this.resultCode_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSport(ScreenMirrorSportInfo screenMirrorSportInfo) {
            screenMirrorSportInfo.getClass();
            this.sport_ = screenMirrorSportInfo;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatus(ExerciseMCUState exerciseMCUState) {
            this.status_ = exerciseMCUState.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatusValue(int i) {
            this.status_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new StartExerciseResponse();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001\u0004\f\u0005\f\u0006ဉ\u0002\u0007ဉ\u0003", new Object[]{"bitField0_", "header_", "resultCode_", "sport_", "action_", "status_", "baseInfo_", "featureConfig_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<StartExerciseResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (StartExerciseResponse.class) {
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

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
        public StartExerciseAction getAction() {
            StartExerciseAction startExerciseActionForNumber = StartExerciseAction.forNumber(this.action_);
            return startExerciseActionForNumber == null ? StartExerciseAction.UNRECOGNIZED : startExerciseActionForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
        public int getActionValue() {
            return this.action_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
        public ScreenMirrorBaseSportInfo getBaseInfo() {
            ScreenMirrorBaseSportInfo screenMirrorBaseSportInfo = this.baseInfo_;
            return screenMirrorBaseSportInfo == null ? ScreenMirrorBaseSportInfo.getDefaultInstance() : screenMirrorBaseSportInfo;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
        public ScreenMirrorFeatureConfig getFeatureConfig() {
            ScreenMirrorFeatureConfig screenMirrorFeatureConfig = this.featureConfig_;
            return screenMirrorFeatureConfig == null ? ScreenMirrorFeatureConfig.getDefaultInstance() : screenMirrorFeatureConfig;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
        public ScreenMirrorHeader getHeader() {
            ScreenMirrorHeader screenMirrorHeader = this.header_;
            return screenMirrorHeader == null ? ScreenMirrorHeader.getDefaultInstance() : screenMirrorHeader;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
        public ScreenMirrorResultCode getResultCode() {
            ScreenMirrorResultCode screenMirrorResultCodeForNumber = ScreenMirrorResultCode.forNumber(this.resultCode_);
            return screenMirrorResultCodeForNumber == null ? ScreenMirrorResultCode.UNRECOGNIZED : screenMirrorResultCodeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
        public int getResultCodeValue() {
            return this.resultCode_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
        public ScreenMirrorSportInfo getSport() {
            ScreenMirrorSportInfo screenMirrorSportInfo = this.sport_;
            return screenMirrorSportInfo == null ? ScreenMirrorSportInfo.getDefaultInstance() : screenMirrorSportInfo;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
        public ExerciseMCUState getStatus() {
            ExerciseMCUState exerciseMCUStateForNumber = ExerciseMCUState.forNumber(this.status_);
            return exerciseMCUStateForNumber == null ? ExerciseMCUState.UNRECOGNIZED : exerciseMCUStateForNumber;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
        public int getStatusValue() {
            return this.status_;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
        public boolean hasBaseInfo() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
        public boolean hasFeatureConfig() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
        public boolean hasHeader() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.sportwatch.proto.ScreenMirrorSportProto.StartExerciseResponseOrBuilder
        public boolean hasSport() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(StartExerciseResponse startExerciseResponse) {
            return DEFAULT_INSTANCE.createBuilder(startExerciseResponse);
        }

        public static StartExerciseResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (StartExerciseResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static StartExerciseResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StartExerciseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static StartExerciseResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (StartExerciseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static StartExerciseResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StartExerciseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static StartExerciseResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (StartExerciseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static StartExerciseResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StartExerciseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static StartExerciseResponse parseFrom(InputStream inputStream) throws IOException {
            return (StartExerciseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static StartExerciseResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (StartExerciseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static StartExerciseResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (StartExerciseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static StartExerciseResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (StartExerciseResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface StartExerciseResponseOrBuilder extends MessageLiteOrBuilder {
        StartExerciseAction getAction();

        int getActionValue();

        ScreenMirrorBaseSportInfo getBaseInfo();

        ScreenMirrorFeatureConfig getFeatureConfig();

        ScreenMirrorHeader getHeader();

        ScreenMirrorResultCode getResultCode();

        int getResultCodeValue();

        ScreenMirrorSportInfo getSport();

        ExerciseMCUState getStatus();

        int getStatusValue();

        boolean hasBaseInfo();

        boolean hasFeatureConfig();

        boolean hasHeader();

        boolean hasSport();
    }

    private ScreenMirrorSportProto() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
