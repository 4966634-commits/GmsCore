package com.heytap.sportwatch.proto;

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
public final class RecommendProto {

    /* renamed from: com.heytap.sportwatch.proto.RecommendProto$1, reason: invalid class name */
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

    public enum BASE_CELL_ID implements Internal.EnumLite {
        B_NULL(0),
        WRIST_TEMP(1),
        OXYGEN(2),
        MENSTRUAL(3),
        BLOOD_PRESSURE(4),
        UNRECOGNIZED(-1);

        public static final int BLOOD_PRESSURE_VALUE = 4;
        public static final int B_NULL_VALUE = 0;
        public static final int MENSTRUAL_VALUE = 3;
        public static final int OXYGEN_VALUE = 2;
        public static final int WRIST_TEMP_VALUE = 1;
        private static final Internal.EnumLiteMap<BASE_CELL_ID> internalValueMap = new Internal.EnumLiteMap<BASE_CELL_ID>() { // from class: com.heytap.sportwatch.proto.RecommendProto.BASE_CELL_ID.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public BASE_CELL_ID findValueByNumber(int i) {
                return BASE_CELL_ID.forNumber(i);
            }
        };
        private final int value;

        public static final class BASE_CELL_IDVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new BASE_CELL_IDVerifier();

            private BASE_CELL_IDVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return BASE_CELL_ID.forNumber(i) != null;
            }
        }

        BASE_CELL_ID(int i) {
            this.value = i;
        }

        public static BASE_CELL_ID forNumber(int i) {
            if (i == 0) {
                return B_NULL;
            }
            if (i == 1) {
                return WRIST_TEMP;
            }
            if (i == 2) {
                return OXYGEN;
            }
            if (i == 3) {
                return MENSTRUAL;
            }
            if (i != 4) {
                return null;
            }
            return BLOOD_PRESSURE;
        }

        public static Internal.EnumLiteMap<BASE_CELL_ID> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return BASE_CELL_IDVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static BASE_CELL_ID valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum BLOOD_PRESSURE_STAGE implements Internal.EnumLite {
        BLOOD_PRESSURE_NULL(0),
        BLOOD_PRESSURE_KNOWN(1),
        BLOOD_PRESSURE_SUSPECTED(2),
        BLOOD_PRESSURE_NOT_FOUND(3),
        UNRECOGNIZED(-1);

        public static final int BLOOD_PRESSURE_KNOWN_VALUE = 1;
        public static final int BLOOD_PRESSURE_NOT_FOUND_VALUE = 3;
        public static final int BLOOD_PRESSURE_NULL_VALUE = 0;
        public static final int BLOOD_PRESSURE_SUSPECTED_VALUE = 2;
        private static final Internal.EnumLiteMap<BLOOD_PRESSURE_STAGE> internalValueMap = new Internal.EnumLiteMap<BLOOD_PRESSURE_STAGE>() { // from class: com.heytap.sportwatch.proto.RecommendProto.BLOOD_PRESSURE_STAGE.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public BLOOD_PRESSURE_STAGE findValueByNumber(int i) {
                return BLOOD_PRESSURE_STAGE.forNumber(i);
            }
        };
        private final int value;

        public static final class BLOOD_PRESSURE_STAGEVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new BLOOD_PRESSURE_STAGEVerifier();

            private BLOOD_PRESSURE_STAGEVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return BLOOD_PRESSURE_STAGE.forNumber(i) != null;
            }
        }

        BLOOD_PRESSURE_STAGE(int i) {
            this.value = i;
        }

        public static BLOOD_PRESSURE_STAGE forNumber(int i) {
            if (i == 0) {
                return BLOOD_PRESSURE_NULL;
            }
            if (i == 1) {
                return BLOOD_PRESSURE_KNOWN;
            }
            if (i == 2) {
                return BLOOD_PRESSURE_SUSPECTED;
            }
            if (i != 3) {
                return null;
            }
            return BLOOD_PRESSURE_NOT_FOUND;
        }

        public static Internal.EnumLiteMap<BLOOD_PRESSURE_STAGE> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return BLOOD_PRESSURE_STAGEVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static BLOOD_PRESSURE_STAGE valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class FatMaxItem extends GeneratedMessageLite<FatMaxItem, Builder> implements FatMaxItemOrBuilder {
        private static final FatMaxItem DEFAULT_INSTANCE;
        public static final int FAT_MAX_HR_FIELD_NUMBER = 2;
        private static volatile Parser<FatMaxItem> PARSER = null;
        public static final int TIMESTAMP_FIELD_NUMBER = 1;
        private int fatMaxHr_;
        private int timestamp_;

        public static final class Builder extends GeneratedMessageLite.Builder<FatMaxItem, Builder> implements FatMaxItemOrBuilder {
            public Builder clearFatMaxHr() {
                copyOnWrite();
                ((FatMaxItem) this.instance).clearFatMaxHr();
                return this;
            }

            public Builder clearTimestamp() {
                copyOnWrite();
                ((FatMaxItem) this.instance).clearTimestamp();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.FatMaxItemOrBuilder
            public int getFatMaxHr() {
                return ((FatMaxItem) this.instance).getFatMaxHr();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.FatMaxItemOrBuilder
            public int getTimestamp() {
                return ((FatMaxItem) this.instance).getTimestamp();
            }

            public Builder setFatMaxHr(int i) {
                copyOnWrite();
                ((FatMaxItem) this.instance).setFatMaxHr(i);
                return this;
            }

            public Builder setTimestamp(int i) {
                copyOnWrite();
                ((FatMaxItem) this.instance).setTimestamp(i);
                return this;
            }

            private Builder() {
                super(FatMaxItem.DEFAULT_INSTANCE);
            }
        }

        static {
            FatMaxItem fatMaxItem = new FatMaxItem();
            DEFAULT_INSTANCE = fatMaxItem;
            GeneratedMessageLite.registerDefaultInstance(FatMaxItem.class, fatMaxItem);
        }

        private FatMaxItem() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFatMaxHr() {
            this.fatMaxHr_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTimestamp() {
            this.timestamp_ = 0;
        }

        public static FatMaxItem getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static FatMaxItem parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (FatMaxItem) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FatMaxItem parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (FatMaxItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<FatMaxItem> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFatMaxHr(int i) {
            this.fatMaxHr_ = i;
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
                    return new FatMaxItem();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"timestamp_", "fatMaxHr_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FatMaxItem> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (FatMaxItem.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.FatMaxItemOrBuilder
        public int getFatMaxHr() {
            return this.fatMaxHr_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.FatMaxItemOrBuilder
        public int getTimestamp() {
            return this.timestamp_;
        }

        public static Builder newBuilder(FatMaxItem fatMaxItem) {
            return DEFAULT_INSTANCE.createBuilder(fatMaxItem);
        }

        public static FatMaxItem parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FatMaxItem) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static FatMaxItem parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FatMaxItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static FatMaxItem parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (FatMaxItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static FatMaxItem parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FatMaxItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static FatMaxItem parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (FatMaxItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static FatMaxItem parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FatMaxItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static FatMaxItem parseFrom(InputStream inputStream) throws IOException {
            return (FatMaxItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FatMaxItem parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FatMaxItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static FatMaxItem parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (FatMaxItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static FatMaxItem parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FatMaxItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface FatMaxItemOrBuilder extends MessageLiteOrBuilder {
        int getFatMaxHr();

        int getTimestamp();
    }

    public static final class FatMaxList extends GeneratedMessageLite<FatMaxList, Builder> implements FatMaxListOrBuilder {
        private static final FatMaxList DEFAULT_INSTANCE;
        public static final int ITEMS_FIELD_NUMBER = 2;
        private static volatile Parser<FatMaxList> PARSER = null;
        public static final int SYNC_TIME_FIELD_NUMBER = 1;
        private Internal.ProtobufList<FatMaxItem> items_ = GeneratedMessageLite.emptyProtobufList();
        private int syncTime_;

        public static final class Builder extends GeneratedMessageLite.Builder<FatMaxList, Builder> implements FatMaxListOrBuilder {
            public Builder addAllItems(Iterable<? extends FatMaxItem> iterable) {
                copyOnWrite();
                ((FatMaxList) this.instance).addAllItems(iterable);
                return this;
            }

            public Builder addItems(FatMaxItem fatMaxItem) {
                copyOnWrite();
                ((FatMaxList) this.instance).addItems(fatMaxItem);
                return this;
            }

            public Builder clearItems() {
                copyOnWrite();
                ((FatMaxList) this.instance).clearItems();
                return this;
            }

            public Builder clearSyncTime() {
                copyOnWrite();
                ((FatMaxList) this.instance).clearSyncTime();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.FatMaxListOrBuilder
            public FatMaxItem getItems(int i) {
                return ((FatMaxList) this.instance).getItems(i);
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.FatMaxListOrBuilder
            public int getItemsCount() {
                return ((FatMaxList) this.instance).getItemsCount();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.FatMaxListOrBuilder
            public List<FatMaxItem> getItemsList() {
                return Collections.unmodifiableList(((FatMaxList) this.instance).getItemsList());
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.FatMaxListOrBuilder
            public int getSyncTime() {
                return ((FatMaxList) this.instance).getSyncTime();
            }

            public Builder removeItems(int i) {
                copyOnWrite();
                ((FatMaxList) this.instance).removeItems(i);
                return this;
            }

            public Builder setItems(int i, FatMaxItem fatMaxItem) {
                copyOnWrite();
                ((FatMaxList) this.instance).setItems(i, fatMaxItem);
                return this;
            }

            public Builder setSyncTime(int i) {
                copyOnWrite();
                ((FatMaxList) this.instance).setSyncTime(i);
                return this;
            }

            private Builder() {
                super(FatMaxList.DEFAULT_INSTANCE);
            }

            public Builder addItems(int i, FatMaxItem fatMaxItem) {
                copyOnWrite();
                ((FatMaxList) this.instance).addItems(i, fatMaxItem);
                return this;
            }

            public Builder setItems(int i, FatMaxItem.Builder builder) {
                copyOnWrite();
                ((FatMaxList) this.instance).setItems(i, builder.build());
                return this;
            }

            public Builder addItems(FatMaxItem.Builder builder) {
                copyOnWrite();
                ((FatMaxList) this.instance).addItems(builder.build());
                return this;
            }

            public Builder addItems(int i, FatMaxItem.Builder builder) {
                copyOnWrite();
                ((FatMaxList) this.instance).addItems(i, builder.build());
                return this;
            }
        }

        static {
            FatMaxList fatMaxList = new FatMaxList();
            DEFAULT_INSTANCE = fatMaxList;
            GeneratedMessageLite.registerDefaultInstance(FatMaxList.class, fatMaxList);
        }

        private FatMaxList() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllItems(Iterable<? extends FatMaxItem> iterable) {
            ensureItemsIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.items_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addItems(FatMaxItem fatMaxItem) {
            fatMaxItem.getClass();
            ensureItemsIsMutable();
            this.items_.add(fatMaxItem);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearItems() {
            this.items_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSyncTime() {
            this.syncTime_ = 0;
        }

        private void ensureItemsIsMutable() {
            Internal.ProtobufList<FatMaxItem> protobufList = this.items_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.items_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static FatMaxList getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static FatMaxList parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (FatMaxList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FatMaxList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (FatMaxList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<FatMaxList> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeItems(int i) {
            ensureItemsIsMutable();
            this.items_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setItems(int i, FatMaxItem fatMaxItem) {
            fatMaxItem.getClass();
            ensureItemsIsMutable();
            this.items_.set(i, fatMaxItem);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSyncTime(int i) {
            this.syncTime_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new FatMaxList();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"syncTime_", "items_", FatMaxItem.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FatMaxList> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (FatMaxList.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.FatMaxListOrBuilder
        public FatMaxItem getItems(int i) {
            return this.items_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.FatMaxListOrBuilder
        public int getItemsCount() {
            return this.items_.size();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.FatMaxListOrBuilder
        public List<FatMaxItem> getItemsList() {
            return this.items_;
        }

        public FatMaxItemOrBuilder getItemsOrBuilder(int i) {
            return this.items_.get(i);
        }

        public List<? extends FatMaxItemOrBuilder> getItemsOrBuilderList() {
            return this.items_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.FatMaxListOrBuilder
        public int getSyncTime() {
            return this.syncTime_;
        }

        public static Builder newBuilder(FatMaxList fatMaxList) {
            return DEFAULT_INSTANCE.createBuilder(fatMaxList);
        }

        public static FatMaxList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FatMaxList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static FatMaxList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FatMaxList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static FatMaxList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (FatMaxList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addItems(int i, FatMaxItem fatMaxItem) {
            fatMaxItem.getClass();
            ensureItemsIsMutable();
            this.items_.add(i, fatMaxItem);
        }

        public static FatMaxList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FatMaxList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static FatMaxList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (FatMaxList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static FatMaxList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FatMaxList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static FatMaxList parseFrom(InputStream inputStream) throws IOException {
            return (FatMaxList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FatMaxList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FatMaxList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static FatMaxList parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (FatMaxList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static FatMaxList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FatMaxList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface FatMaxListOrBuilder extends MessageLiteOrBuilder {
        FatMaxItem getItems(int i);

        int getItemsCount();

        List<FatMaxItem> getItemsList();

        int getSyncTime();
    }

    public enum GUIDANCE_RES implements Internal.EnumLite {
        GUIDE_NULL(0),
        GUIDE_SUCCESS(1),
        GUIDE_BT_OFF(2),
        GUIDE_OUT_TIME(3),
        GUIDE_SYNC_FAIL(4),
        GUIDE_NET_FAIL(5),
        GUIDE_CLOUD_FAIL(6),
        UNRECOGNIZED(-1);

        public static final int GUIDE_BT_OFF_VALUE = 2;
        public static final int GUIDE_CLOUD_FAIL_VALUE = 6;
        public static final int GUIDE_NET_FAIL_VALUE = 5;
        public static final int GUIDE_NULL_VALUE = 0;
        public static final int GUIDE_OUT_TIME_VALUE = 3;
        public static final int GUIDE_SUCCESS_VALUE = 1;
        public static final int GUIDE_SYNC_FAIL_VALUE = 4;
        private static final Internal.EnumLiteMap<GUIDANCE_RES> internalValueMap = new Internal.EnumLiteMap<GUIDANCE_RES>() { // from class: com.heytap.sportwatch.proto.RecommendProto.GUIDANCE_RES.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public GUIDANCE_RES findValueByNumber(int i) {
                return GUIDANCE_RES.forNumber(i);
            }
        };
        private final int value;

        public static final class GUIDANCE_RESVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new GUIDANCE_RESVerifier();

            private GUIDANCE_RESVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return GUIDANCE_RES.forNumber(i) != null;
            }
        }

        GUIDANCE_RES(int i) {
            this.value = i;
        }

        public static GUIDANCE_RES forNumber(int i) {
            switch (i) {
                case 0:
                    return GUIDE_NULL;
                case 1:
                    return GUIDE_SUCCESS;
                case 2:
                    return GUIDE_BT_OFF;
                case 3:
                    return GUIDE_OUT_TIME;
                case 4:
                    return GUIDE_SYNC_FAIL;
                case 5:
                    return GUIDE_NET_FAIL;
                case 6:
                    return GUIDE_CLOUD_FAIL;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<GUIDANCE_RES> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return GUIDANCE_RESVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static GUIDANCE_RES valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum GUIDE_SPORTS_PURPOSE implements Internal.EnumLite {
        NOT_SET(0),
        KEEP_HEALTH(1),
        FAT_LOSS(2),
        IMPROVE_SLEEP(3),
        ENHANCE_FITNESS(4),
        UNRECOGNIZED(-1);

        public static final int ENHANCE_FITNESS_VALUE = 4;
        public static final int FAT_LOSS_VALUE = 2;
        public static final int IMPROVE_SLEEP_VALUE = 3;
        public static final int KEEP_HEALTH_VALUE = 1;
        public static final int NOT_SET_VALUE = 0;
        private static final Internal.EnumLiteMap<GUIDE_SPORTS_PURPOSE> internalValueMap = new Internal.EnumLiteMap<GUIDE_SPORTS_PURPOSE>() { // from class: com.heytap.sportwatch.proto.RecommendProto.GUIDE_SPORTS_PURPOSE.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public GUIDE_SPORTS_PURPOSE findValueByNumber(int i) {
                return GUIDE_SPORTS_PURPOSE.forNumber(i);
            }
        };
        private final int value;

        public static final class GUIDE_SPORTS_PURPOSEVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new GUIDE_SPORTS_PURPOSEVerifier();

            private GUIDE_SPORTS_PURPOSEVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return GUIDE_SPORTS_PURPOSE.forNumber(i) != null;
            }
        }

        GUIDE_SPORTS_PURPOSE(int i) {
            this.value = i;
        }

        public static GUIDE_SPORTS_PURPOSE forNumber(int i) {
            if (i == 0) {
                return NOT_SET;
            }
            if (i == 1) {
                return KEEP_HEALTH;
            }
            if (i == 2) {
                return FAT_LOSS;
            }
            if (i == 3) {
                return IMPROVE_SLEEP;
            }
            if (i != 4) {
                return null;
            }
            return ENHANCE_FITNESS;
        }

        public static Internal.EnumLiteMap<GUIDE_SPORTS_PURPOSE> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return GUIDE_SPORTS_PURPOSEVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static GUIDE_SPORTS_PURPOSE valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum HEALTH_CELL_STATUS implements Internal.EnumLite {
        HEALTH_NULL(0),
        HEALTH_POOR(1),
        HEALTH_NORMAL(2),
        HEALTH_GOOD(3),
        HEALTH_EXCELLENT(4),
        HEALTH_OVER(5),
        UNRECOGNIZED(-1);

        public static final int HEALTH_EXCELLENT_VALUE = 4;
        public static final int HEALTH_GOOD_VALUE = 3;
        public static final int HEALTH_NORMAL_VALUE = 2;
        public static final int HEALTH_NULL_VALUE = 0;
        public static final int HEALTH_OVER_VALUE = 5;
        public static final int HEALTH_POOR_VALUE = 1;
        private static final Internal.EnumLiteMap<HEALTH_CELL_STATUS> internalValueMap = new Internal.EnumLiteMap<HEALTH_CELL_STATUS>() { // from class: com.heytap.sportwatch.proto.RecommendProto.HEALTH_CELL_STATUS.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public HEALTH_CELL_STATUS findValueByNumber(int i) {
                return HEALTH_CELL_STATUS.forNumber(i);
            }
        };
        private final int value;

        public static final class HEALTH_CELL_STATUSVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new HEALTH_CELL_STATUSVerifier();

            private HEALTH_CELL_STATUSVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return HEALTH_CELL_STATUS.forNumber(i) != null;
            }
        }

        HEALTH_CELL_STATUS(int i) {
            this.value = i;
        }

        public static HEALTH_CELL_STATUS forNumber(int i) {
            if (i == 0) {
                return HEALTH_NULL;
            }
            if (i == 1) {
                return HEALTH_POOR;
            }
            if (i == 2) {
                return HEALTH_NORMAL;
            }
            if (i == 3) {
                return HEALTH_GOOD;
            }
            if (i == 4) {
                return HEALTH_EXCELLENT;
            }
            if (i != 5) {
                return null;
            }
            return HEALTH_OVER;
        }

        public static Internal.EnumLiteMap<HEALTH_CELL_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return HEALTH_CELL_STATUSVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static HEALTH_CELL_STATUS valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum HEALTH_STATUS_ID implements Internal.EnumLite {
        S_NULL(0),
        SLEEP_CELL(1),
        PRESS_CELL(2),
        MOTION_CELL(3),
        HRV_CELL(4),
        BASE_CELL(5),
        MENSTRUAL_CELL(6),
        UNRECOGNIZED(-1);

        public static final int BASE_CELL_VALUE = 5;
        public static final int HRV_CELL_VALUE = 4;
        public static final int MENSTRUAL_CELL_VALUE = 6;
        public static final int MOTION_CELL_VALUE = 3;
        public static final int PRESS_CELL_VALUE = 2;
        public static final int SLEEP_CELL_VALUE = 1;
        public static final int S_NULL_VALUE = 0;
        private static final Internal.EnumLiteMap<HEALTH_STATUS_ID> internalValueMap = new Internal.EnumLiteMap<HEALTH_STATUS_ID>() { // from class: com.heytap.sportwatch.proto.RecommendProto.HEALTH_STATUS_ID.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public HEALTH_STATUS_ID findValueByNumber(int i) {
                return HEALTH_STATUS_ID.forNumber(i);
            }
        };
        private final int value;

        public static final class HEALTH_STATUS_IDVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new HEALTH_STATUS_IDVerifier();

            private HEALTH_STATUS_IDVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return HEALTH_STATUS_ID.forNumber(i) != null;
            }
        }

        HEALTH_STATUS_ID(int i) {
            this.value = i;
        }

        public static HEALTH_STATUS_ID forNumber(int i) {
            switch (i) {
                case 0:
                    return S_NULL;
                case 1:
                    return SLEEP_CELL;
                case 2:
                    return PRESS_CELL;
                case 3:
                    return MOTION_CELL;
                case 4:
                    return HRV_CELL;
                case 5:
                    return BASE_CELL;
                case 6:
                    return MENSTRUAL_CELL;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<HEALTH_STATUS_ID> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return HEALTH_STATUS_IDVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static HEALTH_STATUS_ID valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum MODIFY_SOURCE implements Internal.EnumLite {
        NOT_MODIFY(0),
        FROM_APP(1),
        FROM_LIGHT(2),
        FROM_FULL(3),
        UNRECOGNIZED(-1);

        public static final int FROM_APP_VALUE = 1;
        public static final int FROM_FULL_VALUE = 3;
        public static final int FROM_LIGHT_VALUE = 2;
        public static final int NOT_MODIFY_VALUE = 0;
        private static final Internal.EnumLiteMap<MODIFY_SOURCE> internalValueMap = new Internal.EnumLiteMap<MODIFY_SOURCE>() { // from class: com.heytap.sportwatch.proto.RecommendProto.MODIFY_SOURCE.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public MODIFY_SOURCE findValueByNumber(int i) {
                return MODIFY_SOURCE.forNumber(i);
            }
        };
        private final int value;

        public static final class MODIFY_SOURCEVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new MODIFY_SOURCEVerifier();

            private MODIFY_SOURCEVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return MODIFY_SOURCE.forNumber(i) != null;
            }
        }

        MODIFY_SOURCE(int i) {
            this.value = i;
        }

        public static MODIFY_SOURCE forNumber(int i) {
            if (i == 0) {
                return NOT_MODIFY;
            }
            if (i == 1) {
                return FROM_APP;
            }
            if (i == 2) {
                return FROM_LIGHT;
            }
            if (i != 3) {
                return null;
            }
            return FROM_FULL;
        }

        public static Internal.EnumLiteMap<MODIFY_SOURCE> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return MODIFY_SOURCEVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static MODIFY_SOURCE valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum MOTION_HEALT_STATUS implements Internal.EnumLite {
        H_NULL(0),
        REAL_POOR(1),
        POOR(2),
        NORMAL(3),
        GOOD(4),
        EXCELLENT(5),
        UNRECOGNIZED(-1);

        public static final int EXCELLENT_VALUE = 5;
        public static final int GOOD_VALUE = 4;
        public static final int H_NULL_VALUE = 0;
        public static final int NORMAL_VALUE = 3;
        public static final int POOR_VALUE = 2;
        public static final int REAL_POOR_VALUE = 1;
        private static final Internal.EnumLiteMap<MOTION_HEALT_STATUS> internalValueMap = new Internal.EnumLiteMap<MOTION_HEALT_STATUS>() { // from class: com.heytap.sportwatch.proto.RecommendProto.MOTION_HEALT_STATUS.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public MOTION_HEALT_STATUS findValueByNumber(int i) {
                return MOTION_HEALT_STATUS.forNumber(i);
            }
        };
        private final int value;

        public static final class MOTION_HEALT_STATUSVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new MOTION_HEALT_STATUSVerifier();

            private MOTION_HEALT_STATUSVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return MOTION_HEALT_STATUS.forNumber(i) != null;
            }
        }

        MOTION_HEALT_STATUS(int i) {
            this.value = i;
        }

        public static MOTION_HEALT_STATUS forNumber(int i) {
            if (i == 0) {
                return H_NULL;
            }
            if (i == 1) {
                return REAL_POOR;
            }
            if (i == 2) {
                return POOR;
            }
            if (i == 3) {
                return NORMAL;
            }
            if (i == 4) {
                return GOOD;
            }
            if (i != 5) {
                return null;
            }
            return EXCELLENT;
        }

        public static Internal.EnumLiteMap<MOTION_HEALT_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return MOTION_HEALT_STATUSVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static MOTION_HEALT_STATUS valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum MOTION_POST_SPORTS_STATUS implements Internal.EnumLite {
        P_NULL(0),
        SHORT_LOW(1),
        MIDDLE_LOW(2),
        LONG_LOW(3),
        MIDDLE(4),
        HIGHT(5),
        ANAEROBIC(6),
        UNRECOGNIZED(-1);

        public static final int ANAEROBIC_VALUE = 6;
        public static final int HIGHT_VALUE = 5;
        public static final int LONG_LOW_VALUE = 3;
        public static final int MIDDLE_LOW_VALUE = 2;
        public static final int MIDDLE_VALUE = 4;
        public static final int P_NULL_VALUE = 0;
        public static final int SHORT_LOW_VALUE = 1;
        private static final Internal.EnumLiteMap<MOTION_POST_SPORTS_STATUS> internalValueMap = new Internal.EnumLiteMap<MOTION_POST_SPORTS_STATUS>() { // from class: com.heytap.sportwatch.proto.RecommendProto.MOTION_POST_SPORTS_STATUS.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public MOTION_POST_SPORTS_STATUS findValueByNumber(int i) {
                return MOTION_POST_SPORTS_STATUS.forNumber(i);
            }
        };
        private final int value;

        public static final class MOTION_POST_SPORTS_STATUSVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new MOTION_POST_SPORTS_STATUSVerifier();

            private MOTION_POST_SPORTS_STATUSVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return MOTION_POST_SPORTS_STATUS.forNumber(i) != null;
            }
        }

        MOTION_POST_SPORTS_STATUS(int i) {
            this.value = i;
        }

        public static MOTION_POST_SPORTS_STATUS forNumber(int i) {
            switch (i) {
                case 0:
                    return P_NULL;
                case 1:
                    return SHORT_LOW;
                case 2:
                    return MIDDLE_LOW;
                case 3:
                    return LONG_LOW;
                case 4:
                    return MIDDLE;
                case 5:
                    return HIGHT;
                case 6:
                    return ANAEROBIC;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<MOTION_POST_SPORTS_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return MOTION_POST_SPORTS_STATUSVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static MOTION_POST_SPORTS_STATUS valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum NORMAL_STATUS implements Internal.EnumLite {
        LEVEL_NONE(0),
        LEVEL_NORMAL(1),
        LEVEL_ABNORMAL(2),
        UNRECOGNIZED(-1);

        public static final int LEVEL_ABNORMAL_VALUE = 2;
        public static final int LEVEL_NONE_VALUE = 0;
        public static final int LEVEL_NORMAL_VALUE = 1;
        private static final Internal.EnumLiteMap<NORMAL_STATUS> internalValueMap = new Internal.EnumLiteMap<NORMAL_STATUS>() { // from class: com.heytap.sportwatch.proto.RecommendProto.NORMAL_STATUS.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public NORMAL_STATUS findValueByNumber(int i) {
                return NORMAL_STATUS.forNumber(i);
            }
        };
        private final int value;

        public static final class NORMAL_STATUSVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new NORMAL_STATUSVerifier();

            private NORMAL_STATUSVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return NORMAL_STATUS.forNumber(i) != null;
            }
        }

        NORMAL_STATUS(int i) {
            this.value = i;
        }

        public static NORMAL_STATUS forNumber(int i) {
            if (i == 0) {
                return LEVEL_NONE;
            }
            if (i == 1) {
                return LEVEL_NORMAL;
            }
            if (i != 2) {
                return null;
            }
            return LEVEL_ABNORMAL;
        }

        public static Internal.EnumLiteMap<NORMAL_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return NORMAL_STATUSVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static NORMAL_STATUS valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum QUESTION_ID implements Internal.EnumLite {
        Q_NULL(0),
        FAVO_SPORTS(1),
        MOTION_DISTANCE(2),
        MOTION_DURATION(3),
        MOTION_STATUS(4),
        UNRECOGNIZED(-1);

        public static final int FAVO_SPORTS_VALUE = 1;
        public static final int MOTION_DISTANCE_VALUE = 2;
        public static final int MOTION_DURATION_VALUE = 3;
        public static final int MOTION_STATUS_VALUE = 4;
        public static final int Q_NULL_VALUE = 0;
        private static final Internal.EnumLiteMap<QUESTION_ID> internalValueMap = new Internal.EnumLiteMap<QUESTION_ID>() { // from class: com.heytap.sportwatch.proto.RecommendProto.QUESTION_ID.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public QUESTION_ID findValueByNumber(int i) {
                return QUESTION_ID.forNumber(i);
            }
        };
        private final int value;

        public static final class QUESTION_IDVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new QUESTION_IDVerifier();

            private QUESTION_IDVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return QUESTION_ID.forNumber(i) != null;
            }
        }

        QUESTION_ID(int i) {
            this.value = i;
        }

        public static QUESTION_ID forNumber(int i) {
            if (i == 0) {
                return Q_NULL;
            }
            if (i == 1) {
                return FAVO_SPORTS;
            }
            if (i == 2) {
                return MOTION_DISTANCE;
            }
            if (i == 3) {
                return MOTION_DURATION;
            }
            if (i != 4) {
                return null;
            }
            return MOTION_STATUS;
        }

        public static Internal.EnumLiteMap<QUESTION_ID> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return QUESTION_IDVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static QUESTION_ID valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum REQUEST_TYPE implements Internal.EnumLite {
        REQUEST_NULL(0),
        REQUEST_FRONT(1),
        REQUEST_BACK(2),
        REQUEST_SYNC(3),
        UNRECOGNIZED(-1);

        public static final int REQUEST_BACK_VALUE = 2;
        public static final int REQUEST_FRONT_VALUE = 1;
        public static final int REQUEST_NULL_VALUE = 0;
        public static final int REQUEST_SYNC_VALUE = 3;
        private static final Internal.EnumLiteMap<REQUEST_TYPE> internalValueMap = new Internal.EnumLiteMap<REQUEST_TYPE>() { // from class: com.heytap.sportwatch.proto.RecommendProto.REQUEST_TYPE.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public REQUEST_TYPE findValueByNumber(int i) {
                return REQUEST_TYPE.forNumber(i);
            }
        };
        private final int value;

        public static final class REQUEST_TYPEVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new REQUEST_TYPEVerifier();

            private REQUEST_TYPEVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return REQUEST_TYPE.forNumber(i) != null;
            }
        }

        REQUEST_TYPE(int i) {
            this.value = i;
        }

        public static REQUEST_TYPE forNumber(int i) {
            if (i == 0) {
                return REQUEST_NULL;
            }
            if (i == 1) {
                return REQUEST_FRONT;
            }
            if (i == 2) {
                return REQUEST_BACK;
            }
            if (i != 3) {
                return null;
            }
            return REQUEST_SYNC;
        }

        public static Internal.EnumLiteMap<REQUEST_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return REQUEST_TYPEVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static REQUEST_TYPE valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum RecommendCmdId implements Internal.EnumLite {
        RECOMMEND_CMD_PLACE_HOLDER(0),
        CMD_SEND_QUESTION(56),
        CMD_RECEIVE_QUESTION(57),
        CMD_RECEIVE_HEALTH_INFO(58),
        CMD_DEVICE_REQUEST_SPORT_RECOMMEND(59),
        CMD_PHONE_SPORT_RECOMMEND_TO_DEVICE(60),
        CMD_GET_WATCH_FATMAX_SPORTS(90),
        CMD_SYNC_FATMAX_RECORD(91),
        CMD_PHONE_FEATURE_AVAILABILITY_TO_DEVICE(92),
        UNRECOGNIZED(-1);

        public static final int CMD_DEVICE_REQUEST_SPORT_RECOMMEND_VALUE = 59;
        public static final int CMD_GET_WATCH_FATMAX_SPORTS_VALUE = 90;
        public static final int CMD_PHONE_FEATURE_AVAILABILITY_TO_DEVICE_VALUE = 92;
        public static final int CMD_PHONE_SPORT_RECOMMEND_TO_DEVICE_VALUE = 60;
        public static final int CMD_RECEIVE_HEALTH_INFO_VALUE = 58;
        public static final int CMD_RECEIVE_QUESTION_VALUE = 57;
        public static final int CMD_SEND_QUESTION_VALUE = 56;
        public static final int CMD_SYNC_FATMAX_RECORD_VALUE = 91;
        public static final int RECOMMEND_CMD_PLACE_HOLDER_VALUE = 0;
        private static final Internal.EnumLiteMap<RecommendCmdId> internalValueMap = new Internal.EnumLiteMap<RecommendCmdId>() { // from class: com.heytap.sportwatch.proto.RecommendProto.RecommendCmdId.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public RecommendCmdId findValueByNumber(int i) {
                return RecommendCmdId.forNumber(i);
            }
        };
        private final int value;

        public static final class RecommendCmdIdVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new RecommendCmdIdVerifier();

            private RecommendCmdIdVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return RecommendCmdId.forNumber(i) != null;
            }
        }

        RecommendCmdId(int i) {
            this.value = i;
        }

        public static RecommendCmdId forNumber(int i) {
            if (i == 0) {
                return RECOMMEND_CMD_PLACE_HOLDER;
            }
            switch (i) {
                case 56:
                    return CMD_SEND_QUESTION;
                case 57:
                    return CMD_RECEIVE_QUESTION;
                case 58:
                    return CMD_RECEIVE_HEALTH_INFO;
                case 59:
                    return CMD_DEVICE_REQUEST_SPORT_RECOMMEND;
                case 60:
                    return CMD_PHONE_SPORT_RECOMMEND_TO_DEVICE;
                default:
                    switch (i) {
                        case 90:
                            return CMD_GET_WATCH_FATMAX_SPORTS;
                        case 91:
                            return CMD_SYNC_FATMAX_RECORD;
                        case 92:
                            return CMD_PHONE_FEATURE_AVAILABILITY_TO_DEVICE;
                        default:
                            return null;
                    }
            }
        }

        public static Internal.EnumLiteMap<RecommendCmdId> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return RecommendCmdIdVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static RecommendCmdId valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum RecommendServiceId implements Internal.EnumLite {
        RECOMMEND_SERVICE_PLACE_HOLDER(0),
        SID_RECOMMEND(4),
        UNRECOGNIZED(-1);

        public static final int RECOMMEND_SERVICE_PLACE_HOLDER_VALUE = 0;
        public static final int SID_RECOMMEND_VALUE = 4;
        private static final Internal.EnumLiteMap<RecommendServiceId> internalValueMap = new Internal.EnumLiteMap<RecommendServiceId>() { // from class: com.heytap.sportwatch.proto.RecommendProto.RecommendServiceId.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public RecommendServiceId findValueByNumber(int i) {
                return RecommendServiceId.forNumber(i);
            }
        };
        private final int value;

        public static final class RecommendServiceIdVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new RecommendServiceIdVerifier();

            private RecommendServiceIdVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return RecommendServiceId.forNumber(i) != null;
            }
        }

        RecommendServiceId(int i) {
            this.value = i;
        }

        public static RecommendServiceId forNumber(int i) {
            if (i == 0) {
                return RECOMMEND_SERVICE_PLACE_HOLDER;
            }
            if (i != 4) {
                return null;
            }
            return SID_RECOMMEND;
        }

        public static Internal.EnumLiteMap<RecommendServiceId> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return RecommendServiceIdVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static RecommendServiceId valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class WatchFatmaxSports extends GeneratedMessageLite<WatchFatmaxSports, Builder> implements WatchFatmaxSportsOrBuilder {
        private static final WatchFatmaxSports DEFAULT_INSTANCE;
        private static volatile Parser<WatchFatmaxSports> PARSER = null;
        public static final int SPORT_FIELD_NUMBER = 1;
        private int sportMemoizedSerializedSize = -1;
        private Internal.IntList sport_ = GeneratedMessageLite.emptyIntList();

        public static final class Builder extends GeneratedMessageLite.Builder<WatchFatmaxSports, Builder> implements WatchFatmaxSportsOrBuilder {
            public Builder addAllSport(Iterable<? extends Integer> iterable) {
                copyOnWrite();
                ((WatchFatmaxSports) this.instance).addAllSport(iterable);
                return this;
            }

            public Builder addSport(int i) {
                copyOnWrite();
                ((WatchFatmaxSports) this.instance).addSport(i);
                return this;
            }

            public Builder clearSport() {
                copyOnWrite();
                ((WatchFatmaxSports) this.instance).clearSport();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.WatchFatmaxSportsOrBuilder
            public int getSport(int i) {
                return ((WatchFatmaxSports) this.instance).getSport(i);
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.WatchFatmaxSportsOrBuilder
            public int getSportCount() {
                return ((WatchFatmaxSports) this.instance).getSportCount();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.WatchFatmaxSportsOrBuilder
            public List<Integer> getSportList() {
                return Collections.unmodifiableList(((WatchFatmaxSports) this.instance).getSportList());
            }

            public Builder setSport(int i, int i2) {
                copyOnWrite();
                ((WatchFatmaxSports) this.instance).setSport(i, i2);
                return this;
            }

            private Builder() {
                super(WatchFatmaxSports.DEFAULT_INSTANCE);
            }
        }

        static {
            WatchFatmaxSports watchFatmaxSports = new WatchFatmaxSports();
            DEFAULT_INSTANCE = watchFatmaxSports;
            GeneratedMessageLite.registerDefaultInstance(WatchFatmaxSports.class, watchFatmaxSports);
        }

        private WatchFatmaxSports() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllSport(Iterable<? extends Integer> iterable) {
            ensureSportIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.sport_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addSport(int i) {
            ensureSportIsMutable();
            this.sport_.addInt(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSport() {
            this.sport_ = GeneratedMessageLite.emptyIntList();
        }

        private void ensureSportIsMutable() {
            Internal.IntList intList = this.sport_;
            if (intList.isModifiable()) {
                return;
            }
            this.sport_ = GeneratedMessageLite.mutableCopy(intList);
        }

        public static WatchFatmaxSports getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WatchFatmaxSports parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WatchFatmaxSports) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchFatmaxSports parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WatchFatmaxSports) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WatchFatmaxSports> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSport(int i, int i2) {
            ensureSportIsMutable();
            this.sport_.setInt(i, i2);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WatchFatmaxSports();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001+", new Object[]{"sport_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WatchFatmaxSports> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WatchFatmaxSports.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.WatchFatmaxSportsOrBuilder
        public int getSport(int i) {
            return this.sport_.getInt(i);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.WatchFatmaxSportsOrBuilder
        public int getSportCount() {
            return this.sport_.size();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.WatchFatmaxSportsOrBuilder
        public List<Integer> getSportList() {
            return this.sport_;
        }

        public static Builder newBuilder(WatchFatmaxSports watchFatmaxSports) {
            return DEFAULT_INSTANCE.createBuilder(watchFatmaxSports);
        }

        public static WatchFatmaxSports parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFatmaxSports) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchFatmaxSports parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFatmaxSports) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WatchFatmaxSports parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WatchFatmaxSports) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static WatchFatmaxSports parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFatmaxSports) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WatchFatmaxSports parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WatchFatmaxSports) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WatchFatmaxSports parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchFatmaxSports) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WatchFatmaxSports parseFrom(InputStream inputStream) throws IOException {
            return (WatchFatmaxSports) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchFatmaxSports parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFatmaxSports) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchFatmaxSports parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WatchFatmaxSports) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WatchFatmaxSports parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchFatmaxSports) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WatchFatmaxSportsOrBuilder extends MessageLiteOrBuilder {
        int getSport(int i);

        int getSportCount();

        List<Integer> getSportList();
    }

    public static final class ai_guidance_res extends GeneratedMessageLite<ai_guidance_res, Builder> implements ai_guidance_resOrBuilder {
        public static final int ALL_RECOMMEND_FIELD_NUMBER = 3;
        public static final int ANS_TIMESTAMP_FIELD_NUMBER = 1;
        public static final int BASE_RECOMMEND_FIELD_NUMBER = 5;
        private static final ai_guidance_res DEFAULT_INSTANCE;
        private static volatile Parser<ai_guidance_res> PARSER = null;
        public static final int RECOMMEND_MOTION_FIELD_NUMBER = 6;
        public static final int REQUEST_FIELD_NUMBER = 7;
        public static final int RESULT_RES_TIMESTAMP_FIELD_NUMBER = 8;
        public static final int STATUS_FIELD_NUMBER = 2;
        public static final int TODAY_RECOMMEND_FIELD_NUMBER = 4;
        private int ansTimestamp_;
        private base_motion_rec baseRecommend_;
        private int bitField0_;
        private int request_;
        private int resultResTimestamp_;
        private int status_;
        private String allRecommend_ = "";
        private String todayRecommend_ = "";
        private Internal.ProtobufList<sports_rec> recommendMotion_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<ai_guidance_res, Builder> implements ai_guidance_resOrBuilder {
            public Builder addAllRecommendMotion(Iterable<? extends sports_rec> iterable) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).addAllRecommendMotion(iterable);
                return this;
            }

            public Builder addRecommendMotion(sports_rec sports_recVar) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).addRecommendMotion(sports_recVar);
                return this;
            }

            public Builder clearAllRecommend() {
                copyOnWrite();
                ((ai_guidance_res) this.instance).clearAllRecommend();
                return this;
            }

            public Builder clearAnsTimestamp() {
                copyOnWrite();
                ((ai_guidance_res) this.instance).clearAnsTimestamp();
                return this;
            }

            public Builder clearBaseRecommend() {
                copyOnWrite();
                ((ai_guidance_res) this.instance).clearBaseRecommend();
                return this;
            }

            public Builder clearRecommendMotion() {
                copyOnWrite();
                ((ai_guidance_res) this.instance).clearRecommendMotion();
                return this;
            }

            public Builder clearRequest() {
                copyOnWrite();
                ((ai_guidance_res) this.instance).clearRequest();
                return this;
            }

            public Builder clearResultResTimestamp() {
                copyOnWrite();
                ((ai_guidance_res) this.instance).clearResultResTimestamp();
                return this;
            }

            public Builder clearStatus() {
                copyOnWrite();
                ((ai_guidance_res) this.instance).clearStatus();
                return this;
            }

            public Builder clearTodayRecommend() {
                copyOnWrite();
                ((ai_guidance_res) this.instance).clearTodayRecommend();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
            public String getAllRecommend() {
                return ((ai_guidance_res) this.instance).getAllRecommend();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
            public ByteString getAllRecommendBytes() {
                return ((ai_guidance_res) this.instance).getAllRecommendBytes();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
            public int getAnsTimestamp() {
                return ((ai_guidance_res) this.instance).getAnsTimestamp();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
            public base_motion_rec getBaseRecommend() {
                return ((ai_guidance_res) this.instance).getBaseRecommend();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
            public sports_rec getRecommendMotion(int i) {
                return ((ai_guidance_res) this.instance).getRecommendMotion(i);
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
            public int getRecommendMotionCount() {
                return ((ai_guidance_res) this.instance).getRecommendMotionCount();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
            public List<sports_rec> getRecommendMotionList() {
                return Collections.unmodifiableList(((ai_guidance_res) this.instance).getRecommendMotionList());
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
            public REQUEST_TYPE getRequest() {
                return ((ai_guidance_res) this.instance).getRequest();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
            public int getRequestValue() {
                return ((ai_guidance_res) this.instance).getRequestValue();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
            public int getResultResTimestamp() {
                return ((ai_guidance_res) this.instance).getResultResTimestamp();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
            public GUIDANCE_RES getStatus() {
                return ((ai_guidance_res) this.instance).getStatus();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
            public int getStatusValue() {
                return ((ai_guidance_res) this.instance).getStatusValue();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
            public String getTodayRecommend() {
                return ((ai_guidance_res) this.instance).getTodayRecommend();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
            public ByteString getTodayRecommendBytes() {
                return ((ai_guidance_res) this.instance).getTodayRecommendBytes();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
            public boolean hasBaseRecommend() {
                return ((ai_guidance_res) this.instance).hasBaseRecommend();
            }

            public Builder mergeBaseRecommend(base_motion_rec base_motion_recVar) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).mergeBaseRecommend(base_motion_recVar);
                return this;
            }

            public Builder removeRecommendMotion(int i) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).removeRecommendMotion(i);
                return this;
            }

            public Builder setAllRecommend(String str) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).setAllRecommend(str);
                return this;
            }

            public Builder setAllRecommendBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((ai_guidance_res) this.instance).setAllRecommendBytes(byteString);
                return this;
            }

            public Builder setAnsTimestamp(int i) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).setAnsTimestamp(i);
                return this;
            }

            public Builder setBaseRecommend(base_motion_rec base_motion_recVar) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).setBaseRecommend(base_motion_recVar);
                return this;
            }

            public Builder setRecommendMotion(int i, sports_rec sports_recVar) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).setRecommendMotion(i, sports_recVar);
                return this;
            }

            public Builder setRequest(REQUEST_TYPE request_type) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).setRequest(request_type);
                return this;
            }

            public Builder setRequestValue(int i) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).setRequestValue(i);
                return this;
            }

            public Builder setResultResTimestamp(int i) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).setResultResTimestamp(i);
                return this;
            }

            public Builder setStatus(GUIDANCE_RES guidance_res) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).setStatus(guidance_res);
                return this;
            }

            public Builder setStatusValue(int i) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).setStatusValue(i);
                return this;
            }

            public Builder setTodayRecommend(String str) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).setTodayRecommend(str);
                return this;
            }

            public Builder setTodayRecommendBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((ai_guidance_res) this.instance).setTodayRecommendBytes(byteString);
                return this;
            }

            private Builder() {
                super(ai_guidance_res.DEFAULT_INSTANCE);
            }

            public Builder addRecommendMotion(int i, sports_rec sports_recVar) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).addRecommendMotion(i, sports_recVar);
                return this;
            }

            public Builder setBaseRecommend(base_motion_rec.Builder builder) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).setBaseRecommend(builder.build());
                return this;
            }

            public Builder setRecommendMotion(int i, sports_rec.Builder builder) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).setRecommendMotion(i, builder.build());
                return this;
            }

            public Builder addRecommendMotion(sports_rec.Builder builder) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).addRecommendMotion(builder.build());
                return this;
            }

            public Builder addRecommendMotion(int i, sports_rec.Builder builder) {
                copyOnWrite();
                ((ai_guidance_res) this.instance).addRecommendMotion(i, builder.build());
                return this;
            }
        }

        static {
            ai_guidance_res ai_guidance_resVar = new ai_guidance_res();
            DEFAULT_INSTANCE = ai_guidance_resVar;
            GeneratedMessageLite.registerDefaultInstance(ai_guidance_res.class, ai_guidance_resVar);
        }

        private ai_guidance_res() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllRecommendMotion(Iterable<? extends sports_rec> iterable) {
            ensureRecommendMotionIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.recommendMotion_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addRecommendMotion(sports_rec sports_recVar) {
            sports_recVar.getClass();
            ensureRecommendMotionIsMutable();
            this.recommendMotion_.add(sports_recVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAllRecommend() {
            this.allRecommend_ = getDefaultInstance().getAllRecommend();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAnsTimestamp() {
            this.ansTimestamp_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBaseRecommend() {
            this.baseRecommend_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRecommendMotion() {
            this.recommendMotion_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequest() {
            this.request_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResultResTimestamp() {
            this.resultResTimestamp_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStatus() {
            this.status_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTodayRecommend() {
            this.todayRecommend_ = getDefaultInstance().getTodayRecommend();
        }

        private void ensureRecommendMotionIsMutable() {
            Internal.ProtobufList<sports_rec> protobufList = this.recommendMotion_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.recommendMotion_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static ai_guidance_res getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeBaseRecommend(base_motion_rec base_motion_recVar) {
            base_motion_recVar.getClass();
            base_motion_rec base_motion_recVar2 = this.baseRecommend_;
            if (base_motion_recVar2 == null || base_motion_recVar2 == base_motion_rec.getDefaultInstance()) {
                this.baseRecommend_ = base_motion_recVar;
            } else {
                this.baseRecommend_ = base_motion_rec.newBuilder(this.baseRecommend_).mergeFrom((base_motion_rec.Builder) base_motion_recVar).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ai_guidance_res parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ai_guidance_res) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ai_guidance_res parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ai_guidance_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ai_guidance_res> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeRecommendMotion(int i) {
            ensureRecommendMotionIsMutable();
            this.recommendMotion_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAllRecommend(String str) {
            str.getClass();
            this.allRecommend_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAllRecommendBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.allRecommend_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAnsTimestamp(int i) {
            this.ansTimestamp_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseRecommend(base_motion_rec base_motion_recVar) {
            base_motion_recVar.getClass();
            this.baseRecommend_ = base_motion_recVar;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRecommendMotion(int i, sports_rec sports_recVar) {
            sports_recVar.getClass();
            ensureRecommendMotionIsMutable();
            this.recommendMotion_.set(i, sports_recVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequest(REQUEST_TYPE request_type) {
            this.request_ = request_type.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequestValue(int i) {
            this.request_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResultResTimestamp(int i) {
            this.resultResTimestamp_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatus(GUIDANCE_RES guidance_res) {
            this.status_ = guidance_res.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatusValue(int i) {
            this.status_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTodayRecommend(String str) {
            str.getClass();
            this.todayRecommend_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTodayRecommendBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.todayRecommend_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new ai_guidance_res();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u000b\u0002\f\u0003Ȉ\u0004Ȉ\u0005ဉ\u0000\u0006\u001b\u0007\f\b\u000b", new Object[]{"bitField0_", "ansTimestamp_", "status_", "allRecommend_", "todayRecommend_", "baseRecommend_", "recommendMotion_", sports_rec.class, "request_", "resultResTimestamp_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ai_guidance_res> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ai_guidance_res.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
        public String getAllRecommend() {
            return this.allRecommend_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
        public ByteString getAllRecommendBytes() {
            return ByteString.copyFromUtf8(this.allRecommend_);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
        public int getAnsTimestamp() {
            return this.ansTimestamp_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
        public base_motion_rec getBaseRecommend() {
            base_motion_rec base_motion_recVar = this.baseRecommend_;
            return base_motion_recVar == null ? base_motion_rec.getDefaultInstance() : base_motion_recVar;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
        public sports_rec getRecommendMotion(int i) {
            return this.recommendMotion_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
        public int getRecommendMotionCount() {
            return this.recommendMotion_.size();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
        public List<sports_rec> getRecommendMotionList() {
            return this.recommendMotion_;
        }

        public sports_recOrBuilder getRecommendMotionOrBuilder(int i) {
            return this.recommendMotion_.get(i);
        }

        public List<? extends sports_recOrBuilder> getRecommendMotionOrBuilderList() {
            return this.recommendMotion_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
        public REQUEST_TYPE getRequest() {
            REQUEST_TYPE request_typeForNumber = REQUEST_TYPE.forNumber(this.request_);
            return request_typeForNumber == null ? REQUEST_TYPE.UNRECOGNIZED : request_typeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
        public int getRequestValue() {
            return this.request_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
        public int getResultResTimestamp() {
            return this.resultResTimestamp_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
        public GUIDANCE_RES getStatus() {
            GUIDANCE_RES guidance_resForNumber = GUIDANCE_RES.forNumber(this.status_);
            return guidance_resForNumber == null ? GUIDANCE_RES.UNRECOGNIZED : guidance_resForNumber;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
        public int getStatusValue() {
            return this.status_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
        public String getTodayRecommend() {
            return this.todayRecommend_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
        public ByteString getTodayRecommendBytes() {
            return ByteString.copyFromUtf8(this.todayRecommend_);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.ai_guidance_resOrBuilder
        public boolean hasBaseRecommend() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(ai_guidance_res ai_guidance_resVar) {
            return DEFAULT_INSTANCE.createBuilder(ai_guidance_resVar);
        }

        public static ai_guidance_res parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ai_guidance_res) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ai_guidance_res parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ai_guidance_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ai_guidance_res parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ai_guidance_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addRecommendMotion(int i, sports_rec sports_recVar) {
            sports_recVar.getClass();
            ensureRecommendMotionIsMutable();
            this.recommendMotion_.add(i, sports_recVar);
        }

        public static ai_guidance_res parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ai_guidance_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ai_guidance_res parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ai_guidance_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ai_guidance_res parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ai_guidance_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ai_guidance_res parseFrom(InputStream inputStream) throws IOException {
            return (ai_guidance_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ai_guidance_res parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ai_guidance_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ai_guidance_res parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ai_guidance_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ai_guidance_res parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ai_guidance_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ai_guidance_resOrBuilder extends MessageLiteOrBuilder {
        String getAllRecommend();

        ByteString getAllRecommendBytes();

        int getAnsTimestamp();

        base_motion_rec getBaseRecommend();

        sports_rec getRecommendMotion(int i);

        int getRecommendMotionCount();

        List<sports_rec> getRecommendMotionList();

        REQUEST_TYPE getRequest();

        int getRequestValue();

        int getResultResTimestamp();

        GUIDANCE_RES getStatus();

        int getStatusValue();

        String getTodayRecommend();

        ByteString getTodayRecommendBytes();

        boolean hasBaseRecommend();
    }

    public static final class base_info extends GeneratedMessageLite<base_info, Builder> implements base_infoOrBuilder {
        public static final int DATA_FIELD_NUMBER = 2;
        private static final base_info DEFAULT_INSTANCE;
        private static volatile Parser<base_info> PARSER = null;
        public static final int P_INFO_FIELD_NUMBER = 1;
        public static final int VERSION_FIELD_NUMBER = 3;
        private int bitField0_;
        private question_naire data_;
        private purpose_info pInfo_;
        private int version_;

        public static final class Builder extends GeneratedMessageLite.Builder<base_info, Builder> implements base_infoOrBuilder {
            public Builder clearData() {
                copyOnWrite();
                ((base_info) this.instance).clearData();
                return this;
            }

            public Builder clearPInfo() {
                copyOnWrite();
                ((base_info) this.instance).clearPInfo();
                return this;
            }

            public Builder clearVersion() {
                copyOnWrite();
                ((base_info) this.instance).clearVersion();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.base_infoOrBuilder
            public question_naire getData() {
                return ((base_info) this.instance).getData();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.base_infoOrBuilder
            public purpose_info getPInfo() {
                return ((base_info) this.instance).getPInfo();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.base_infoOrBuilder
            public int getVersion() {
                return ((base_info) this.instance).getVersion();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.base_infoOrBuilder
            public boolean hasData() {
                return ((base_info) this.instance).hasData();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.base_infoOrBuilder
            public boolean hasPInfo() {
                return ((base_info) this.instance).hasPInfo();
            }

            public Builder mergeData(question_naire question_naireVar) {
                copyOnWrite();
                ((base_info) this.instance).mergeData(question_naireVar);
                return this;
            }

            public Builder mergePInfo(purpose_info purpose_infoVar) {
                copyOnWrite();
                ((base_info) this.instance).mergePInfo(purpose_infoVar);
                return this;
            }

            public Builder setData(question_naire question_naireVar) {
                copyOnWrite();
                ((base_info) this.instance).setData(question_naireVar);
                return this;
            }

            public Builder setPInfo(purpose_info purpose_infoVar) {
                copyOnWrite();
                ((base_info) this.instance).setPInfo(purpose_infoVar);
                return this;
            }

            public Builder setVersion(int i) {
                copyOnWrite();
                ((base_info) this.instance).setVersion(i);
                return this;
            }

            private Builder() {
                super(base_info.DEFAULT_INSTANCE);
            }

            public Builder setData(question_naire.Builder builder) {
                copyOnWrite();
                ((base_info) this.instance).setData(builder.build());
                return this;
            }

            public Builder setPInfo(purpose_info.Builder builder) {
                copyOnWrite();
                ((base_info) this.instance).setPInfo(builder.build());
                return this;
            }
        }

        static {
            base_info base_infoVar = new base_info();
            DEFAULT_INSTANCE = base_infoVar;
            GeneratedMessageLite.registerDefaultInstance(base_info.class, base_infoVar);
        }

        private base_info() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPInfo() {
            this.pInfo_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVersion() {
            this.version_ = 0;
        }

        public static base_info getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeData(question_naire question_naireVar) {
            question_naireVar.getClass();
            question_naire question_naireVar2 = this.data_;
            if (question_naireVar2 == null || question_naireVar2 == question_naire.getDefaultInstance()) {
                this.data_ = question_naireVar;
            } else {
                this.data_ = question_naire.newBuilder(this.data_).mergeFrom((question_naire.Builder) question_naireVar).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergePInfo(purpose_info purpose_infoVar) {
            purpose_infoVar.getClass();
            purpose_info purpose_infoVar2 = this.pInfo_;
            if (purpose_infoVar2 == null || purpose_infoVar2 == purpose_info.getDefaultInstance()) {
                this.pInfo_ = purpose_infoVar;
            } else {
                this.pInfo_ = purpose_info.newBuilder(this.pInfo_).mergeFrom((purpose_info.Builder) purpose_infoVar).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static base_info parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (base_info) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static base_info parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (base_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<base_info> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(question_naire question_naireVar) {
            question_naireVar.getClass();
            this.data_ = question_naireVar;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPInfo(purpose_info purpose_infoVar) {
            purpose_infoVar.getClass();
            this.pInfo_ = purpose_infoVar;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVersion(int i) {
            this.version_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new base_info();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u000b", new Object[]{"bitField0_", "pInfo_", "data_", "version_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<base_info> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (base_info.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.base_infoOrBuilder
        public question_naire getData() {
            question_naire question_naireVar = this.data_;
            return question_naireVar == null ? question_naire.getDefaultInstance() : question_naireVar;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.base_infoOrBuilder
        public purpose_info getPInfo() {
            purpose_info purpose_infoVar = this.pInfo_;
            return purpose_infoVar == null ? purpose_info.getDefaultInstance() : purpose_infoVar;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.base_infoOrBuilder
        public int getVersion() {
            return this.version_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.base_infoOrBuilder
        public boolean hasData() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.base_infoOrBuilder
        public boolean hasPInfo() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(base_info base_infoVar) {
            return DEFAULT_INSTANCE.createBuilder(base_infoVar);
        }

        public static base_info parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (base_info) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static base_info parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (base_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static base_info parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (base_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static base_info parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (base_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static base_info parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (base_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static base_info parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (base_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static base_info parseFrom(InputStream inputStream) throws IOException {
            return (base_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static base_info parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (base_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static base_info parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (base_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static base_info parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (base_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface base_infoOrBuilder extends MessageLiteOrBuilder {
        question_naire getData();

        purpose_info getPInfo();

        int getVersion();

        boolean hasData();

        boolean hasPInfo();
    }

    public static final class base_motion_rec extends GeneratedMessageLite<base_motion_rec, Builder> implements base_motion_recOrBuilder {
        private static final base_motion_rec DEFAULT_INSTANCE;
        public static final int DURATION_FIELD_NUMBER = 2;
        public static final int HR_FIELD_NUMBER = 1;
        private static volatile Parser<base_motion_rec> PARSER;
        private int bitField0_;
        private dur_section duration_;
        private sport_strength hr_;

        public static final class Builder extends GeneratedMessageLite.Builder<base_motion_rec, Builder> implements base_motion_recOrBuilder {
            public Builder clearDuration() {
                copyOnWrite();
                ((base_motion_rec) this.instance).clearDuration();
                return this;
            }

            public Builder clearHr() {
                copyOnWrite();
                ((base_motion_rec) this.instance).clearHr();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.base_motion_recOrBuilder
            public dur_section getDuration() {
                return ((base_motion_rec) this.instance).getDuration();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.base_motion_recOrBuilder
            public sport_strength getHr() {
                return ((base_motion_rec) this.instance).getHr();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.base_motion_recOrBuilder
            public boolean hasDuration() {
                return ((base_motion_rec) this.instance).hasDuration();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.base_motion_recOrBuilder
            public boolean hasHr() {
                return ((base_motion_rec) this.instance).hasHr();
            }

            public Builder mergeDuration(dur_section dur_sectionVar) {
                copyOnWrite();
                ((base_motion_rec) this.instance).mergeDuration(dur_sectionVar);
                return this;
            }

            public Builder mergeHr(sport_strength sport_strengthVar) {
                copyOnWrite();
                ((base_motion_rec) this.instance).mergeHr(sport_strengthVar);
                return this;
            }

            public Builder setDuration(dur_section dur_sectionVar) {
                copyOnWrite();
                ((base_motion_rec) this.instance).setDuration(dur_sectionVar);
                return this;
            }

            public Builder setHr(sport_strength sport_strengthVar) {
                copyOnWrite();
                ((base_motion_rec) this.instance).setHr(sport_strengthVar);
                return this;
            }

            private Builder() {
                super(base_motion_rec.DEFAULT_INSTANCE);
            }

            public Builder setDuration(dur_section.Builder builder) {
                copyOnWrite();
                ((base_motion_rec) this.instance).setDuration(builder.build());
                return this;
            }

            public Builder setHr(sport_strength.Builder builder) {
                copyOnWrite();
                ((base_motion_rec) this.instance).setHr(builder.build());
                return this;
            }
        }

        static {
            base_motion_rec base_motion_recVar = new base_motion_rec();
            DEFAULT_INSTANCE = base_motion_recVar;
            GeneratedMessageLite.registerDefaultInstance(base_motion_rec.class, base_motion_recVar);
        }

        private base_motion_rec() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDuration() {
            this.duration_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHr() {
            this.hr_ = null;
            this.bitField0_ &= -2;
        }

        public static base_motion_rec getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeDuration(dur_section dur_sectionVar) {
            dur_sectionVar.getClass();
            dur_section dur_sectionVar2 = this.duration_;
            if (dur_sectionVar2 == null || dur_sectionVar2 == dur_section.getDefaultInstance()) {
                this.duration_ = dur_sectionVar;
            } else {
                this.duration_ = dur_section.newBuilder(this.duration_).mergeFrom((dur_section.Builder) dur_sectionVar).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHr(sport_strength sport_strengthVar) {
            sport_strengthVar.getClass();
            sport_strength sport_strengthVar2 = this.hr_;
            if (sport_strengthVar2 == null || sport_strengthVar2 == sport_strength.getDefaultInstance()) {
                this.hr_ = sport_strengthVar;
            } else {
                this.hr_ = sport_strength.newBuilder(this.hr_).mergeFrom((sport_strength.Builder) sport_strengthVar).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static base_motion_rec parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (base_motion_rec) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static base_motion_rec parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (base_motion_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<base_motion_rec> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDuration(dur_section dur_sectionVar) {
            dur_sectionVar.getClass();
            this.duration_ = dur_sectionVar;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHr(sport_strength sport_strengthVar) {
            sport_strengthVar.getClass();
            this.hr_ = sport_strengthVar;
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new base_motion_rec();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "hr_", "duration_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<base_motion_rec> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (base_motion_rec.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.base_motion_recOrBuilder
        public dur_section getDuration() {
            dur_section dur_sectionVar = this.duration_;
            return dur_sectionVar == null ? dur_section.getDefaultInstance() : dur_sectionVar;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.base_motion_recOrBuilder
        public sport_strength getHr() {
            sport_strength sport_strengthVar = this.hr_;
            return sport_strengthVar == null ? sport_strength.getDefaultInstance() : sport_strengthVar;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.base_motion_recOrBuilder
        public boolean hasDuration() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.base_motion_recOrBuilder
        public boolean hasHr() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(base_motion_rec base_motion_recVar) {
            return DEFAULT_INSTANCE.createBuilder(base_motion_recVar);
        }

        public static base_motion_rec parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (base_motion_rec) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static base_motion_rec parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (base_motion_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static base_motion_rec parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (base_motion_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static base_motion_rec parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (base_motion_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static base_motion_rec parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (base_motion_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static base_motion_rec parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (base_motion_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static base_motion_rec parseFrom(InputStream inputStream) throws IOException {
            return (base_motion_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static base_motion_rec parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (base_motion_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static base_motion_rec parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (base_motion_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static base_motion_rec parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (base_motion_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface base_motion_recOrBuilder extends MessageLiteOrBuilder {
        dur_section getDuration();

        sport_strength getHr();

        boolean hasDuration();

        boolean hasHr();
    }

    public static final class blood_pressure_data extends GeneratedMessageLite<blood_pressure_data, Builder> implements blood_pressure_dataOrBuilder {
        public static final int DATA_FIELD_NUMBER = 1;
        private static final blood_pressure_data DEFAULT_INSTANCE;
        private static volatile Parser<blood_pressure_data> PARSER = null;
        public static final int STATUS_RANGE_FIELD_NUMBER = 2;
        private int dataMemoizedSerializedSize = -1;
        private Internal.IntList data_ = GeneratedMessageLite.emptyIntList();
        private Internal.ProtobufList<int_pair> statusRange_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<blood_pressure_data, Builder> implements blood_pressure_dataOrBuilder {
            public Builder addAllData(Iterable<? extends Integer> iterable) {
                copyOnWrite();
                ((blood_pressure_data) this.instance).addAllData(iterable);
                return this;
            }

            public Builder addAllStatusRange(Iterable<? extends int_pair> iterable) {
                copyOnWrite();
                ((blood_pressure_data) this.instance).addAllStatusRange(iterable);
                return this;
            }

            public Builder addData(int i) {
                copyOnWrite();
                ((blood_pressure_data) this.instance).addData(i);
                return this;
            }

            public Builder addStatusRange(int_pair int_pairVar) {
                copyOnWrite();
                ((blood_pressure_data) this.instance).addStatusRange(int_pairVar);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((blood_pressure_data) this.instance).clearData();
                return this;
            }

            public Builder clearStatusRange() {
                copyOnWrite();
                ((blood_pressure_data) this.instance).clearStatusRange();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.blood_pressure_dataOrBuilder
            public int getData(int i) {
                return ((blood_pressure_data) this.instance).getData(i);
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.blood_pressure_dataOrBuilder
            public int getDataCount() {
                return ((blood_pressure_data) this.instance).getDataCount();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.blood_pressure_dataOrBuilder
            public List<Integer> getDataList() {
                return Collections.unmodifiableList(((blood_pressure_data) this.instance).getDataList());
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.blood_pressure_dataOrBuilder
            public int_pair getStatusRange(int i) {
                return ((blood_pressure_data) this.instance).getStatusRange(i);
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.blood_pressure_dataOrBuilder
            public int getStatusRangeCount() {
                return ((blood_pressure_data) this.instance).getStatusRangeCount();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.blood_pressure_dataOrBuilder
            public List<int_pair> getStatusRangeList() {
                return Collections.unmodifiableList(((blood_pressure_data) this.instance).getStatusRangeList());
            }

            public Builder removeStatusRange(int i) {
                copyOnWrite();
                ((blood_pressure_data) this.instance).removeStatusRange(i);
                return this;
            }

            public Builder setData(int i, int i2) {
                copyOnWrite();
                ((blood_pressure_data) this.instance).setData(i, i2);
                return this;
            }

            public Builder setStatusRange(int i, int_pair int_pairVar) {
                copyOnWrite();
                ((blood_pressure_data) this.instance).setStatusRange(i, int_pairVar);
                return this;
            }

            private Builder() {
                super(blood_pressure_data.DEFAULT_INSTANCE);
            }

            public Builder addStatusRange(int i, int_pair int_pairVar) {
                copyOnWrite();
                ((blood_pressure_data) this.instance).addStatusRange(i, int_pairVar);
                return this;
            }

            public Builder setStatusRange(int i, int_pair.Builder builder) {
                copyOnWrite();
                ((blood_pressure_data) this.instance).setStatusRange(i, builder.build());
                return this;
            }

            public Builder addStatusRange(int_pair.Builder builder) {
                copyOnWrite();
                ((blood_pressure_data) this.instance).addStatusRange(builder.build());
                return this;
            }

            public Builder addStatusRange(int i, int_pair.Builder builder) {
                copyOnWrite();
                ((blood_pressure_data) this.instance).addStatusRange(i, builder.build());
                return this;
            }
        }

        static {
            blood_pressure_data blood_pressure_dataVar = new blood_pressure_data();
            DEFAULT_INSTANCE = blood_pressure_dataVar;
            GeneratedMessageLite.registerDefaultInstance(blood_pressure_data.class, blood_pressure_dataVar);
        }

        private blood_pressure_data() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllData(Iterable<? extends Integer> iterable) {
            ensureDataIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllStatusRange(Iterable<? extends int_pair> iterable) {
            ensureStatusRangeIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.statusRange_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addData(int i) {
            ensureDataIsMutable();
            this.data_.addInt(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addStatusRange(int_pair int_pairVar) {
            int_pairVar.getClass();
            ensureStatusRangeIsMutable();
            this.statusRange_.add(int_pairVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = GeneratedMessageLite.emptyIntList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStatusRange() {
            this.statusRange_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureDataIsMutable() {
            Internal.IntList intList = this.data_;
            if (intList.isModifiable()) {
                return;
            }
            this.data_ = GeneratedMessageLite.mutableCopy(intList);
        }

        private void ensureStatusRangeIsMutable() {
            Internal.ProtobufList<int_pair> protobufList = this.statusRange_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.statusRange_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static blood_pressure_data getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static blood_pressure_data parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (blood_pressure_data) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static blood_pressure_data parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (blood_pressure_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<blood_pressure_data> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeStatusRange(int i) {
            ensureStatusRangeIsMutable();
            this.statusRange_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(int i, int i2) {
            ensureDataIsMutable();
            this.data_.setInt(i, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatusRange(int i, int_pair int_pairVar) {
            int_pairVar.getClass();
            ensureStatusRangeIsMutable();
            this.statusRange_.set(i, int_pairVar);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new blood_pressure_data();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001+\u0002\u001b", new Object[]{"data_", "statusRange_", int_pair.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<blood_pressure_data> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (blood_pressure_data.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.blood_pressure_dataOrBuilder
        public int getData(int i) {
            return this.data_.getInt(i);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.blood_pressure_dataOrBuilder
        public int getDataCount() {
            return this.data_.size();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.blood_pressure_dataOrBuilder
        public List<Integer> getDataList() {
            return this.data_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.blood_pressure_dataOrBuilder
        public int_pair getStatusRange(int i) {
            return this.statusRange_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.blood_pressure_dataOrBuilder
        public int getStatusRangeCount() {
            return this.statusRange_.size();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.blood_pressure_dataOrBuilder
        public List<int_pair> getStatusRangeList() {
            return this.statusRange_;
        }

        public int_pairOrBuilder getStatusRangeOrBuilder(int i) {
            return this.statusRange_.get(i);
        }

        public List<? extends int_pairOrBuilder> getStatusRangeOrBuilderList() {
            return this.statusRange_;
        }

        public static Builder newBuilder(blood_pressure_data blood_pressure_dataVar) {
            return DEFAULT_INSTANCE.createBuilder(blood_pressure_dataVar);
        }

        public static blood_pressure_data parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (blood_pressure_data) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static blood_pressure_data parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (blood_pressure_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static blood_pressure_data parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (blood_pressure_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addStatusRange(int i, int_pair int_pairVar) {
            int_pairVar.getClass();
            ensureStatusRangeIsMutable();
            this.statusRange_.add(i, int_pairVar);
        }

        public static blood_pressure_data parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (blood_pressure_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static blood_pressure_data parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (blood_pressure_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static blood_pressure_data parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (blood_pressure_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static blood_pressure_data parseFrom(InputStream inputStream) throws IOException {
            return (blood_pressure_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static blood_pressure_data parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (blood_pressure_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static blood_pressure_data parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (blood_pressure_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static blood_pressure_data parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (blood_pressure_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface blood_pressure_dataOrBuilder extends MessageLiteOrBuilder {
        int getData(int i);

        int getDataCount();

        List<Integer> getDataList();

        int_pair getStatusRange(int i);

        int getStatusRangeCount();

        List<int_pair> getStatusRangeList();
    }

    public static final class com_entry_cell extends GeneratedMessageLite<com_entry_cell, Builder> implements com_entry_cellOrBuilder {
        public static final int DATA_FIELD_NUMBER = 1;
        private static final com_entry_cell DEFAULT_INSTANCE;
        private static volatile Parser<com_entry_cell> PARSER;
        private Internal.ProtobufList<entry_cell> data_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<com_entry_cell, Builder> implements com_entry_cellOrBuilder {
            public Builder addAllData(Iterable<? extends entry_cell> iterable) {
                copyOnWrite();
                ((com_entry_cell) this.instance).addAllData(iterable);
                return this;
            }

            public Builder addData(entry_cell entry_cellVar) {
                copyOnWrite();
                ((com_entry_cell) this.instance).addData(entry_cellVar);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((com_entry_cell) this.instance).clearData();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.com_entry_cellOrBuilder
            public entry_cell getData(int i) {
                return ((com_entry_cell) this.instance).getData(i);
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.com_entry_cellOrBuilder
            public int getDataCount() {
                return ((com_entry_cell) this.instance).getDataCount();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.com_entry_cellOrBuilder
            public List<entry_cell> getDataList() {
                return Collections.unmodifiableList(((com_entry_cell) this.instance).getDataList());
            }

            public Builder removeData(int i) {
                copyOnWrite();
                ((com_entry_cell) this.instance).removeData(i);
                return this;
            }

            public Builder setData(int i, entry_cell entry_cellVar) {
                copyOnWrite();
                ((com_entry_cell) this.instance).setData(i, entry_cellVar);
                return this;
            }

            private Builder() {
                super(com_entry_cell.DEFAULT_INSTANCE);
            }

            public Builder addData(int i, entry_cell entry_cellVar) {
                copyOnWrite();
                ((com_entry_cell) this.instance).addData(i, entry_cellVar);
                return this;
            }

            public Builder setData(int i, entry_cell.Builder builder) {
                copyOnWrite();
                ((com_entry_cell) this.instance).setData(i, builder.build());
                return this;
            }

            public Builder addData(entry_cell.Builder builder) {
                copyOnWrite();
                ((com_entry_cell) this.instance).addData(builder.build());
                return this;
            }

            public Builder addData(int i, entry_cell.Builder builder) {
                copyOnWrite();
                ((com_entry_cell) this.instance).addData(i, builder.build());
                return this;
            }
        }

        static {
            com_entry_cell com_entry_cellVar = new com_entry_cell();
            DEFAULT_INSTANCE = com_entry_cellVar;
            GeneratedMessageLite.registerDefaultInstance(com_entry_cell.class, com_entry_cellVar);
        }

        private com_entry_cell() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllData(Iterable<? extends entry_cell> iterable) {
            ensureDataIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addData(entry_cell entry_cellVar) {
            entry_cellVar.getClass();
            ensureDataIsMutable();
            this.data_.add(entry_cellVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureDataIsMutable() {
            Internal.ProtobufList<entry_cell> protobufList = this.data_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static com_entry_cell getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static com_entry_cell parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (com_entry_cell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static com_entry_cell parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (com_entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<com_entry_cell> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeData(int i) {
            ensureDataIsMutable();
            this.data_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(int i, entry_cell entry_cellVar) {
            entry_cellVar.getClass();
            ensureDataIsMutable();
            this.data_.set(i, entry_cellVar);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new com_entry_cell();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", entry_cell.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<com_entry_cell> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (com_entry_cell.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.com_entry_cellOrBuilder
        public entry_cell getData(int i) {
            return this.data_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.com_entry_cellOrBuilder
        public int getDataCount() {
            return this.data_.size();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.com_entry_cellOrBuilder
        public List<entry_cell> getDataList() {
            return this.data_;
        }

        public entry_cellOrBuilder getDataOrBuilder(int i) {
            return this.data_.get(i);
        }

        public List<? extends entry_cellOrBuilder> getDataOrBuilderList() {
            return this.data_;
        }

        public static Builder newBuilder(com_entry_cell com_entry_cellVar) {
            return DEFAULT_INSTANCE.createBuilder(com_entry_cellVar);
        }

        public static com_entry_cell parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (com_entry_cell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static com_entry_cell parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (com_entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static com_entry_cell parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (com_entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addData(int i, entry_cell entry_cellVar) {
            entry_cellVar.getClass();
            ensureDataIsMutable();
            this.data_.add(i, entry_cellVar);
        }

        public static com_entry_cell parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (com_entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static com_entry_cell parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (com_entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static com_entry_cell parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (com_entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static com_entry_cell parseFrom(InputStream inputStream) throws IOException {
            return (com_entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static com_entry_cell parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (com_entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static com_entry_cell parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (com_entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static com_entry_cell parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (com_entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface com_entry_cellOrBuilder extends MessageLiteOrBuilder {
        entry_cell getData(int i);

        int getDataCount();

        List<entry_cell> getDataList();
    }

    public static final class composite_cell extends GeneratedMessageLite<composite_cell, Builder> implements composite_cellOrBuilder {
        public static final int DATA_FIELD_NUMBER = 1;
        private static final composite_cell DEFAULT_INSTANCE;
        private static volatile Parser<composite_cell> PARSER;
        private Internal.ProtobufList<health_single_cell> data_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<composite_cell, Builder> implements composite_cellOrBuilder {
            public Builder addAllData(Iterable<? extends health_single_cell> iterable) {
                copyOnWrite();
                ((composite_cell) this.instance).addAllData(iterable);
                return this;
            }

            public Builder addData(health_single_cell health_single_cellVar) {
                copyOnWrite();
                ((composite_cell) this.instance).addData(health_single_cellVar);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((composite_cell) this.instance).clearData();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.composite_cellOrBuilder
            public health_single_cell getData(int i) {
                return ((composite_cell) this.instance).getData(i);
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.composite_cellOrBuilder
            public int getDataCount() {
                return ((composite_cell) this.instance).getDataCount();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.composite_cellOrBuilder
            public List<health_single_cell> getDataList() {
                return Collections.unmodifiableList(((composite_cell) this.instance).getDataList());
            }

            public Builder removeData(int i) {
                copyOnWrite();
                ((composite_cell) this.instance).removeData(i);
                return this;
            }

            public Builder setData(int i, health_single_cell health_single_cellVar) {
                copyOnWrite();
                ((composite_cell) this.instance).setData(i, health_single_cellVar);
                return this;
            }

            private Builder() {
                super(composite_cell.DEFAULT_INSTANCE);
            }

            public Builder addData(int i, health_single_cell health_single_cellVar) {
                copyOnWrite();
                ((composite_cell) this.instance).addData(i, health_single_cellVar);
                return this;
            }

            public Builder setData(int i, health_single_cell.Builder builder) {
                copyOnWrite();
                ((composite_cell) this.instance).setData(i, builder.build());
                return this;
            }

            public Builder addData(health_single_cell.Builder builder) {
                copyOnWrite();
                ((composite_cell) this.instance).addData(builder.build());
                return this;
            }

            public Builder addData(int i, health_single_cell.Builder builder) {
                copyOnWrite();
                ((composite_cell) this.instance).addData(i, builder.build());
                return this;
            }
        }

        static {
            composite_cell composite_cellVar = new composite_cell();
            DEFAULT_INSTANCE = composite_cellVar;
            GeneratedMessageLite.registerDefaultInstance(composite_cell.class, composite_cellVar);
        }

        private composite_cell() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllData(Iterable<? extends health_single_cell> iterable) {
            ensureDataIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addData(health_single_cell health_single_cellVar) {
            health_single_cellVar.getClass();
            ensureDataIsMutable();
            this.data_.add(health_single_cellVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureDataIsMutable() {
            Internal.ProtobufList<health_single_cell> protobufList = this.data_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static composite_cell getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static composite_cell parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (composite_cell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static composite_cell parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (composite_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<composite_cell> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeData(int i) {
            ensureDataIsMutable();
            this.data_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(int i, health_single_cell health_single_cellVar) {
            health_single_cellVar.getClass();
            ensureDataIsMutable();
            this.data_.set(i, health_single_cellVar);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new composite_cell();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", health_single_cell.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<composite_cell> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (composite_cell.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.composite_cellOrBuilder
        public health_single_cell getData(int i) {
            return this.data_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.composite_cellOrBuilder
        public int getDataCount() {
            return this.data_.size();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.composite_cellOrBuilder
        public List<health_single_cell> getDataList() {
            return this.data_;
        }

        public health_single_cellOrBuilder getDataOrBuilder(int i) {
            return this.data_.get(i);
        }

        public List<? extends health_single_cellOrBuilder> getDataOrBuilderList() {
            return this.data_;
        }

        public static Builder newBuilder(composite_cell composite_cellVar) {
            return DEFAULT_INSTANCE.createBuilder(composite_cellVar);
        }

        public static composite_cell parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (composite_cell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static composite_cell parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (composite_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static composite_cell parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (composite_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addData(int i, health_single_cell health_single_cellVar) {
            health_single_cellVar.getClass();
            ensureDataIsMutable();
            this.data_.add(i, health_single_cellVar);
        }

        public static composite_cell parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (composite_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static composite_cell parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (composite_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static composite_cell parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (composite_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static composite_cell parseFrom(InputStream inputStream) throws IOException {
            return (composite_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static composite_cell parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (composite_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static composite_cell parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (composite_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static composite_cell parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (composite_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface composite_cellOrBuilder extends MessageLiteOrBuilder {
        health_single_cell getData(int i);

        int getDataCount();

        List<health_single_cell> getDataList();
    }

    public static final class dur_section extends GeneratedMessageLite<dur_section, Builder> implements dur_sectionOrBuilder {
        private static final dur_section DEFAULT_INSTANCE;
        public static final int MAX_DURATION_FIELD_NUMBER = 2;
        public static final int MIN_DURATION_FIELD_NUMBER = 1;
        private static volatile Parser<dur_section> PARSER;
        private int maxDuration_;
        private int minDuration_;

        public static final class Builder extends GeneratedMessageLite.Builder<dur_section, Builder> implements dur_sectionOrBuilder {
            public Builder clearMaxDuration() {
                copyOnWrite();
                ((dur_section) this.instance).clearMaxDuration();
                return this;
            }

            public Builder clearMinDuration() {
                copyOnWrite();
                ((dur_section) this.instance).clearMinDuration();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.dur_sectionOrBuilder
            public int getMaxDuration() {
                return ((dur_section) this.instance).getMaxDuration();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.dur_sectionOrBuilder
            public int getMinDuration() {
                return ((dur_section) this.instance).getMinDuration();
            }

            public Builder setMaxDuration(int i) {
                copyOnWrite();
                ((dur_section) this.instance).setMaxDuration(i);
                return this;
            }

            public Builder setMinDuration(int i) {
                copyOnWrite();
                ((dur_section) this.instance).setMinDuration(i);
                return this;
            }

            private Builder() {
                super(dur_section.DEFAULT_INSTANCE);
            }
        }

        static {
            dur_section dur_sectionVar = new dur_section();
            DEFAULT_INSTANCE = dur_sectionVar;
            GeneratedMessageLite.registerDefaultInstance(dur_section.class, dur_sectionVar);
        }

        private dur_section() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMaxDuration() {
            this.maxDuration_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMinDuration() {
            this.minDuration_ = 0;
        }

        public static dur_section getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static dur_section parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (dur_section) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static dur_section parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (dur_section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<dur_section> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMaxDuration(int i) {
            this.maxDuration_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMinDuration(int i) {
            this.minDuration_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new dur_section();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"minDuration_", "maxDuration_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<dur_section> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (dur_section.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.dur_sectionOrBuilder
        public int getMaxDuration() {
            return this.maxDuration_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.dur_sectionOrBuilder
        public int getMinDuration() {
            return this.minDuration_;
        }

        public static Builder newBuilder(dur_section dur_sectionVar) {
            return DEFAULT_INSTANCE.createBuilder(dur_sectionVar);
        }

        public static dur_section parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (dur_section) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static dur_section parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (dur_section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static dur_section parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (dur_section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static dur_section parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (dur_section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static dur_section parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (dur_section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static dur_section parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (dur_section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static dur_section parseFrom(InputStream inputStream) throws IOException {
            return (dur_section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static dur_section parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (dur_section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static dur_section parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (dur_section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static dur_section parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (dur_section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface dur_sectionOrBuilder extends MessageLiteOrBuilder {
        int getMaxDuration();

        int getMinDuration();
    }

    public static final class entry_cell extends GeneratedMessageLite<entry_cell, Builder> implements entry_cellOrBuilder {
        private static final entry_cell DEFAULT_INSTANCE;
        public static final int ENTRY_STR_FIELD_NUMBER = 2;
        public static final int LANG_CODE_FIELD_NUMBER = 1;
        private static volatile Parser<entry_cell> PARSER;
        private String langCode_ = "";
        private String entryStr_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<entry_cell, Builder> implements entry_cellOrBuilder {
            public Builder clearEntryStr() {
                copyOnWrite();
                ((entry_cell) this.instance).clearEntryStr();
                return this;
            }

            public Builder clearLangCode() {
                copyOnWrite();
                ((entry_cell) this.instance).clearLangCode();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.entry_cellOrBuilder
            public String getEntryStr() {
                return ((entry_cell) this.instance).getEntryStr();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.entry_cellOrBuilder
            public ByteString getEntryStrBytes() {
                return ((entry_cell) this.instance).getEntryStrBytes();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.entry_cellOrBuilder
            public String getLangCode() {
                return ((entry_cell) this.instance).getLangCode();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.entry_cellOrBuilder
            public ByteString getLangCodeBytes() {
                return ((entry_cell) this.instance).getLangCodeBytes();
            }

            public Builder setEntryStr(String str) {
                copyOnWrite();
                ((entry_cell) this.instance).setEntryStr(str);
                return this;
            }

            public Builder setEntryStrBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((entry_cell) this.instance).setEntryStrBytes(byteString);
                return this;
            }

            public Builder setLangCode(String str) {
                copyOnWrite();
                ((entry_cell) this.instance).setLangCode(str);
                return this;
            }

            public Builder setLangCodeBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((entry_cell) this.instance).setLangCodeBytes(byteString);
                return this;
            }

            private Builder() {
                super(entry_cell.DEFAULT_INSTANCE);
            }
        }

        static {
            entry_cell entry_cellVar = new entry_cell();
            DEFAULT_INSTANCE = entry_cellVar;
            GeneratedMessageLite.registerDefaultInstance(entry_cell.class, entry_cellVar);
        }

        private entry_cell() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEntryStr() {
            this.entryStr_ = getDefaultInstance().getEntryStr();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLangCode() {
            this.langCode_ = getDefaultInstance().getLangCode();
        }

        public static entry_cell getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static entry_cell parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (entry_cell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static entry_cell parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<entry_cell> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEntryStr(String str) {
            str.getClass();
            this.entryStr_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEntryStrBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.entryStr_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLangCode(String str) {
            str.getClass();
            this.langCode_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLangCodeBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.langCode_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new entry_cell();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"langCode_", "entryStr_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<entry_cell> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (entry_cell.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.entry_cellOrBuilder
        public String getEntryStr() {
            return this.entryStr_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.entry_cellOrBuilder
        public ByteString getEntryStrBytes() {
            return ByteString.copyFromUtf8(this.entryStr_);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.entry_cellOrBuilder
        public String getLangCode() {
            return this.langCode_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.entry_cellOrBuilder
        public ByteString getLangCodeBytes() {
            return ByteString.copyFromUtf8(this.langCode_);
        }

        public static Builder newBuilder(entry_cell entry_cellVar) {
            return DEFAULT_INSTANCE.createBuilder(entry_cellVar);
        }

        public static entry_cell parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (entry_cell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static entry_cell parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static entry_cell parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static entry_cell parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static entry_cell parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static entry_cell parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static entry_cell parseFrom(InputStream inputStream) throws IOException {
            return (entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static entry_cell parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static entry_cell parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static entry_cell parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (entry_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface entry_cellOrBuilder extends MessageLiteOrBuilder {
        String getEntryStr();

        ByteString getEntryStrBytes();

        String getLangCode();

        ByteString getLangCodeBytes();
    }

    public static final class entry_data extends GeneratedMessageLite<entry_data, Builder> implements entry_dataOrBuilder {
        private static final entry_data DEFAULT_INSTANCE;
        public static final int DEFAULT_STR_FIELD_NUMBER = 2;
        public static final int ENTRY_ID_FIELD_NUMBER = 1;
        private static volatile Parser<entry_data> PARSER = null;
        public static final int TRANS_FIELD_NUMBER = 3;
        private int bitField0_;
        private String defaultStr_ = "";
        private int entryId_;
        private com_entry_cell trans_;

        public static final class Builder extends GeneratedMessageLite.Builder<entry_data, Builder> implements entry_dataOrBuilder {
            public Builder clearDefaultStr() {
                copyOnWrite();
                ((entry_data) this.instance).clearDefaultStr();
                return this;
            }

            public Builder clearEntryId() {
                copyOnWrite();
                ((entry_data) this.instance).clearEntryId();
                return this;
            }

            public Builder clearTrans() {
                copyOnWrite();
                ((entry_data) this.instance).clearTrans();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.entry_dataOrBuilder
            public String getDefaultStr() {
                return ((entry_data) this.instance).getDefaultStr();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.entry_dataOrBuilder
            public ByteString getDefaultStrBytes() {
                return ((entry_data) this.instance).getDefaultStrBytes();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.entry_dataOrBuilder
            public int getEntryId() {
                return ((entry_data) this.instance).getEntryId();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.entry_dataOrBuilder
            public com_entry_cell getTrans() {
                return ((entry_data) this.instance).getTrans();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.entry_dataOrBuilder
            public boolean hasTrans() {
                return ((entry_data) this.instance).hasTrans();
            }

            public Builder mergeTrans(com_entry_cell com_entry_cellVar) {
                copyOnWrite();
                ((entry_data) this.instance).mergeTrans(com_entry_cellVar);
                return this;
            }

            public Builder setDefaultStr(String str) {
                copyOnWrite();
                ((entry_data) this.instance).setDefaultStr(str);
                return this;
            }

            public Builder setDefaultStrBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((entry_data) this.instance).setDefaultStrBytes(byteString);
                return this;
            }

            public Builder setEntryId(int i) {
                copyOnWrite();
                ((entry_data) this.instance).setEntryId(i);
                return this;
            }

            public Builder setTrans(com_entry_cell com_entry_cellVar) {
                copyOnWrite();
                ((entry_data) this.instance).setTrans(com_entry_cellVar);
                return this;
            }

            private Builder() {
                super(entry_data.DEFAULT_INSTANCE);
            }

            public Builder setTrans(com_entry_cell.Builder builder) {
                copyOnWrite();
                ((entry_data) this.instance).setTrans(builder.build());
                return this;
            }
        }

        static {
            entry_data entry_dataVar = new entry_data();
            DEFAULT_INSTANCE = entry_dataVar;
            GeneratedMessageLite.registerDefaultInstance(entry_data.class, entry_dataVar);
        }

        private entry_data() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDefaultStr() {
            this.defaultStr_ = getDefaultInstance().getDefaultStr();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEntryId() {
            this.entryId_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTrans() {
            this.trans_ = null;
            this.bitField0_ &= -2;
        }

        public static entry_data getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeTrans(com_entry_cell com_entry_cellVar) {
            com_entry_cellVar.getClass();
            com_entry_cell com_entry_cellVar2 = this.trans_;
            if (com_entry_cellVar2 == null || com_entry_cellVar2 == com_entry_cell.getDefaultInstance()) {
                this.trans_ = com_entry_cellVar;
            } else {
                this.trans_ = com_entry_cell.newBuilder(this.trans_).mergeFrom((com_entry_cell.Builder) com_entry_cellVar).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static entry_data parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (entry_data) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static entry_data parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<entry_data> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDefaultStr(String str) {
            str.getClass();
            this.defaultStr_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDefaultStrBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.defaultStr_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEntryId(int i) {
            this.entryId_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTrans(com_entry_cell com_entry_cellVar) {
            com_entry_cellVar.getClass();
            this.trans_ = com_entry_cellVar;
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new entry_data();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003ဉ\u0000", new Object[]{"bitField0_", "entryId_", "defaultStr_", "trans_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<entry_data> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (entry_data.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.entry_dataOrBuilder
        public String getDefaultStr() {
            return this.defaultStr_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.entry_dataOrBuilder
        public ByteString getDefaultStrBytes() {
            return ByteString.copyFromUtf8(this.defaultStr_);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.entry_dataOrBuilder
        public int getEntryId() {
            return this.entryId_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.entry_dataOrBuilder
        public com_entry_cell getTrans() {
            com_entry_cell com_entry_cellVar = this.trans_;
            return com_entry_cellVar == null ? com_entry_cell.getDefaultInstance() : com_entry_cellVar;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.entry_dataOrBuilder
        public boolean hasTrans() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(entry_data entry_dataVar) {
            return DEFAULT_INSTANCE.createBuilder(entry_dataVar);
        }

        public static entry_data parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (entry_data) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static entry_data parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static entry_data parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static entry_data parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static entry_data parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static entry_data parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static entry_data parseFrom(InputStream inputStream) throws IOException {
            return (entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static entry_data parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static entry_data parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static entry_data parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface entry_dataOrBuilder extends MessageLiteOrBuilder {
        String getDefaultStr();

        ByteString getDefaultStrBytes();

        int getEntryId();

        com_entry_cell getTrans();

        boolean hasTrans();
    }

    public static final class entry_w_time extends GeneratedMessageLite<entry_w_time, Builder> implements entry_w_timeOrBuilder {
        private static final entry_w_time DEFAULT_INSTANCE;
        public static final int END_TIME_FIELD_NUMBER = 2;
        public static final int ENTRY_FIELD_NUMBER = 4;
        public static final int ENTRY_ID_FIELD_NUMBER = 3;
        private static volatile Parser<entry_w_time> PARSER = null;
        public static final int START_TIME_FIELD_NUMBER = 1;
        private int bitField0_;
        private int endTime_;
        private int entryId_;
        private entry_data entry_;
        private int startTime_;

        public static final class Builder extends GeneratedMessageLite.Builder<entry_w_time, Builder> implements entry_w_timeOrBuilder {
            public Builder clearEndTime() {
                copyOnWrite();
                ((entry_w_time) this.instance).clearEndTime();
                return this;
            }

            public Builder clearEntry() {
                copyOnWrite();
                ((entry_w_time) this.instance).clearEntry();
                return this;
            }

            public Builder clearEntryId() {
                copyOnWrite();
                ((entry_w_time) this.instance).clearEntryId();
                return this;
            }

            public Builder clearStartTime() {
                copyOnWrite();
                ((entry_w_time) this.instance).clearStartTime();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.entry_w_timeOrBuilder
            public int getEndTime() {
                return ((entry_w_time) this.instance).getEndTime();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.entry_w_timeOrBuilder
            public entry_data getEntry() {
                return ((entry_w_time) this.instance).getEntry();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.entry_w_timeOrBuilder
            public int getEntryId() {
                return ((entry_w_time) this.instance).getEntryId();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.entry_w_timeOrBuilder
            public int getStartTime() {
                return ((entry_w_time) this.instance).getStartTime();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.entry_w_timeOrBuilder
            public boolean hasEntry() {
                return ((entry_w_time) this.instance).hasEntry();
            }

            public Builder mergeEntry(entry_data entry_dataVar) {
                copyOnWrite();
                ((entry_w_time) this.instance).mergeEntry(entry_dataVar);
                return this;
            }

            public Builder setEndTime(int i) {
                copyOnWrite();
                ((entry_w_time) this.instance).setEndTime(i);
                return this;
            }

            public Builder setEntry(entry_data entry_dataVar) {
                copyOnWrite();
                ((entry_w_time) this.instance).setEntry(entry_dataVar);
                return this;
            }

            public Builder setEntryId(int i) {
                copyOnWrite();
                ((entry_w_time) this.instance).setEntryId(i);
                return this;
            }

            public Builder setStartTime(int i) {
                copyOnWrite();
                ((entry_w_time) this.instance).setStartTime(i);
                return this;
            }

            private Builder() {
                super(entry_w_time.DEFAULT_INSTANCE);
            }

            public Builder setEntry(entry_data.Builder builder) {
                copyOnWrite();
                ((entry_w_time) this.instance).setEntry(builder.build());
                return this;
            }
        }

        static {
            entry_w_time entry_w_timeVar = new entry_w_time();
            DEFAULT_INSTANCE = entry_w_timeVar;
            GeneratedMessageLite.registerDefaultInstance(entry_w_time.class, entry_w_timeVar);
        }

        private entry_w_time() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEndTime() {
            this.endTime_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEntry() {
            this.entry_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEntryId() {
            this.entryId_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStartTime() {
            this.startTime_ = 0;
        }

        public static entry_w_time getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeEntry(entry_data entry_dataVar) {
            entry_dataVar.getClass();
            entry_data entry_dataVar2 = this.entry_;
            if (entry_dataVar2 == null || entry_dataVar2 == entry_data.getDefaultInstance()) {
                this.entry_ = entry_dataVar;
            } else {
                this.entry_ = entry_data.newBuilder(this.entry_).mergeFrom((entry_data.Builder) entry_dataVar).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static entry_w_time parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (entry_w_time) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static entry_w_time parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (entry_w_time) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<entry_w_time> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEndTime(int i) {
            this.endTime_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEntry(entry_data entry_dataVar) {
            entry_dataVar.getClass();
            this.entry_ = entry_dataVar;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEntryId(int i) {
            this.entryId_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStartTime(int i) {
            this.startTime_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new entry_w_time();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\u000b\u0004ဉ\u0000", new Object[]{"bitField0_", "startTime_", "endTime_", "entryId_", "entry_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<entry_w_time> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (entry_w_time.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.entry_w_timeOrBuilder
        public int getEndTime() {
            return this.endTime_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.entry_w_timeOrBuilder
        public entry_data getEntry() {
            entry_data entry_dataVar = this.entry_;
            return entry_dataVar == null ? entry_data.getDefaultInstance() : entry_dataVar;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.entry_w_timeOrBuilder
        public int getEntryId() {
            return this.entryId_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.entry_w_timeOrBuilder
        public int getStartTime() {
            return this.startTime_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.entry_w_timeOrBuilder
        public boolean hasEntry() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(entry_w_time entry_w_timeVar) {
            return DEFAULT_INSTANCE.createBuilder(entry_w_timeVar);
        }

        public static entry_w_time parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (entry_w_time) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static entry_w_time parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (entry_w_time) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static entry_w_time parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (entry_w_time) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static entry_w_time parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (entry_w_time) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static entry_w_time parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (entry_w_time) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static entry_w_time parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (entry_w_time) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static entry_w_time parseFrom(InputStream inputStream) throws IOException {
            return (entry_w_time) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static entry_w_time parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (entry_w_time) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static entry_w_time parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (entry_w_time) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static entry_w_time parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (entry_w_time) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface entry_w_timeOrBuilder extends MessageLiteOrBuilder {
        int getEndTime();

        entry_data getEntry();

        int getEntryId();

        int getStartTime();

        boolean hasEntry();
    }

    public static final class fatmax_hr_info extends GeneratedMessageLite<fatmax_hr_info, Builder> implements fatmax_hr_infoOrBuilder {
        private static final fatmax_hr_info DEFAULT_INSTANCE;
        public static final int MAX_HR_FIELD_NUMBER = 2;
        public static final int MIN_HR_FIELD_NUMBER = 1;
        private static volatile Parser<fatmax_hr_info> PARSER;
        private int maxHr_;
        private int minHr_;

        public static final class Builder extends GeneratedMessageLite.Builder<fatmax_hr_info, Builder> implements fatmax_hr_infoOrBuilder {
            public Builder clearMaxHr() {
                copyOnWrite();
                ((fatmax_hr_info) this.instance).clearMaxHr();
                return this;
            }

            public Builder clearMinHr() {
                copyOnWrite();
                ((fatmax_hr_info) this.instance).clearMinHr();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.fatmax_hr_infoOrBuilder
            public int getMaxHr() {
                return ((fatmax_hr_info) this.instance).getMaxHr();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.fatmax_hr_infoOrBuilder
            public int getMinHr() {
                return ((fatmax_hr_info) this.instance).getMinHr();
            }

            public Builder setMaxHr(int i) {
                copyOnWrite();
                ((fatmax_hr_info) this.instance).setMaxHr(i);
                return this;
            }

            public Builder setMinHr(int i) {
                copyOnWrite();
                ((fatmax_hr_info) this.instance).setMinHr(i);
                return this;
            }

            private Builder() {
                super(fatmax_hr_info.DEFAULT_INSTANCE);
            }
        }

        static {
            fatmax_hr_info fatmax_hr_infoVar = new fatmax_hr_info();
            DEFAULT_INSTANCE = fatmax_hr_infoVar;
            GeneratedMessageLite.registerDefaultInstance(fatmax_hr_info.class, fatmax_hr_infoVar);
        }

        private fatmax_hr_info() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMaxHr() {
            this.maxHr_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMinHr() {
            this.minHr_ = 0;
        }

        public static fatmax_hr_info getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static fatmax_hr_info parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (fatmax_hr_info) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static fatmax_hr_info parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (fatmax_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<fatmax_hr_info> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMaxHr(int i) {
            this.maxHr_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMinHr(int i) {
            this.minHr_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new fatmax_hr_info();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"minHr_", "maxHr_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<fatmax_hr_info> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (fatmax_hr_info.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.fatmax_hr_infoOrBuilder
        public int getMaxHr() {
            return this.maxHr_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.fatmax_hr_infoOrBuilder
        public int getMinHr() {
            return this.minHr_;
        }

        public static Builder newBuilder(fatmax_hr_info fatmax_hr_infoVar) {
            return DEFAULT_INSTANCE.createBuilder(fatmax_hr_infoVar);
        }

        public static fatmax_hr_info parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (fatmax_hr_info) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static fatmax_hr_info parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (fatmax_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static fatmax_hr_info parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (fatmax_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static fatmax_hr_info parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (fatmax_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static fatmax_hr_info parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (fatmax_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static fatmax_hr_info parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (fatmax_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static fatmax_hr_info parseFrom(InputStream inputStream) throws IOException {
            return (fatmax_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static fatmax_hr_info parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (fatmax_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static fatmax_hr_info parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (fatmax_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static fatmax_hr_info parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (fatmax_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface fatmax_hr_infoOrBuilder extends MessageLiteOrBuilder {
        int getMaxHr();

        int getMinHr();
    }

    public static final class feature_availability_info extends GeneratedMessageLite<feature_availability_info, Builder> implements feature_availability_infoOrBuilder {
        private static final feature_availability_info DEFAULT_INSTANCE;
        public static final int FEATURES_FIELD_NUMBER = 2;
        private static volatile Parser<feature_availability_info> PARSER = null;
        public static final int PROTOCOL_VERSION_FIELD_NUMBER = 1;
        private Internal.ProtobufList<feature_availability_item> features_ = GeneratedMessageLite.emptyProtobufList();
        private int protocolVersion_;

        public static final class Builder extends GeneratedMessageLite.Builder<feature_availability_info, Builder> implements feature_availability_infoOrBuilder {
            public Builder addAllFeatures(Iterable<? extends feature_availability_item> iterable) {
                copyOnWrite();
                ((feature_availability_info) this.instance).addAllFeatures(iterable);
                return this;
            }

            public Builder addFeatures(feature_availability_item feature_availability_itemVar) {
                copyOnWrite();
                ((feature_availability_info) this.instance).addFeatures(feature_availability_itemVar);
                return this;
            }

            public Builder clearFeatures() {
                copyOnWrite();
                ((feature_availability_info) this.instance).clearFeatures();
                return this;
            }

            public Builder clearProtocolVersion() {
                copyOnWrite();
                ((feature_availability_info) this.instance).clearProtocolVersion();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.feature_availability_infoOrBuilder
            public feature_availability_item getFeatures(int i) {
                return ((feature_availability_info) this.instance).getFeatures(i);
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.feature_availability_infoOrBuilder
            public int getFeaturesCount() {
                return ((feature_availability_info) this.instance).getFeaturesCount();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.feature_availability_infoOrBuilder
            public List<feature_availability_item> getFeaturesList() {
                return Collections.unmodifiableList(((feature_availability_info) this.instance).getFeaturesList());
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.feature_availability_infoOrBuilder
            public int getProtocolVersion() {
                return ((feature_availability_info) this.instance).getProtocolVersion();
            }

            public Builder removeFeatures(int i) {
                copyOnWrite();
                ((feature_availability_info) this.instance).removeFeatures(i);
                return this;
            }

            public Builder setFeatures(int i, feature_availability_item feature_availability_itemVar) {
                copyOnWrite();
                ((feature_availability_info) this.instance).setFeatures(i, feature_availability_itemVar);
                return this;
            }

            public Builder setProtocolVersion(int i) {
                copyOnWrite();
                ((feature_availability_info) this.instance).setProtocolVersion(i);
                return this;
            }

            private Builder() {
                super(feature_availability_info.DEFAULT_INSTANCE);
            }

            public Builder addFeatures(int i, feature_availability_item feature_availability_itemVar) {
                copyOnWrite();
                ((feature_availability_info) this.instance).addFeatures(i, feature_availability_itemVar);
                return this;
            }

            public Builder setFeatures(int i, feature_availability_item.Builder builder) {
                copyOnWrite();
                ((feature_availability_info) this.instance).setFeatures(i, builder.build());
                return this;
            }

            public Builder addFeatures(feature_availability_item.Builder builder) {
                copyOnWrite();
                ((feature_availability_info) this.instance).addFeatures(builder.build());
                return this;
            }

            public Builder addFeatures(int i, feature_availability_item.Builder builder) {
                copyOnWrite();
                ((feature_availability_info) this.instance).addFeatures(i, builder.build());
                return this;
            }
        }

        static {
            feature_availability_info feature_availability_infoVar = new feature_availability_info();
            DEFAULT_INSTANCE = feature_availability_infoVar;
            GeneratedMessageLite.registerDefaultInstance(feature_availability_info.class, feature_availability_infoVar);
        }

        private feature_availability_info() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllFeatures(Iterable<? extends feature_availability_item> iterable) {
            ensureFeaturesIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.features_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addFeatures(feature_availability_item feature_availability_itemVar) {
            feature_availability_itemVar.getClass();
            ensureFeaturesIsMutable();
            this.features_.add(feature_availability_itemVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFeatures() {
            this.features_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearProtocolVersion() {
            this.protocolVersion_ = 0;
        }

        private void ensureFeaturesIsMutable() {
            Internal.ProtobufList<feature_availability_item> protobufList = this.features_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.features_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static feature_availability_info getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static feature_availability_info parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (feature_availability_info) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static feature_availability_info parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (feature_availability_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<feature_availability_info> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeFeatures(int i) {
            ensureFeaturesIsMutable();
            this.features_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeatures(int i, feature_availability_item feature_availability_itemVar) {
            feature_availability_itemVar.getClass();
            ensureFeaturesIsMutable();
            this.features_.set(i, feature_availability_itemVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProtocolVersion(int i) {
            this.protocolVersion_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new feature_availability_info();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u0004\u0002\u001b", new Object[]{"protocolVersion_", "features_", feature_availability_item.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<feature_availability_info> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (feature_availability_info.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.feature_availability_infoOrBuilder
        public feature_availability_item getFeatures(int i) {
            return this.features_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.feature_availability_infoOrBuilder
        public int getFeaturesCount() {
            return this.features_.size();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.feature_availability_infoOrBuilder
        public List<feature_availability_item> getFeaturesList() {
            return this.features_;
        }

        public feature_availability_itemOrBuilder getFeaturesOrBuilder(int i) {
            return this.features_.get(i);
        }

        public List<? extends feature_availability_itemOrBuilder> getFeaturesOrBuilderList() {
            return this.features_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.feature_availability_infoOrBuilder
        public int getProtocolVersion() {
            return this.protocolVersion_;
        }

        public static Builder newBuilder(feature_availability_info feature_availability_infoVar) {
            return DEFAULT_INSTANCE.createBuilder(feature_availability_infoVar);
        }

        public static feature_availability_info parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (feature_availability_info) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static feature_availability_info parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (feature_availability_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static feature_availability_info parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (feature_availability_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addFeatures(int i, feature_availability_item feature_availability_itemVar) {
            feature_availability_itemVar.getClass();
            ensureFeaturesIsMutable();
            this.features_.add(i, feature_availability_itemVar);
        }

        public static feature_availability_info parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (feature_availability_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static feature_availability_info parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (feature_availability_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static feature_availability_info parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (feature_availability_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static feature_availability_info parseFrom(InputStream inputStream) throws IOException {
            return (feature_availability_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static feature_availability_info parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (feature_availability_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static feature_availability_info parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (feature_availability_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static feature_availability_info parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (feature_availability_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface feature_availability_infoOrBuilder extends MessageLiteOrBuilder {
        feature_availability_item getFeatures(int i);

        int getFeaturesCount();

        List<feature_availability_item> getFeaturesList();

        int getProtocolVersion();
    }

    public static final class feature_availability_item extends GeneratedMessageLite<feature_availability_item, Builder> implements feature_availability_itemOrBuilder {
        public static final int AVAILABILITY_CODE_FIELD_NUMBER = 3;
        private static final feature_availability_item DEFAULT_INSTANCE;
        public static final int FEATURE_CODE_FIELD_NUMBER = 1;
        public static final int FEATURE_ID_FIELD_NUMBER = 2;
        private static volatile Parser<feature_availability_item> PARSER;
        private int availabilityCode_;
        private int featureCode_;
        private String featureId_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<feature_availability_item, Builder> implements feature_availability_itemOrBuilder {
            public Builder clearAvailabilityCode() {
                copyOnWrite();
                ((feature_availability_item) this.instance).clearAvailabilityCode();
                return this;
            }

            public Builder clearFeatureCode() {
                copyOnWrite();
                ((feature_availability_item) this.instance).clearFeatureCode();
                return this;
            }

            public Builder clearFeatureId() {
                copyOnWrite();
                ((feature_availability_item) this.instance).clearFeatureId();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.feature_availability_itemOrBuilder
            public int getAvailabilityCode() {
                return ((feature_availability_item) this.instance).getAvailabilityCode();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.feature_availability_itemOrBuilder
            public int getFeatureCode() {
                return ((feature_availability_item) this.instance).getFeatureCode();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.feature_availability_itemOrBuilder
            public String getFeatureId() {
                return ((feature_availability_item) this.instance).getFeatureId();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.feature_availability_itemOrBuilder
            public ByteString getFeatureIdBytes() {
                return ((feature_availability_item) this.instance).getFeatureIdBytes();
            }

            public Builder setAvailabilityCode(int i) {
                copyOnWrite();
                ((feature_availability_item) this.instance).setAvailabilityCode(i);
                return this;
            }

            public Builder setFeatureCode(int i) {
                copyOnWrite();
                ((feature_availability_item) this.instance).setFeatureCode(i);
                return this;
            }

            public Builder setFeatureId(String str) {
                copyOnWrite();
                ((feature_availability_item) this.instance).setFeatureId(str);
                return this;
            }

            public Builder setFeatureIdBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((feature_availability_item) this.instance).setFeatureIdBytes(byteString);
                return this;
            }

            private Builder() {
                super(feature_availability_item.DEFAULT_INSTANCE);
            }
        }

        static {
            feature_availability_item feature_availability_itemVar = new feature_availability_item();
            DEFAULT_INSTANCE = feature_availability_itemVar;
            GeneratedMessageLite.registerDefaultInstance(feature_availability_item.class, feature_availability_itemVar);
        }

        private feature_availability_item() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAvailabilityCode() {
            this.availabilityCode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFeatureCode() {
            this.featureCode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFeatureId() {
            this.featureId_ = getDefaultInstance().getFeatureId();
        }

        public static feature_availability_item getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static feature_availability_item parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (feature_availability_item) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static feature_availability_item parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (feature_availability_item) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<feature_availability_item> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAvailabilityCode(int i) {
            this.availabilityCode_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeatureCode(int i) {
            this.featureCode_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeatureId(String str) {
            str.getClass();
            this.featureId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeatureIdBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.featureId_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new feature_availability_item();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003\u0004", new Object[]{"featureCode_", "featureId_", "availabilityCode_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<feature_availability_item> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (feature_availability_item.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.feature_availability_itemOrBuilder
        public int getAvailabilityCode() {
            return this.availabilityCode_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.feature_availability_itemOrBuilder
        public int getFeatureCode() {
            return this.featureCode_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.feature_availability_itemOrBuilder
        public String getFeatureId() {
            return this.featureId_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.feature_availability_itemOrBuilder
        public ByteString getFeatureIdBytes() {
            return ByteString.copyFromUtf8(this.featureId_);
        }

        public static Builder newBuilder(feature_availability_item feature_availability_itemVar) {
            return DEFAULT_INSTANCE.createBuilder(feature_availability_itemVar);
        }

        public static feature_availability_item parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (feature_availability_item) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static feature_availability_item parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (feature_availability_item) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static feature_availability_item parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (feature_availability_item) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static feature_availability_item parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (feature_availability_item) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static feature_availability_item parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (feature_availability_item) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static feature_availability_item parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (feature_availability_item) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static feature_availability_item parseFrom(InputStream inputStream) throws IOException {
            return (feature_availability_item) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static feature_availability_item parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (feature_availability_item) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static feature_availability_item parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (feature_availability_item) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static feature_availability_item parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (feature_availability_item) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface feature_availability_itemOrBuilder extends MessageLiteOrBuilder {
        int getAvailabilityCode();

        int getFeatureCode();

        String getFeatureId();

        ByteString getFeatureIdBytes();
    }

    public static final class health_cell extends GeneratedMessageLite<health_cell, Builder> implements health_cellOrBuilder {
        public static final int C_DATA_FIELD_NUMBER = 5;
        private static final health_cell DEFAULT_INSTANCE;
        public static final int HEALTH_DATA_FIELD_NUMBER = 4;
        public static final int HEALTH_ID_FIELD_NUMBER = 1;
        public static final int HEALTH_LEVEL_FIELD_NUMBER = 2;
        public static final int H_DATA_FIELD_NUMBER = 7;
        public static final int IS_NOR_FIELD_NUMBER = 3;
        public static final int M_DATA_FIELD_NUMBER = 8;
        private static volatile Parser<health_cell> PARSER = null;
        public static final int S_DATA_FIELD_NUMBER = 6;
        private int healthId_;
        private int healthLevel_;
        private int isNor_;
        private int payloadCase_ = 0;
        private Object payload_;

        public static final class Builder extends GeneratedMessageLite.Builder<health_cell, Builder> implements health_cellOrBuilder {
            public Builder clearCData() {
                copyOnWrite();
                ((health_cell) this.instance).clearCData();
                return this;
            }

            public Builder clearHData() {
                copyOnWrite();
                ((health_cell) this.instance).clearHData();
                return this;
            }

            public Builder clearHealthData() {
                copyOnWrite();
                ((health_cell) this.instance).clearHealthData();
                return this;
            }

            public Builder clearHealthId() {
                copyOnWrite();
                ((health_cell) this.instance).clearHealthId();
                return this;
            }

            public Builder clearHealthLevel() {
                copyOnWrite();
                ((health_cell) this.instance).clearHealthLevel();
                return this;
            }

            public Builder clearIsNor() {
                copyOnWrite();
                ((health_cell) this.instance).clearIsNor();
                return this;
            }

            public Builder clearMData() {
                copyOnWrite();
                ((health_cell) this.instance).clearMData();
                return this;
            }

            public Builder clearPayload() {
                copyOnWrite();
                ((health_cell) this.instance).clearPayload();
                return this;
            }

            public Builder clearSData() {
                copyOnWrite();
                ((health_cell) this.instance).clearSData();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
            public composite_cell getCData() {
                return ((health_cell) this.instance).getCData();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
            public hrv_cell getHData() {
                return ((health_cell) this.instance).getHData();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
            public int getHealthData() {
                return ((health_cell) this.instance).getHealthData();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
            public HEALTH_STATUS_ID getHealthId() {
                return ((health_cell) this.instance).getHealthId();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
            public int getHealthIdValue() {
                return ((health_cell) this.instance).getHealthIdValue();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
            public HEALTH_CELL_STATUS getHealthLevel() {
                return ((health_cell) this.instance).getHealthLevel();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
            public int getHealthLevelValue() {
                return ((health_cell) this.instance).getHealthLevelValue();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
            public NORMAL_STATUS getIsNor() {
                return ((health_cell) this.instance).getIsNor();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
            public int getIsNorValue() {
                return ((health_cell) this.instance).getIsNorValue();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
            public menstrual_cell getMData() {
                return ((health_cell) this.instance).getMData();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
            public PayloadCase getPayloadCase() {
                return ((health_cell) this.instance).getPayloadCase();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
            public sleep_cell getSData() {
                return ((health_cell) this.instance).getSData();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
            public boolean hasCData() {
                return ((health_cell) this.instance).hasCData();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
            public boolean hasHData() {
                return ((health_cell) this.instance).hasHData();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
            public boolean hasHealthData() {
                return ((health_cell) this.instance).hasHealthData();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
            public boolean hasMData() {
                return ((health_cell) this.instance).hasMData();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
            public boolean hasSData() {
                return ((health_cell) this.instance).hasSData();
            }

            public Builder mergeCData(composite_cell composite_cellVar) {
                copyOnWrite();
                ((health_cell) this.instance).mergeCData(composite_cellVar);
                return this;
            }

            public Builder mergeHData(hrv_cell hrv_cellVar) {
                copyOnWrite();
                ((health_cell) this.instance).mergeHData(hrv_cellVar);
                return this;
            }

            public Builder mergeMData(menstrual_cell menstrual_cellVar) {
                copyOnWrite();
                ((health_cell) this.instance).mergeMData(menstrual_cellVar);
                return this;
            }

            public Builder mergeSData(sleep_cell sleep_cellVar) {
                copyOnWrite();
                ((health_cell) this.instance).mergeSData(sleep_cellVar);
                return this;
            }

            public Builder setCData(composite_cell composite_cellVar) {
                copyOnWrite();
                ((health_cell) this.instance).setCData(composite_cellVar);
                return this;
            }

            public Builder setHData(hrv_cell hrv_cellVar) {
                copyOnWrite();
                ((health_cell) this.instance).setHData(hrv_cellVar);
                return this;
            }

            public Builder setHealthData(int i) {
                copyOnWrite();
                ((health_cell) this.instance).setHealthData(i);
                return this;
            }

            public Builder setHealthId(HEALTH_STATUS_ID health_status_id) {
                copyOnWrite();
                ((health_cell) this.instance).setHealthId(health_status_id);
                return this;
            }

            public Builder setHealthIdValue(int i) {
                copyOnWrite();
                ((health_cell) this.instance).setHealthIdValue(i);
                return this;
            }

            public Builder setHealthLevel(HEALTH_CELL_STATUS health_cell_status) {
                copyOnWrite();
                ((health_cell) this.instance).setHealthLevel(health_cell_status);
                return this;
            }

            public Builder setHealthLevelValue(int i) {
                copyOnWrite();
                ((health_cell) this.instance).setHealthLevelValue(i);
                return this;
            }

            public Builder setIsNor(NORMAL_STATUS normal_status) {
                copyOnWrite();
                ((health_cell) this.instance).setIsNor(normal_status);
                return this;
            }

            public Builder setIsNorValue(int i) {
                copyOnWrite();
                ((health_cell) this.instance).setIsNorValue(i);
                return this;
            }

            public Builder setMData(menstrual_cell menstrual_cellVar) {
                copyOnWrite();
                ((health_cell) this.instance).setMData(menstrual_cellVar);
                return this;
            }

            public Builder setSData(sleep_cell sleep_cellVar) {
                copyOnWrite();
                ((health_cell) this.instance).setSData(sleep_cellVar);
                return this;
            }

            private Builder() {
                super(health_cell.DEFAULT_INSTANCE);
            }

            public Builder setCData(composite_cell.Builder builder) {
                copyOnWrite();
                ((health_cell) this.instance).setCData(builder.build());
                return this;
            }

            public Builder setHData(hrv_cell.Builder builder) {
                copyOnWrite();
                ((health_cell) this.instance).setHData(builder.build());
                return this;
            }

            public Builder setMData(menstrual_cell.Builder builder) {
                copyOnWrite();
                ((health_cell) this.instance).setMData(builder.build());
                return this;
            }

            public Builder setSData(sleep_cell.Builder builder) {
                copyOnWrite();
                ((health_cell) this.instance).setSData(builder.build());
                return this;
            }
        }

        public enum PayloadCase {
            HEALTH_DATA(4),
            C_DATA(5),
            S_DATA(6),
            H_DATA(7),
            M_DATA(8),
            PAYLOAD_NOT_SET(0);

            private final int value;

            PayloadCase(int i) {
                this.value = i;
            }

            public static PayloadCase forNumber(int i) {
                if (i == 0) {
                    return PAYLOAD_NOT_SET;
                }
                switch (i) {
                    case 4:
                        return HEALTH_DATA;
                    case 5:
                        return C_DATA;
                    case 6:
                        return S_DATA;
                    case 7:
                        return H_DATA;
                    case 8:
                        return M_DATA;
                    default:
                        return null;
                }
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static PayloadCase valueOf(int i) {
                return forNumber(i);
            }
        }

        static {
            health_cell health_cellVar = new health_cell();
            DEFAULT_INSTANCE = health_cellVar;
            GeneratedMessageLite.registerDefaultInstance(health_cell.class, health_cellVar);
        }

        private health_cell() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCData() {
            if (this.payloadCase_ == 5) {
                this.payloadCase_ = 0;
                this.payload_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHData() {
            if (this.payloadCase_ == 7) {
                this.payloadCase_ = 0;
                this.payload_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHealthData() {
            if (this.payloadCase_ == 4) {
                this.payloadCase_ = 0;
                this.payload_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHealthId() {
            this.healthId_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHealthLevel() {
            this.healthLevel_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsNor() {
            this.isNor_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMData() {
            if (this.payloadCase_ == 8) {
                this.payloadCase_ = 0;
                this.payload_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPayload() {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSData() {
            if (this.payloadCase_ == 6) {
                this.payloadCase_ = 0;
                this.payload_ = null;
            }
        }

        public static health_cell getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeCData(composite_cell composite_cellVar) {
            composite_cellVar.getClass();
            if (this.payloadCase_ != 5 || this.payload_ == composite_cell.getDefaultInstance()) {
                this.payload_ = composite_cellVar;
            } else {
                this.payload_ = composite_cell.newBuilder((composite_cell) this.payload_).mergeFrom((composite_cell.Builder) composite_cellVar).buildPartial();
            }
            this.payloadCase_ = 5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHData(hrv_cell hrv_cellVar) {
            hrv_cellVar.getClass();
            if (this.payloadCase_ != 7 || this.payload_ == hrv_cell.getDefaultInstance()) {
                this.payload_ = hrv_cellVar;
            } else {
                this.payload_ = hrv_cell.newBuilder((hrv_cell) this.payload_).mergeFrom((hrv_cell.Builder) hrv_cellVar).buildPartial();
            }
            this.payloadCase_ = 7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeMData(menstrual_cell menstrual_cellVar) {
            menstrual_cellVar.getClass();
            if (this.payloadCase_ != 8 || this.payload_ == menstrual_cell.getDefaultInstance()) {
                this.payload_ = menstrual_cellVar;
            } else {
                this.payload_ = menstrual_cell.newBuilder((menstrual_cell) this.payload_).mergeFrom((menstrual_cell.Builder) menstrual_cellVar).buildPartial();
            }
            this.payloadCase_ = 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSData(sleep_cell sleep_cellVar) {
            sleep_cellVar.getClass();
            if (this.payloadCase_ != 6 || this.payload_ == sleep_cell.getDefaultInstance()) {
                this.payload_ = sleep_cellVar;
            } else {
                this.payload_ = sleep_cell.newBuilder((sleep_cell) this.payload_).mergeFrom((sleep_cell.Builder) sleep_cellVar).buildPartial();
            }
            this.payloadCase_ = 6;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static health_cell parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (health_cell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static health_cell parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (health_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<health_cell> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCData(composite_cell composite_cellVar) {
            composite_cellVar.getClass();
            this.payload_ = composite_cellVar;
            this.payloadCase_ = 5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHData(hrv_cell hrv_cellVar) {
            hrv_cellVar.getClass();
            this.payload_ = hrv_cellVar;
            this.payloadCase_ = 7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHealthData(int i) {
            this.payloadCase_ = 4;
            this.payload_ = Integer.valueOf(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHealthId(HEALTH_STATUS_ID health_status_id) {
            this.healthId_ = health_status_id.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHealthIdValue(int i) {
            this.healthId_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHealthLevel(HEALTH_CELL_STATUS health_cell_status) {
            this.healthLevel_ = health_cell_status.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHealthLevelValue(int i) {
            this.healthLevel_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsNor(NORMAL_STATUS normal_status) {
            this.isNor_ = normal_status.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsNorValue(int i) {
            this.isNor_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMData(menstrual_cell menstrual_cellVar) {
            menstrual_cellVar.getClass();
            this.payload_ = menstrual_cellVar;
            this.payloadCase_ = 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSData(sleep_cell sleep_cellVar) {
            sleep_cellVar.getClass();
            this.payload_ = sleep_cellVar;
            this.payloadCase_ = 6;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new health_cell();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f\u00047\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000", new Object[]{"payload_", "payloadCase_", "healthId_", "healthLevel_", "isNor_", composite_cell.class, sleep_cell.class, hrv_cell.class, menstrual_cell.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<health_cell> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (health_cell.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
        public composite_cell getCData() {
            return this.payloadCase_ == 5 ? (composite_cell) this.payload_ : composite_cell.getDefaultInstance();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
        public hrv_cell getHData() {
            return this.payloadCase_ == 7 ? (hrv_cell) this.payload_ : hrv_cell.getDefaultInstance();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
        public int getHealthData() {
            if (this.payloadCase_ == 4) {
                return ((Integer) this.payload_).intValue();
            }
            return 0;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
        public HEALTH_STATUS_ID getHealthId() {
            HEALTH_STATUS_ID health_status_idForNumber = HEALTH_STATUS_ID.forNumber(this.healthId_);
            return health_status_idForNumber == null ? HEALTH_STATUS_ID.UNRECOGNIZED : health_status_idForNumber;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
        public int getHealthIdValue() {
            return this.healthId_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
        public HEALTH_CELL_STATUS getHealthLevel() {
            HEALTH_CELL_STATUS health_cell_statusForNumber = HEALTH_CELL_STATUS.forNumber(this.healthLevel_);
            return health_cell_statusForNumber == null ? HEALTH_CELL_STATUS.UNRECOGNIZED : health_cell_statusForNumber;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
        public int getHealthLevelValue() {
            return this.healthLevel_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
        public NORMAL_STATUS getIsNor() {
            NORMAL_STATUS normal_statusForNumber = NORMAL_STATUS.forNumber(this.isNor_);
            return normal_statusForNumber == null ? NORMAL_STATUS.UNRECOGNIZED : normal_statusForNumber;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
        public int getIsNorValue() {
            return this.isNor_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
        public menstrual_cell getMData() {
            return this.payloadCase_ == 8 ? (menstrual_cell) this.payload_ : menstrual_cell.getDefaultInstance();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
        public PayloadCase getPayloadCase() {
            return PayloadCase.forNumber(this.payloadCase_);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
        public sleep_cell getSData() {
            return this.payloadCase_ == 6 ? (sleep_cell) this.payload_ : sleep_cell.getDefaultInstance();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
        public boolean hasCData() {
            return this.payloadCase_ == 5;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
        public boolean hasHData() {
            return this.payloadCase_ == 7;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
        public boolean hasHealthData() {
            return this.payloadCase_ == 4;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
        public boolean hasMData() {
            return this.payloadCase_ == 8;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_cellOrBuilder
        public boolean hasSData() {
            return this.payloadCase_ == 6;
        }

        public static Builder newBuilder(health_cell health_cellVar) {
            return DEFAULT_INSTANCE.createBuilder(health_cellVar);
        }

        public static health_cell parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (health_cell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static health_cell parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (health_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static health_cell parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (health_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static health_cell parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (health_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static health_cell parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (health_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static health_cell parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (health_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static health_cell parseFrom(InputStream inputStream) throws IOException {
            return (health_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static health_cell parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (health_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static health_cell parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (health_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static health_cell parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (health_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface health_cellOrBuilder extends MessageLiteOrBuilder {
        composite_cell getCData();

        hrv_cell getHData();

        int getHealthData();

        HEALTH_STATUS_ID getHealthId();

        int getHealthIdValue();

        HEALTH_CELL_STATUS getHealthLevel();

        int getHealthLevelValue();

        NORMAL_STATUS getIsNor();

        int getIsNorValue();

        menstrual_cell getMData();

        health_cell.PayloadCase getPayloadCase();

        sleep_cell getSData();

        boolean hasCData();

        boolean hasHData();

        boolean hasHealthData();

        boolean hasMData();

        boolean hasSData();
    }

    public static final class health_res extends GeneratedMessageLite<health_res, Builder> implements health_resOrBuilder {
        private static final health_res DEFAULT_INSTANCE;
        private static volatile Parser<health_res> PARSER = null;
        public static final int RES_CODE_FIELD_NUMBER = 1;
        private int resCode_;

        public static final class Builder extends GeneratedMessageLite.Builder<health_res, Builder> implements health_resOrBuilder {
            public Builder clearResCode() {
                copyOnWrite();
                ((health_res) this.instance).clearResCode();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_resOrBuilder
            public int getResCode() {
                return ((health_res) this.instance).getResCode();
            }

            public Builder setResCode(int i) {
                copyOnWrite();
                ((health_res) this.instance).setResCode(i);
                return this;
            }

            private Builder() {
                super(health_res.DEFAULT_INSTANCE);
            }
        }

        static {
            health_res health_resVar = new health_res();
            DEFAULT_INSTANCE = health_resVar;
            GeneratedMessageLite.registerDefaultInstance(health_res.class, health_resVar);
        }

        private health_res() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResCode() {
            this.resCode_ = 0;
        }

        public static health_res getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static health_res parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (health_res) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static health_res parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (health_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<health_res> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResCode(int i) {
            this.resCode_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new health_res();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"resCode_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<health_res> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (health_res.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_resOrBuilder
        public int getResCode() {
            return this.resCode_;
        }

        public static Builder newBuilder(health_res health_resVar) {
            return DEFAULT_INSTANCE.createBuilder(health_resVar);
        }

        public static health_res parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (health_res) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static health_res parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (health_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static health_res parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (health_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static health_res parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (health_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static health_res parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (health_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static health_res parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (health_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static health_res parseFrom(InputStream inputStream) throws IOException {
            return (health_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static health_res parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (health_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static health_res parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (health_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static health_res parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (health_res) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface health_resOrBuilder extends MessageLiteOrBuilder {
        int getResCode();
    }

    public static final class health_single_cell extends GeneratedMessageLite<health_single_cell, Builder> implements health_single_cellOrBuilder {
        public static final int BLOOD_PRE_DATA_FIELD_NUMBER = 5;
        private static final health_single_cell DEFAULT_INSTANCE;
        public static final int HEALTH_ID_FIELD_NUMBER = 1;
        public static final int HEALTH_LEVEL_FIELD_NUMBER = 3;
        public static final int HEALTH_VALUE_FIELD_NUMBER = 4;
        public static final int IS_NOR_FIELD_NUMBER = 2;
        private static volatile Parser<health_single_cell> PARSER;
        private int bitField0_;
        private blood_pressure_data bloodPreData_;
        private int healthId_;
        private int healthLevel_;
        private int healthValue_;
        private int isNor_;

        public static final class Builder extends GeneratedMessageLite.Builder<health_single_cell, Builder> implements health_single_cellOrBuilder {
            public Builder clearBloodPreData() {
                copyOnWrite();
                ((health_single_cell) this.instance).clearBloodPreData();
                return this;
            }

            public Builder clearHealthId() {
                copyOnWrite();
                ((health_single_cell) this.instance).clearHealthId();
                return this;
            }

            public Builder clearHealthLevel() {
                copyOnWrite();
                ((health_single_cell) this.instance).clearHealthLevel();
                return this;
            }

            public Builder clearHealthValue() {
                copyOnWrite();
                ((health_single_cell) this.instance).clearHealthValue();
                return this;
            }

            public Builder clearIsNor() {
                copyOnWrite();
                ((health_single_cell) this.instance).clearIsNor();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_single_cellOrBuilder
            public blood_pressure_data getBloodPreData() {
                return ((health_single_cell) this.instance).getBloodPreData();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_single_cellOrBuilder
            public BASE_CELL_ID getHealthId() {
                return ((health_single_cell) this.instance).getHealthId();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_single_cellOrBuilder
            public int getHealthIdValue() {
                return ((health_single_cell) this.instance).getHealthIdValue();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_single_cellOrBuilder
            public HEALTH_CELL_STATUS getHealthLevel() {
                return ((health_single_cell) this.instance).getHealthLevel();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_single_cellOrBuilder
            public int getHealthLevelValue() {
                return ((health_single_cell) this.instance).getHealthLevelValue();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_single_cellOrBuilder
            public int getHealthValue() {
                return ((health_single_cell) this.instance).getHealthValue();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_single_cellOrBuilder
            public NORMAL_STATUS getIsNor() {
                return ((health_single_cell) this.instance).getIsNor();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_single_cellOrBuilder
            public int getIsNorValue() {
                return ((health_single_cell) this.instance).getIsNorValue();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_single_cellOrBuilder
            public boolean hasBloodPreData() {
                return ((health_single_cell) this.instance).hasBloodPreData();
            }

            public Builder mergeBloodPreData(blood_pressure_data blood_pressure_dataVar) {
                copyOnWrite();
                ((health_single_cell) this.instance).mergeBloodPreData(blood_pressure_dataVar);
                return this;
            }

            public Builder setBloodPreData(blood_pressure_data blood_pressure_dataVar) {
                copyOnWrite();
                ((health_single_cell) this.instance).setBloodPreData(blood_pressure_dataVar);
                return this;
            }

            public Builder setHealthId(BASE_CELL_ID base_cell_id) {
                copyOnWrite();
                ((health_single_cell) this.instance).setHealthId(base_cell_id);
                return this;
            }

            public Builder setHealthIdValue(int i) {
                copyOnWrite();
                ((health_single_cell) this.instance).setHealthIdValue(i);
                return this;
            }

            public Builder setHealthLevel(HEALTH_CELL_STATUS health_cell_status) {
                copyOnWrite();
                ((health_single_cell) this.instance).setHealthLevel(health_cell_status);
                return this;
            }

            public Builder setHealthLevelValue(int i) {
                copyOnWrite();
                ((health_single_cell) this.instance).setHealthLevelValue(i);
                return this;
            }

            public Builder setHealthValue(int i) {
                copyOnWrite();
                ((health_single_cell) this.instance).setHealthValue(i);
                return this;
            }

            public Builder setIsNor(NORMAL_STATUS normal_status) {
                copyOnWrite();
                ((health_single_cell) this.instance).setIsNor(normal_status);
                return this;
            }

            public Builder setIsNorValue(int i) {
                copyOnWrite();
                ((health_single_cell) this.instance).setIsNorValue(i);
                return this;
            }

            private Builder() {
                super(health_single_cell.DEFAULT_INSTANCE);
            }

            public Builder setBloodPreData(blood_pressure_data.Builder builder) {
                copyOnWrite();
                ((health_single_cell) this.instance).setBloodPreData(builder.build());
                return this;
            }
        }

        static {
            health_single_cell health_single_cellVar = new health_single_cell();
            DEFAULT_INSTANCE = health_single_cellVar;
            GeneratedMessageLite.registerDefaultInstance(health_single_cell.class, health_single_cellVar);
        }

        private health_single_cell() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBloodPreData() {
            this.bloodPreData_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHealthId() {
            this.healthId_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHealthLevel() {
            this.healthLevel_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHealthValue() {
            this.healthValue_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsNor() {
            this.isNor_ = 0;
        }

        public static health_single_cell getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeBloodPreData(blood_pressure_data blood_pressure_dataVar) {
            blood_pressure_dataVar.getClass();
            blood_pressure_data blood_pressure_dataVar2 = this.bloodPreData_;
            if (blood_pressure_dataVar2 == null || blood_pressure_dataVar2 == blood_pressure_data.getDefaultInstance()) {
                this.bloodPreData_ = blood_pressure_dataVar;
            } else {
                this.bloodPreData_ = blood_pressure_data.newBuilder(this.bloodPreData_).mergeFrom((blood_pressure_data.Builder) blood_pressure_dataVar).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static health_single_cell parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (health_single_cell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static health_single_cell parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (health_single_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<health_single_cell> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBloodPreData(blood_pressure_data blood_pressure_dataVar) {
            blood_pressure_dataVar.getClass();
            this.bloodPreData_ = blood_pressure_dataVar;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHealthId(BASE_CELL_ID base_cell_id) {
            this.healthId_ = base_cell_id.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHealthIdValue(int i) {
            this.healthId_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHealthLevel(HEALTH_CELL_STATUS health_cell_status) {
            this.healthLevel_ = health_cell_status.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHealthLevelValue(int i) {
            this.healthLevel_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHealthValue(int i) {
            this.healthValue_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsNor(NORMAL_STATUS normal_status) {
            this.isNor_ = normal_status.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsNorValue(int i) {
            this.isNor_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new health_single_cell();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f\u0004\u0004\u0005ဉ\u0000", new Object[]{"bitField0_", "healthId_", "isNor_", "healthLevel_", "healthValue_", "bloodPreData_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<health_single_cell> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (health_single_cell.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_single_cellOrBuilder
        public blood_pressure_data getBloodPreData() {
            blood_pressure_data blood_pressure_dataVar = this.bloodPreData_;
            return blood_pressure_dataVar == null ? blood_pressure_data.getDefaultInstance() : blood_pressure_dataVar;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_single_cellOrBuilder
        public BASE_CELL_ID getHealthId() {
            BASE_CELL_ID base_cell_idForNumber = BASE_CELL_ID.forNumber(this.healthId_);
            return base_cell_idForNumber == null ? BASE_CELL_ID.UNRECOGNIZED : base_cell_idForNumber;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_single_cellOrBuilder
        public int getHealthIdValue() {
            return this.healthId_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_single_cellOrBuilder
        public HEALTH_CELL_STATUS getHealthLevel() {
            HEALTH_CELL_STATUS health_cell_statusForNumber = HEALTH_CELL_STATUS.forNumber(this.healthLevel_);
            return health_cell_statusForNumber == null ? HEALTH_CELL_STATUS.UNRECOGNIZED : health_cell_statusForNumber;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_single_cellOrBuilder
        public int getHealthLevelValue() {
            return this.healthLevel_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_single_cellOrBuilder
        public int getHealthValue() {
            return this.healthValue_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_single_cellOrBuilder
        public NORMAL_STATUS getIsNor() {
            NORMAL_STATUS normal_statusForNumber = NORMAL_STATUS.forNumber(this.isNor_);
            return normal_statusForNumber == null ? NORMAL_STATUS.UNRECOGNIZED : normal_statusForNumber;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_single_cellOrBuilder
        public int getIsNorValue() {
            return this.isNor_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_single_cellOrBuilder
        public boolean hasBloodPreData() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(health_single_cell health_single_cellVar) {
            return DEFAULT_INSTANCE.createBuilder(health_single_cellVar);
        }

        public static health_single_cell parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (health_single_cell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static health_single_cell parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (health_single_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static health_single_cell parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (health_single_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static health_single_cell parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (health_single_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static health_single_cell parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (health_single_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static health_single_cell parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (health_single_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static health_single_cell parseFrom(InputStream inputStream) throws IOException {
            return (health_single_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static health_single_cell parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (health_single_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static health_single_cell parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (health_single_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static health_single_cell parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (health_single_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface health_single_cellOrBuilder extends MessageLiteOrBuilder {
        blood_pressure_data getBloodPreData();

        BASE_CELL_ID getHealthId();

        int getHealthIdValue();

        HEALTH_CELL_STATUS getHealthLevel();

        int getHealthLevelValue();

        int getHealthValue();

        NORMAL_STATUS getIsNor();

        int getIsNorValue();

        boolean hasBloodPreData();
    }

    public static final class health_status extends GeneratedMessageLite<health_status, Builder> implements health_statusOrBuilder {
        public static final int ABNORMAL_NUM_FIELD_NUMBER = 4;
        public static final int AFTER_MOTION_FIELD_NUMBER = 3;
        public static final int BACK_IS_INVALID_FIELD_NUMBER = 12;
        public static final int CUR_LANG_CODE_FIELD_NUMBER = 13;
        public static final int DATA_CELL_FIELD_NUMBER = 7;
        private static final health_status DEFAULT_INSTANCE;
        public static final int FAT_HR_INFO_FIELD_NUMBER = 14;
        public static final int HEALTH_FIELD_NUMBER = 2;
        public static final int HR_INFO_FIELD_NUMBER = 9;
        public static final int INFO_FIELD_NUMBER = 8;
        public static final int MAIN_ENTRY_FIELD_NUMBER = 5;
        private static volatile Parser<health_status> PARSER = null;
        public static final int REQUEST_FIELD_NUMBER = 10;
        public static final int SECOND_ENTRY_FIELD_NUMBER = 6;
        public static final int UPDATE_TIMESTAMP_FIELD_NUMBER = 1;
        public static final int VERSION_FIELD_NUMBER = 11;
        private int abnormalNum_;
        private int afterMotion_;
        private int backIsInvalid_;
        private int bitField0_;
        private fatmax_hr_info fatHrInfo_;
        private int health_;
        private user_base_hr_info hrInfo_;
        private sport_working_info info_;
        private status_entry mainEntry_;
        private int request_;
        private status_entry secondEntry_;
        private int updateTimestamp_;
        private int version_;
        private Internal.ProtobufList<health_cell> dataCell_ = GeneratedMessageLite.emptyProtobufList();
        private String curLangCode_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<health_status, Builder> implements health_statusOrBuilder {
            public Builder addAllDataCell(Iterable<? extends health_cell> iterable) {
                copyOnWrite();
                ((health_status) this.instance).addAllDataCell(iterable);
                return this;
            }

            public Builder addDataCell(health_cell health_cellVar) {
                copyOnWrite();
                ((health_status) this.instance).addDataCell(health_cellVar);
                return this;
            }

            public Builder clearAbnormalNum() {
                copyOnWrite();
                ((health_status) this.instance).clearAbnormalNum();
                return this;
            }

            public Builder clearAfterMotion() {
                copyOnWrite();
                ((health_status) this.instance).clearAfterMotion();
                return this;
            }

            public Builder clearBackIsInvalid() {
                copyOnWrite();
                ((health_status) this.instance).clearBackIsInvalid();
                return this;
            }

            public Builder clearCurLangCode() {
                copyOnWrite();
                ((health_status) this.instance).clearCurLangCode();
                return this;
            }

            public Builder clearDataCell() {
                copyOnWrite();
                ((health_status) this.instance).clearDataCell();
                return this;
            }

            public Builder clearFatHrInfo() {
                copyOnWrite();
                ((health_status) this.instance).clearFatHrInfo();
                return this;
            }

            public Builder clearHealth() {
                copyOnWrite();
                ((health_status) this.instance).clearHealth();
                return this;
            }

            public Builder clearHrInfo() {
                copyOnWrite();
                ((health_status) this.instance).clearHrInfo();
                return this;
            }

            public Builder clearInfo() {
                copyOnWrite();
                ((health_status) this.instance).clearInfo();
                return this;
            }

            public Builder clearMainEntry() {
                copyOnWrite();
                ((health_status) this.instance).clearMainEntry();
                return this;
            }

            public Builder clearRequest() {
                copyOnWrite();
                ((health_status) this.instance).clearRequest();
                return this;
            }

            public Builder clearSecondEntry() {
                copyOnWrite();
                ((health_status) this.instance).clearSecondEntry();
                return this;
            }

            public Builder clearUpdateTimestamp() {
                copyOnWrite();
                ((health_status) this.instance).clearUpdateTimestamp();
                return this;
            }

            public Builder clearVersion() {
                copyOnWrite();
                ((health_status) this.instance).clearVersion();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public int getAbnormalNum() {
                return ((health_status) this.instance).getAbnormalNum();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public MOTION_POST_SPORTS_STATUS getAfterMotion() {
                return ((health_status) this.instance).getAfterMotion();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public int getAfterMotionValue() {
                return ((health_status) this.instance).getAfterMotionValue();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public int getBackIsInvalid() {
                return ((health_status) this.instance).getBackIsInvalid();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public String getCurLangCode() {
                return ((health_status) this.instance).getCurLangCode();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public ByteString getCurLangCodeBytes() {
                return ((health_status) this.instance).getCurLangCodeBytes();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public health_cell getDataCell(int i) {
                return ((health_status) this.instance).getDataCell(i);
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public int getDataCellCount() {
                return ((health_status) this.instance).getDataCellCount();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public List<health_cell> getDataCellList() {
                return Collections.unmodifiableList(((health_status) this.instance).getDataCellList());
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public fatmax_hr_info getFatHrInfo() {
                return ((health_status) this.instance).getFatHrInfo();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public MOTION_HEALT_STATUS getHealth() {
                return ((health_status) this.instance).getHealth();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public int getHealthValue() {
                return ((health_status) this.instance).getHealthValue();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public user_base_hr_info getHrInfo() {
                return ((health_status) this.instance).getHrInfo();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public sport_working_info getInfo() {
                return ((health_status) this.instance).getInfo();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public status_entry getMainEntry() {
                return ((health_status) this.instance).getMainEntry();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public REQUEST_TYPE getRequest() {
                return ((health_status) this.instance).getRequest();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public int getRequestValue() {
                return ((health_status) this.instance).getRequestValue();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public status_entry getSecondEntry() {
                return ((health_status) this.instance).getSecondEntry();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public int getUpdateTimestamp() {
                return ((health_status) this.instance).getUpdateTimestamp();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public int getVersion() {
                return ((health_status) this.instance).getVersion();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public boolean hasAfterMotion() {
                return ((health_status) this.instance).hasAfterMotion();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public boolean hasFatHrInfo() {
                return ((health_status) this.instance).hasFatHrInfo();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public boolean hasHrInfo() {
                return ((health_status) this.instance).hasHrInfo();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public boolean hasInfo() {
                return ((health_status) this.instance).hasInfo();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public boolean hasMainEntry() {
                return ((health_status) this.instance).hasMainEntry();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public boolean hasRequest() {
                return ((health_status) this.instance).hasRequest();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
            public boolean hasSecondEntry() {
                return ((health_status) this.instance).hasSecondEntry();
            }

            public Builder mergeFatHrInfo(fatmax_hr_info fatmax_hr_infoVar) {
                copyOnWrite();
                ((health_status) this.instance).mergeFatHrInfo(fatmax_hr_infoVar);
                return this;
            }

            public Builder mergeHrInfo(user_base_hr_info user_base_hr_infoVar) {
                copyOnWrite();
                ((health_status) this.instance).mergeHrInfo(user_base_hr_infoVar);
                return this;
            }

            public Builder mergeInfo(sport_working_info sport_working_infoVar) {
                copyOnWrite();
                ((health_status) this.instance).mergeInfo(sport_working_infoVar);
                return this;
            }

            public Builder mergeMainEntry(status_entry status_entryVar) {
                copyOnWrite();
                ((health_status) this.instance).mergeMainEntry(status_entryVar);
                return this;
            }

            public Builder mergeSecondEntry(status_entry status_entryVar) {
                copyOnWrite();
                ((health_status) this.instance).mergeSecondEntry(status_entryVar);
                return this;
            }

            public Builder removeDataCell(int i) {
                copyOnWrite();
                ((health_status) this.instance).removeDataCell(i);
                return this;
            }

            public Builder setAbnormalNum(int i) {
                copyOnWrite();
                ((health_status) this.instance).setAbnormalNum(i);
                return this;
            }

            public Builder setAfterMotion(MOTION_POST_SPORTS_STATUS motion_post_sports_status) {
                copyOnWrite();
                ((health_status) this.instance).setAfterMotion(motion_post_sports_status);
                return this;
            }

            public Builder setAfterMotionValue(int i) {
                copyOnWrite();
                ((health_status) this.instance).setAfterMotionValue(i);
                return this;
            }

            public Builder setBackIsInvalid(int i) {
                copyOnWrite();
                ((health_status) this.instance).setBackIsInvalid(i);
                return this;
            }

            public Builder setCurLangCode(String str) {
                copyOnWrite();
                ((health_status) this.instance).setCurLangCode(str);
                return this;
            }

            public Builder setCurLangCodeBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((health_status) this.instance).setCurLangCodeBytes(byteString);
                return this;
            }

            public Builder setDataCell(int i, health_cell health_cellVar) {
                copyOnWrite();
                ((health_status) this.instance).setDataCell(i, health_cellVar);
                return this;
            }

            public Builder setFatHrInfo(fatmax_hr_info fatmax_hr_infoVar) {
                copyOnWrite();
                ((health_status) this.instance).setFatHrInfo(fatmax_hr_infoVar);
                return this;
            }

            public Builder setHealth(MOTION_HEALT_STATUS motion_healt_status) {
                copyOnWrite();
                ((health_status) this.instance).setHealth(motion_healt_status);
                return this;
            }

            public Builder setHealthValue(int i) {
                copyOnWrite();
                ((health_status) this.instance).setHealthValue(i);
                return this;
            }

            public Builder setHrInfo(user_base_hr_info user_base_hr_infoVar) {
                copyOnWrite();
                ((health_status) this.instance).setHrInfo(user_base_hr_infoVar);
                return this;
            }

            public Builder setInfo(sport_working_info sport_working_infoVar) {
                copyOnWrite();
                ((health_status) this.instance).setInfo(sport_working_infoVar);
                return this;
            }

            public Builder setMainEntry(status_entry status_entryVar) {
                copyOnWrite();
                ((health_status) this.instance).setMainEntry(status_entryVar);
                return this;
            }

            public Builder setRequest(REQUEST_TYPE request_type) {
                copyOnWrite();
                ((health_status) this.instance).setRequest(request_type);
                return this;
            }

            public Builder setRequestValue(int i) {
                copyOnWrite();
                ((health_status) this.instance).setRequestValue(i);
                return this;
            }

            public Builder setSecondEntry(status_entry status_entryVar) {
                copyOnWrite();
                ((health_status) this.instance).setSecondEntry(status_entryVar);
                return this;
            }

            public Builder setUpdateTimestamp(int i) {
                copyOnWrite();
                ((health_status) this.instance).setUpdateTimestamp(i);
                return this;
            }

            public Builder setVersion(int i) {
                copyOnWrite();
                ((health_status) this.instance).setVersion(i);
                return this;
            }

            private Builder() {
                super(health_status.DEFAULT_INSTANCE);
            }

            public Builder addDataCell(int i, health_cell health_cellVar) {
                copyOnWrite();
                ((health_status) this.instance).addDataCell(i, health_cellVar);
                return this;
            }

            public Builder setDataCell(int i, health_cell.Builder builder) {
                copyOnWrite();
                ((health_status) this.instance).setDataCell(i, builder.build());
                return this;
            }

            public Builder setFatHrInfo(fatmax_hr_info.Builder builder) {
                copyOnWrite();
                ((health_status) this.instance).setFatHrInfo(builder.build());
                return this;
            }

            public Builder setHrInfo(user_base_hr_info.Builder builder) {
                copyOnWrite();
                ((health_status) this.instance).setHrInfo(builder.build());
                return this;
            }

            public Builder setInfo(sport_working_info.Builder builder) {
                copyOnWrite();
                ((health_status) this.instance).setInfo(builder.build());
                return this;
            }

            public Builder setMainEntry(status_entry.Builder builder) {
                copyOnWrite();
                ((health_status) this.instance).setMainEntry(builder.build());
                return this;
            }

            public Builder setSecondEntry(status_entry.Builder builder) {
                copyOnWrite();
                ((health_status) this.instance).setSecondEntry(builder.build());
                return this;
            }

            public Builder addDataCell(health_cell.Builder builder) {
                copyOnWrite();
                ((health_status) this.instance).addDataCell(builder.build());
                return this;
            }

            public Builder addDataCell(int i, health_cell.Builder builder) {
                copyOnWrite();
                ((health_status) this.instance).addDataCell(i, builder.build());
                return this;
            }
        }

        static {
            health_status health_statusVar = new health_status();
            DEFAULT_INSTANCE = health_statusVar;
            GeneratedMessageLite.registerDefaultInstance(health_status.class, health_statusVar);
        }

        private health_status() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllDataCell(Iterable<? extends health_cell> iterable) {
            ensureDataCellIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.dataCell_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addDataCell(health_cell health_cellVar) {
            health_cellVar.getClass();
            ensureDataCellIsMutable();
            this.dataCell_.add(health_cellVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAbnormalNum() {
            this.abnormalNum_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAfterMotion() {
            this.bitField0_ &= -2;
            this.afterMotion_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBackIsInvalid() {
            this.backIsInvalid_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCurLangCode() {
            this.curLangCode_ = getDefaultInstance().getCurLangCode();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDataCell() {
            this.dataCell_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFatHrInfo() {
            this.fatHrInfo_ = null;
            this.bitField0_ &= -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHealth() {
            this.health_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHrInfo() {
            this.hrInfo_ = null;
            this.bitField0_ &= -17;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInfo() {
            this.info_ = null;
            this.bitField0_ &= -9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMainEntry() {
            this.mainEntry_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequest() {
            this.bitField0_ &= -33;
            this.request_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSecondEntry() {
            this.secondEntry_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUpdateTimestamp() {
            this.updateTimestamp_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVersion() {
            this.version_ = 0;
        }

        private void ensureDataCellIsMutable() {
            Internal.ProtobufList<health_cell> protobufList = this.dataCell_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.dataCell_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static health_status getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeFatHrInfo(fatmax_hr_info fatmax_hr_infoVar) {
            fatmax_hr_infoVar.getClass();
            fatmax_hr_info fatmax_hr_infoVar2 = this.fatHrInfo_;
            if (fatmax_hr_infoVar2 == null || fatmax_hr_infoVar2 == fatmax_hr_info.getDefaultInstance()) {
                this.fatHrInfo_ = fatmax_hr_infoVar;
            } else {
                this.fatHrInfo_ = fatmax_hr_info.newBuilder(this.fatHrInfo_).mergeFrom((fatmax_hr_info.Builder) fatmax_hr_infoVar).buildPartial();
            }
            this.bitField0_ |= 64;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHrInfo(user_base_hr_info user_base_hr_infoVar) {
            user_base_hr_infoVar.getClass();
            user_base_hr_info user_base_hr_infoVar2 = this.hrInfo_;
            if (user_base_hr_infoVar2 == null || user_base_hr_infoVar2 == user_base_hr_info.getDefaultInstance()) {
                this.hrInfo_ = user_base_hr_infoVar;
            } else {
                this.hrInfo_ = user_base_hr_info.newBuilder(this.hrInfo_).mergeFrom((user_base_hr_info.Builder) user_base_hr_infoVar).buildPartial();
            }
            this.bitField0_ |= 16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeInfo(sport_working_info sport_working_infoVar) {
            sport_working_infoVar.getClass();
            sport_working_info sport_working_infoVar2 = this.info_;
            if (sport_working_infoVar2 == null || sport_working_infoVar2 == sport_working_info.getDefaultInstance()) {
                this.info_ = sport_working_infoVar;
            } else {
                this.info_ = sport_working_info.newBuilder(this.info_).mergeFrom((sport_working_info.Builder) sport_working_infoVar).buildPartial();
            }
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeMainEntry(status_entry status_entryVar) {
            status_entryVar.getClass();
            status_entry status_entryVar2 = this.mainEntry_;
            if (status_entryVar2 == null || status_entryVar2 == status_entry.getDefaultInstance()) {
                this.mainEntry_ = status_entryVar;
            } else {
                this.mainEntry_ = status_entry.newBuilder(this.mainEntry_).mergeFrom((status_entry.Builder) status_entryVar).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSecondEntry(status_entry status_entryVar) {
            status_entryVar.getClass();
            status_entry status_entryVar2 = this.secondEntry_;
            if (status_entryVar2 == null || status_entryVar2 == status_entry.getDefaultInstance()) {
                this.secondEntry_ = status_entryVar;
            } else {
                this.secondEntry_ = status_entry.newBuilder(this.secondEntry_).mergeFrom((status_entry.Builder) status_entryVar).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static health_status parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (health_status) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static health_status parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (health_status) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<health_status> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeDataCell(int i) {
            ensureDataCellIsMutable();
            this.dataCell_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAbnormalNum(int i) {
            this.abnormalNum_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAfterMotion(MOTION_POST_SPORTS_STATUS motion_post_sports_status) {
            this.afterMotion_ = motion_post_sports_status.getNumber();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAfterMotionValue(int i) {
            this.bitField0_ |= 1;
            this.afterMotion_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBackIsInvalid(int i) {
            this.backIsInvalid_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCurLangCode(String str) {
            str.getClass();
            this.curLangCode_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCurLangCodeBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.curLangCode_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDataCell(int i, health_cell health_cellVar) {
            health_cellVar.getClass();
            ensureDataCellIsMutable();
            this.dataCell_.set(i, health_cellVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFatHrInfo(fatmax_hr_info fatmax_hr_infoVar) {
            fatmax_hr_infoVar.getClass();
            this.fatHrInfo_ = fatmax_hr_infoVar;
            this.bitField0_ |= 64;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHealth(MOTION_HEALT_STATUS motion_healt_status) {
            this.health_ = motion_healt_status.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHealthValue(int i) {
            this.health_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHrInfo(user_base_hr_info user_base_hr_infoVar) {
            user_base_hr_infoVar.getClass();
            this.hrInfo_ = user_base_hr_infoVar;
            this.bitField0_ |= 16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInfo(sport_working_info sport_working_infoVar) {
            sport_working_infoVar.getClass();
            this.info_ = sport_working_infoVar;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMainEntry(status_entry status_entryVar) {
            status_entryVar.getClass();
            this.mainEntry_ = status_entryVar;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequest(REQUEST_TYPE request_type) {
            this.request_ = request_type.getNumber();
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequestValue(int i) {
            this.bitField0_ |= 32;
            this.request_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSecondEntry(status_entry status_entryVar) {
            status_entryVar.getClass();
            this.secondEntry_ = status_entryVar;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUpdateTimestamp(int i) {
            this.updateTimestamp_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVersion(int i) {
            this.version_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new health_status();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0001\u0000\u0001\u000b\u0002\f\u0003ဌ\u0000\u0004\u000b\u0005ဉ\u0001\u0006ဉ\u0002\u0007\u001b\bဉ\u0003\tဉ\u0004\nဌ\u0005\u000b\u000b\f\u000b\rȈ\u000eဉ\u0006", new Object[]{"bitField0_", "updateTimestamp_", "health_", "afterMotion_", "abnormalNum_", "mainEntry_", "secondEntry_", "dataCell_", health_cell.class, "info_", "hrInfo_", "request_", "version_", "backIsInvalid_", "curLangCode_", "fatHrInfo_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<health_status> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (health_status.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public int getAbnormalNum() {
            return this.abnormalNum_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public MOTION_POST_SPORTS_STATUS getAfterMotion() {
            MOTION_POST_SPORTS_STATUS motion_post_sports_statusForNumber = MOTION_POST_SPORTS_STATUS.forNumber(this.afterMotion_);
            return motion_post_sports_statusForNumber == null ? MOTION_POST_SPORTS_STATUS.UNRECOGNIZED : motion_post_sports_statusForNumber;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public int getAfterMotionValue() {
            return this.afterMotion_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public int getBackIsInvalid() {
            return this.backIsInvalid_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public String getCurLangCode() {
            return this.curLangCode_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public ByteString getCurLangCodeBytes() {
            return ByteString.copyFromUtf8(this.curLangCode_);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public health_cell getDataCell(int i) {
            return this.dataCell_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public int getDataCellCount() {
            return this.dataCell_.size();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public List<health_cell> getDataCellList() {
            return this.dataCell_;
        }

        public health_cellOrBuilder getDataCellOrBuilder(int i) {
            return this.dataCell_.get(i);
        }

        public List<? extends health_cellOrBuilder> getDataCellOrBuilderList() {
            return this.dataCell_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public fatmax_hr_info getFatHrInfo() {
            fatmax_hr_info fatmax_hr_infoVar = this.fatHrInfo_;
            return fatmax_hr_infoVar == null ? fatmax_hr_info.getDefaultInstance() : fatmax_hr_infoVar;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public MOTION_HEALT_STATUS getHealth() {
            MOTION_HEALT_STATUS motion_healt_statusForNumber = MOTION_HEALT_STATUS.forNumber(this.health_);
            return motion_healt_statusForNumber == null ? MOTION_HEALT_STATUS.UNRECOGNIZED : motion_healt_statusForNumber;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public int getHealthValue() {
            return this.health_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public user_base_hr_info getHrInfo() {
            user_base_hr_info user_base_hr_infoVar = this.hrInfo_;
            return user_base_hr_infoVar == null ? user_base_hr_info.getDefaultInstance() : user_base_hr_infoVar;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public sport_working_info getInfo() {
            sport_working_info sport_working_infoVar = this.info_;
            return sport_working_infoVar == null ? sport_working_info.getDefaultInstance() : sport_working_infoVar;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public status_entry getMainEntry() {
            status_entry status_entryVar = this.mainEntry_;
            return status_entryVar == null ? status_entry.getDefaultInstance() : status_entryVar;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public REQUEST_TYPE getRequest() {
            REQUEST_TYPE request_typeForNumber = REQUEST_TYPE.forNumber(this.request_);
            return request_typeForNumber == null ? REQUEST_TYPE.UNRECOGNIZED : request_typeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public int getRequestValue() {
            return this.request_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public status_entry getSecondEntry() {
            status_entry status_entryVar = this.secondEntry_;
            return status_entryVar == null ? status_entry.getDefaultInstance() : status_entryVar;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public int getUpdateTimestamp() {
            return this.updateTimestamp_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public int getVersion() {
            return this.version_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public boolean hasAfterMotion() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public boolean hasFatHrInfo() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public boolean hasHrInfo() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public boolean hasInfo() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public boolean hasMainEntry() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public boolean hasRequest() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.health_statusOrBuilder
        public boolean hasSecondEntry() {
            return (this.bitField0_ & 4) != 0;
        }

        public static Builder newBuilder(health_status health_statusVar) {
            return DEFAULT_INSTANCE.createBuilder(health_statusVar);
        }

        public static health_status parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (health_status) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static health_status parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (health_status) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static health_status parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (health_status) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addDataCell(int i, health_cell health_cellVar) {
            health_cellVar.getClass();
            ensureDataCellIsMutable();
            this.dataCell_.add(i, health_cellVar);
        }

        public static health_status parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (health_status) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static health_status parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (health_status) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static health_status parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (health_status) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static health_status parseFrom(InputStream inputStream) throws IOException {
            return (health_status) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static health_status parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (health_status) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static health_status parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (health_status) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static health_status parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (health_status) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface health_statusOrBuilder extends MessageLiteOrBuilder {
        int getAbnormalNum();

        MOTION_POST_SPORTS_STATUS getAfterMotion();

        int getAfterMotionValue();

        int getBackIsInvalid();

        String getCurLangCode();

        ByteString getCurLangCodeBytes();

        health_cell getDataCell(int i);

        int getDataCellCount();

        List<health_cell> getDataCellList();

        fatmax_hr_info getFatHrInfo();

        MOTION_HEALT_STATUS getHealth();

        int getHealthValue();

        user_base_hr_info getHrInfo();

        sport_working_info getInfo();

        status_entry getMainEntry();

        REQUEST_TYPE getRequest();

        int getRequestValue();

        status_entry getSecondEntry();

        int getUpdateTimestamp();

        int getVersion();

        boolean hasAfterMotion();

        boolean hasFatHrInfo();

        boolean hasHrInfo();

        boolean hasInfo();

        boolean hasMainEntry();

        boolean hasRequest();

        boolean hasSecondEntry();
    }

    public static final class hrv_cell extends GeneratedMessageLite<hrv_cell, Builder> implements hrv_cellOrBuilder {
        private static final hrv_cell DEFAULT_INSTANCE;
        public static final int HIGH_FIELD_NUMBER = 3;
        public static final int LOW_FIELD_NUMBER = 2;
        private static volatile Parser<hrv_cell> PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 1;
        private int high_;
        private int low_;
        private int value_;

        public static final class Builder extends GeneratedMessageLite.Builder<hrv_cell, Builder> implements hrv_cellOrBuilder {
            public Builder clearHigh() {
                copyOnWrite();
                ((hrv_cell) this.instance).clearHigh();
                return this;
            }

            public Builder clearLow() {
                copyOnWrite();
                ((hrv_cell) this.instance).clearLow();
                return this;
            }

            public Builder clearValue() {
                copyOnWrite();
                ((hrv_cell) this.instance).clearValue();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.hrv_cellOrBuilder
            public int getHigh() {
                return ((hrv_cell) this.instance).getHigh();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.hrv_cellOrBuilder
            public int getLow() {
                return ((hrv_cell) this.instance).getLow();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.hrv_cellOrBuilder
            public int getValue() {
                return ((hrv_cell) this.instance).getValue();
            }

            public Builder setHigh(int i) {
                copyOnWrite();
                ((hrv_cell) this.instance).setHigh(i);
                return this;
            }

            public Builder setLow(int i) {
                copyOnWrite();
                ((hrv_cell) this.instance).setLow(i);
                return this;
            }

            public Builder setValue(int i) {
                copyOnWrite();
                ((hrv_cell) this.instance).setValue(i);
                return this;
            }

            private Builder() {
                super(hrv_cell.DEFAULT_INSTANCE);
            }
        }

        static {
            hrv_cell hrv_cellVar = new hrv_cell();
            DEFAULT_INSTANCE = hrv_cellVar;
            GeneratedMessageLite.registerDefaultInstance(hrv_cell.class, hrv_cellVar);
        }

        private hrv_cell() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHigh() {
            this.high_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLow() {
            this.low_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = 0;
        }

        public static hrv_cell getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static hrv_cell parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (hrv_cell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static hrv_cell parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (hrv_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<hrv_cell> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHigh(int i) {
            this.high_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLow(int i) {
            this.low_ = i;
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
                    return new hrv_cell();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\u000b", new Object[]{"value_", "low_", "high_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<hrv_cell> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (hrv_cell.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.hrv_cellOrBuilder
        public int getHigh() {
            return this.high_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.hrv_cellOrBuilder
        public int getLow() {
            return this.low_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.hrv_cellOrBuilder
        public int getValue() {
            return this.value_;
        }

        public static Builder newBuilder(hrv_cell hrv_cellVar) {
            return DEFAULT_INSTANCE.createBuilder(hrv_cellVar);
        }

        public static hrv_cell parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (hrv_cell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static hrv_cell parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (hrv_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static hrv_cell parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (hrv_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static hrv_cell parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (hrv_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static hrv_cell parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (hrv_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static hrv_cell parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (hrv_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static hrv_cell parseFrom(InputStream inputStream) throws IOException {
            return (hrv_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static hrv_cell parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (hrv_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static hrv_cell parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (hrv_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static hrv_cell parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (hrv_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface hrv_cellOrBuilder extends MessageLiteOrBuilder {
        int getHigh();

        int getLow();

        int getValue();
    }

    public static final class int_pair extends GeneratedMessageLite<int_pair, Builder> implements int_pairOrBuilder {
        private static final int_pair DEFAULT_INSTANCE;
        public static final int FIRST_FIELD_NUMBER = 1;
        private static volatile Parser<int_pair> PARSER = null;
        public static final int SECOND_FIELD_NUMBER = 2;
        private int first_;
        private int second_;

        public static final class Builder extends GeneratedMessageLite.Builder<int_pair, Builder> implements int_pairOrBuilder {
            public Builder clearFirst() {
                copyOnWrite();
                ((int_pair) this.instance).clearFirst();
                return this;
            }

            public Builder clearSecond() {
                copyOnWrite();
                ((int_pair) this.instance).clearSecond();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.int_pairOrBuilder
            public int getFirst() {
                return ((int_pair) this.instance).getFirst();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.int_pairOrBuilder
            public int getSecond() {
                return ((int_pair) this.instance).getSecond();
            }

            public Builder setFirst(int i) {
                copyOnWrite();
                ((int_pair) this.instance).setFirst(i);
                return this;
            }

            public Builder setSecond(int i) {
                copyOnWrite();
                ((int_pair) this.instance).setSecond(i);
                return this;
            }

            private Builder() {
                super(int_pair.DEFAULT_INSTANCE);
            }
        }

        static {
            int_pair int_pairVar = new int_pair();
            DEFAULT_INSTANCE = int_pairVar;
            GeneratedMessageLite.registerDefaultInstance(int_pair.class, int_pairVar);
        }

        private int_pair() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFirst() {
            this.first_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSecond() {
            this.second_ = 0;
        }

        public static int_pair getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static int_pair parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (int_pair) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static int_pair parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (int_pair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<int_pair> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFirst(int i) {
            this.first_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSecond(int i) {
            this.second_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new int_pair();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"first_", "second_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<int_pair> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (int_pair.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.int_pairOrBuilder
        public int getFirst() {
            return this.first_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.int_pairOrBuilder
        public int getSecond() {
            return this.second_;
        }

        public static Builder newBuilder(int_pair int_pairVar) {
            return DEFAULT_INSTANCE.createBuilder(int_pairVar);
        }

        public static int_pair parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (int_pair) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static int_pair parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (int_pair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static int_pair parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (int_pair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static int_pair parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (int_pair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static int_pair parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (int_pair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static int_pair parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (int_pair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static int_pair parseFrom(InputStream inputStream) throws IOException {
            return (int_pair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static int_pair parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (int_pair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static int_pair parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (int_pair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static int_pair parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (int_pair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface int_pairOrBuilder extends MessageLiteOrBuilder {
        int getFirst();

        int getSecond();
    }

    public static final class level_entry_data extends GeneratedMessageLite<level_entry_data, Builder> implements level_entry_dataOrBuilder {
        private static final level_entry_data DEFAULT_INSTANCE;
        public static final int ENTRY_ARR_FIELD_NUMBER = 2;
        private static volatile Parser<level_entry_data> PARSER = null;
        public static final int PURPOSE_FIELD_NUMBER = 1;
        private static final Internal.ListAdapter.Converter<Integer, GUIDE_SPORTS_PURPOSE> purpose_converter_ = new Internal.ListAdapter.Converter<Integer, GUIDE_SPORTS_PURPOSE>() { // from class: com.heytap.sportwatch.proto.RecommendProto.level_entry_data.1
            @Override // com.google.protobuf.Internal.ListAdapter.Converter
            public GUIDE_SPORTS_PURPOSE convert(Integer num) {
                GUIDE_SPORTS_PURPOSE guide_sports_purposeForNumber = GUIDE_SPORTS_PURPOSE.forNumber(num.intValue());
                return guide_sports_purposeForNumber == null ? GUIDE_SPORTS_PURPOSE.UNRECOGNIZED : guide_sports_purposeForNumber;
            }
        };
        private int purposeMemoizedSerializedSize;
        private Internal.IntList purpose_ = GeneratedMessageLite.emptyIntList();
        private Internal.ProtobufList<entry_w_time> entryArr_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<level_entry_data, Builder> implements level_entry_dataOrBuilder {
            public Builder addAllEntryArr(Iterable<? extends entry_w_time> iterable) {
                copyOnWrite();
                ((level_entry_data) this.instance).addAllEntryArr(iterable);
                return this;
            }

            public Builder addAllPurpose(Iterable<? extends GUIDE_SPORTS_PURPOSE> iterable) {
                copyOnWrite();
                ((level_entry_data) this.instance).addAllPurpose(iterable);
                return this;
            }

            public Builder addAllPurposeValue(Iterable<Integer> iterable) {
                copyOnWrite();
                ((level_entry_data) this.instance).addAllPurposeValue(iterable);
                return this;
            }

            public Builder addEntryArr(entry_w_time entry_w_timeVar) {
                copyOnWrite();
                ((level_entry_data) this.instance).addEntryArr(entry_w_timeVar);
                return this;
            }

            public Builder addPurpose(GUIDE_SPORTS_PURPOSE guide_sports_purpose) {
                copyOnWrite();
                ((level_entry_data) this.instance).addPurpose(guide_sports_purpose);
                return this;
            }

            public Builder addPurposeValue(int i) {
                copyOnWrite();
                ((level_entry_data) this.instance).addPurposeValue(i);
                return this;
            }

            public Builder clearEntryArr() {
                copyOnWrite();
                ((level_entry_data) this.instance).clearEntryArr();
                return this;
            }

            public Builder clearPurpose() {
                copyOnWrite();
                ((level_entry_data) this.instance).clearPurpose();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.level_entry_dataOrBuilder
            public entry_w_time getEntryArr(int i) {
                return ((level_entry_data) this.instance).getEntryArr(i);
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.level_entry_dataOrBuilder
            public int getEntryArrCount() {
                return ((level_entry_data) this.instance).getEntryArrCount();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.level_entry_dataOrBuilder
            public List<entry_w_time> getEntryArrList() {
                return Collections.unmodifiableList(((level_entry_data) this.instance).getEntryArrList());
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.level_entry_dataOrBuilder
            public GUIDE_SPORTS_PURPOSE getPurpose(int i) {
                return ((level_entry_data) this.instance).getPurpose(i);
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.level_entry_dataOrBuilder
            public int getPurposeCount() {
                return ((level_entry_data) this.instance).getPurposeCount();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.level_entry_dataOrBuilder
            public List<GUIDE_SPORTS_PURPOSE> getPurposeList() {
                return ((level_entry_data) this.instance).getPurposeList();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.level_entry_dataOrBuilder
            public int getPurposeValue(int i) {
                return ((level_entry_data) this.instance).getPurposeValue(i);
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.level_entry_dataOrBuilder
            public List<Integer> getPurposeValueList() {
                return Collections.unmodifiableList(((level_entry_data) this.instance).getPurposeValueList());
            }

            public Builder removeEntryArr(int i) {
                copyOnWrite();
                ((level_entry_data) this.instance).removeEntryArr(i);
                return this;
            }

            public Builder setEntryArr(int i, entry_w_time entry_w_timeVar) {
                copyOnWrite();
                ((level_entry_data) this.instance).setEntryArr(i, entry_w_timeVar);
                return this;
            }

            public Builder setPurpose(int i, GUIDE_SPORTS_PURPOSE guide_sports_purpose) {
                copyOnWrite();
                ((level_entry_data) this.instance).setPurpose(i, guide_sports_purpose);
                return this;
            }

            public Builder setPurposeValue(int i, int i2) {
                copyOnWrite();
                ((level_entry_data) this.instance).setPurposeValue(i, i2);
                return this;
            }

            private Builder() {
                super(level_entry_data.DEFAULT_INSTANCE);
            }

            public Builder addEntryArr(int i, entry_w_time entry_w_timeVar) {
                copyOnWrite();
                ((level_entry_data) this.instance).addEntryArr(i, entry_w_timeVar);
                return this;
            }

            public Builder setEntryArr(int i, entry_w_time.Builder builder) {
                copyOnWrite();
                ((level_entry_data) this.instance).setEntryArr(i, builder.build());
                return this;
            }

            public Builder addEntryArr(entry_w_time.Builder builder) {
                copyOnWrite();
                ((level_entry_data) this.instance).addEntryArr(builder.build());
                return this;
            }

            public Builder addEntryArr(int i, entry_w_time.Builder builder) {
                copyOnWrite();
                ((level_entry_data) this.instance).addEntryArr(i, builder.build());
                return this;
            }
        }

        static {
            level_entry_data level_entry_dataVar = new level_entry_data();
            DEFAULT_INSTANCE = level_entry_dataVar;
            GeneratedMessageLite.registerDefaultInstance(level_entry_data.class, level_entry_dataVar);
        }

        private level_entry_data() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllEntryArr(Iterable<? extends entry_w_time> iterable) {
            ensureEntryArrIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.entryArr_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllPurpose(Iterable<? extends GUIDE_SPORTS_PURPOSE> iterable) {
            ensurePurposeIsMutable();
            Iterator<? extends GUIDE_SPORTS_PURPOSE> it = iterable.iterator();
            while (it.hasNext()) {
                this.purpose_.addInt(it.next().getNumber());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllPurposeValue(Iterable<Integer> iterable) {
            ensurePurposeIsMutable();
            Iterator<Integer> it = iterable.iterator();
            while (it.hasNext()) {
                this.purpose_.addInt(it.next().intValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addEntryArr(entry_w_time entry_w_timeVar) {
            entry_w_timeVar.getClass();
            ensureEntryArrIsMutable();
            this.entryArr_.add(entry_w_timeVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPurpose(GUIDE_SPORTS_PURPOSE guide_sports_purpose) {
            guide_sports_purpose.getClass();
            ensurePurposeIsMutable();
            this.purpose_.addInt(guide_sports_purpose.getNumber());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPurposeValue(int i) {
            ensurePurposeIsMutable();
            this.purpose_.addInt(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEntryArr() {
            this.entryArr_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPurpose() {
            this.purpose_ = GeneratedMessageLite.emptyIntList();
        }

        private void ensureEntryArrIsMutable() {
            Internal.ProtobufList<entry_w_time> protobufList = this.entryArr_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.entryArr_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        private void ensurePurposeIsMutable() {
            Internal.IntList intList = this.purpose_;
            if (intList.isModifiable()) {
                return;
            }
            this.purpose_ = GeneratedMessageLite.mutableCopy(intList);
        }

        public static level_entry_data getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static level_entry_data parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (level_entry_data) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static level_entry_data parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (level_entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<level_entry_data> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeEntryArr(int i) {
            ensureEntryArrIsMutable();
            this.entryArr_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEntryArr(int i, entry_w_time entry_w_timeVar) {
            entry_w_timeVar.getClass();
            ensureEntryArrIsMutable();
            this.entryArr_.set(i, entry_w_timeVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPurpose(int i, GUIDE_SPORTS_PURPOSE guide_sports_purpose) {
            guide_sports_purpose.getClass();
            ensurePurposeIsMutable();
            this.purpose_.setInt(i, guide_sports_purpose.getNumber());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPurposeValue(int i, int i2) {
            ensurePurposeIsMutable();
            this.purpose_.setInt(i, i2);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new level_entry_data();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001,\u0002\u001b", new Object[]{"purpose_", "entryArr_", entry_w_time.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<level_entry_data> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (level_entry_data.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.level_entry_dataOrBuilder
        public entry_w_time getEntryArr(int i) {
            return this.entryArr_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.level_entry_dataOrBuilder
        public int getEntryArrCount() {
            return this.entryArr_.size();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.level_entry_dataOrBuilder
        public List<entry_w_time> getEntryArrList() {
            return this.entryArr_;
        }

        public entry_w_timeOrBuilder getEntryArrOrBuilder(int i) {
            return this.entryArr_.get(i);
        }

        public List<? extends entry_w_timeOrBuilder> getEntryArrOrBuilderList() {
            return this.entryArr_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.level_entry_dataOrBuilder
        public GUIDE_SPORTS_PURPOSE getPurpose(int i) {
            GUIDE_SPORTS_PURPOSE guide_sports_purposeForNumber = GUIDE_SPORTS_PURPOSE.forNumber(this.purpose_.getInt(i));
            return guide_sports_purposeForNumber == null ? GUIDE_SPORTS_PURPOSE.UNRECOGNIZED : guide_sports_purposeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.level_entry_dataOrBuilder
        public int getPurposeCount() {
            return this.purpose_.size();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.level_entry_dataOrBuilder
        public List<GUIDE_SPORTS_PURPOSE> getPurposeList() {
            return new Internal.ListAdapter(this.purpose_, purpose_converter_);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.level_entry_dataOrBuilder
        public int getPurposeValue(int i) {
            return this.purpose_.getInt(i);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.level_entry_dataOrBuilder
        public List<Integer> getPurposeValueList() {
            return this.purpose_;
        }

        public static Builder newBuilder(level_entry_data level_entry_dataVar) {
            return DEFAULT_INSTANCE.createBuilder(level_entry_dataVar);
        }

        public static level_entry_data parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (level_entry_data) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static level_entry_data parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (level_entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static level_entry_data parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (level_entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addEntryArr(int i, entry_w_time entry_w_timeVar) {
            entry_w_timeVar.getClass();
            ensureEntryArrIsMutable();
            this.entryArr_.add(i, entry_w_timeVar);
        }

        public static level_entry_data parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (level_entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static level_entry_data parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (level_entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static level_entry_data parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (level_entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static level_entry_data parseFrom(InputStream inputStream) throws IOException {
            return (level_entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static level_entry_data parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (level_entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static level_entry_data parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (level_entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static level_entry_data parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (level_entry_data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface level_entry_dataOrBuilder extends MessageLiteOrBuilder {
        entry_w_time getEntryArr(int i);

        int getEntryArrCount();

        List<entry_w_time> getEntryArrList();

        GUIDE_SPORTS_PURPOSE getPurpose(int i);

        int getPurposeCount();

        List<GUIDE_SPORTS_PURPOSE> getPurposeList();

        int getPurposeValue(int i);

        List<Integer> getPurposeValueList();
    }

    public static final class menstrual_cell extends GeneratedMessageLite<menstrual_cell, Builder> implements menstrual_cellOrBuilder {
        public static final int DAY_FIELD_NUMBER = 1;
        private static final menstrual_cell DEFAULT_INSTANCE;
        public static final int ENTRY_FIELD_NUMBER = 2;
        private static volatile Parser<menstrual_cell> PARSER;
        private int day_;
        private Internal.ProtobufList<entry_data> entry_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<menstrual_cell, Builder> implements menstrual_cellOrBuilder {
            public Builder addAllEntry(Iterable<? extends entry_data> iterable) {
                copyOnWrite();
                ((menstrual_cell) this.instance).addAllEntry(iterable);
                return this;
            }

            public Builder addEntry(entry_data entry_dataVar) {
                copyOnWrite();
                ((menstrual_cell) this.instance).addEntry(entry_dataVar);
                return this;
            }

            public Builder clearDay() {
                copyOnWrite();
                ((menstrual_cell) this.instance).clearDay();
                return this;
            }

            public Builder clearEntry() {
                copyOnWrite();
                ((menstrual_cell) this.instance).clearEntry();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.menstrual_cellOrBuilder
            public int getDay() {
                return ((menstrual_cell) this.instance).getDay();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.menstrual_cellOrBuilder
            public entry_data getEntry(int i) {
                return ((menstrual_cell) this.instance).getEntry(i);
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.menstrual_cellOrBuilder
            public int getEntryCount() {
                return ((menstrual_cell) this.instance).getEntryCount();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.menstrual_cellOrBuilder
            public List<entry_data> getEntryList() {
                return Collections.unmodifiableList(((menstrual_cell) this.instance).getEntryList());
            }

            public Builder removeEntry(int i) {
                copyOnWrite();
                ((menstrual_cell) this.instance).removeEntry(i);
                return this;
            }

            public Builder setDay(int i) {
                copyOnWrite();
                ((menstrual_cell) this.instance).setDay(i);
                return this;
            }

            public Builder setEntry(int i, entry_data entry_dataVar) {
                copyOnWrite();
                ((menstrual_cell) this.instance).setEntry(i, entry_dataVar);
                return this;
            }

            private Builder() {
                super(menstrual_cell.DEFAULT_INSTANCE);
            }

            public Builder addEntry(int i, entry_data entry_dataVar) {
                copyOnWrite();
                ((menstrual_cell) this.instance).addEntry(i, entry_dataVar);
                return this;
            }

            public Builder setEntry(int i, entry_data.Builder builder) {
                copyOnWrite();
                ((menstrual_cell) this.instance).setEntry(i, builder.build());
                return this;
            }

            public Builder addEntry(entry_data.Builder builder) {
                copyOnWrite();
                ((menstrual_cell) this.instance).addEntry(builder.build());
                return this;
            }

            public Builder addEntry(int i, entry_data.Builder builder) {
                copyOnWrite();
                ((menstrual_cell) this.instance).addEntry(i, builder.build());
                return this;
            }
        }

        static {
            menstrual_cell menstrual_cellVar = new menstrual_cell();
            DEFAULT_INSTANCE = menstrual_cellVar;
            GeneratedMessageLite.registerDefaultInstance(menstrual_cell.class, menstrual_cellVar);
        }

        private menstrual_cell() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllEntry(Iterable<? extends entry_data> iterable) {
            ensureEntryIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.entry_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addEntry(entry_data entry_dataVar) {
            entry_dataVar.getClass();
            ensureEntryIsMutable();
            this.entry_.add(entry_dataVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDay() {
            this.day_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEntry() {
            this.entry_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureEntryIsMutable() {
            Internal.ProtobufList<entry_data> protobufList = this.entry_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.entry_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static menstrual_cell getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static menstrual_cell parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (menstrual_cell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static menstrual_cell parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (menstrual_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<menstrual_cell> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeEntry(int i) {
            ensureEntryIsMutable();
            this.entry_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDay(int i) {
            this.day_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEntry(int i, entry_data entry_dataVar) {
            entry_dataVar.getClass();
            ensureEntryIsMutable();
            this.entry_.set(i, entry_dataVar);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new menstrual_cell();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"day_", "entry_", entry_data.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<menstrual_cell> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (menstrual_cell.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.menstrual_cellOrBuilder
        public int getDay() {
            return this.day_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.menstrual_cellOrBuilder
        public entry_data getEntry(int i) {
            return this.entry_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.menstrual_cellOrBuilder
        public int getEntryCount() {
            return this.entry_.size();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.menstrual_cellOrBuilder
        public List<entry_data> getEntryList() {
            return this.entry_;
        }

        public entry_dataOrBuilder getEntryOrBuilder(int i) {
            return this.entry_.get(i);
        }

        public List<? extends entry_dataOrBuilder> getEntryOrBuilderList() {
            return this.entry_;
        }

        public static Builder newBuilder(menstrual_cell menstrual_cellVar) {
            return DEFAULT_INSTANCE.createBuilder(menstrual_cellVar);
        }

        public static menstrual_cell parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (menstrual_cell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static menstrual_cell parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (menstrual_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static menstrual_cell parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (menstrual_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addEntry(int i, entry_data entry_dataVar) {
            entry_dataVar.getClass();
            ensureEntryIsMutable();
            this.entry_.add(i, entry_dataVar);
        }

        public static menstrual_cell parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (menstrual_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static menstrual_cell parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (menstrual_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static menstrual_cell parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (menstrual_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static menstrual_cell parseFrom(InputStream inputStream) throws IOException {
            return (menstrual_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static menstrual_cell parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (menstrual_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static menstrual_cell parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (menstrual_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static menstrual_cell parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (menstrual_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface menstrual_cellOrBuilder extends MessageLiteOrBuilder {
        int getDay();

        entry_data getEntry(int i);

        int getEntryCount();

        List<entry_data> getEntryList();
    }

    public static final class motion_question extends GeneratedMessageLite<motion_question, Builder> implements motion_questionOrBuilder {
        public static final int ANSWER_FIELD_NUMBER = 2;
        public static final int ANSWER_VALUE_FIELD_NUMBER = 3;
        private static final motion_question DEFAULT_INSTANCE;
        private static volatile Parser<motion_question> PARSER = null;
        public static final int QUESTION_ID_FIELD_NUMBER = 1;
        private int answerValue_;
        private int bitField0_;
        private int questionId_;
        private int answerMemoizedSerializedSize = -1;
        private Internal.IntList answer_ = GeneratedMessageLite.emptyIntList();

        public static final class Builder extends GeneratedMessageLite.Builder<motion_question, Builder> implements motion_questionOrBuilder {
            public Builder addAllAnswer(Iterable<? extends Integer> iterable) {
                copyOnWrite();
                ((motion_question) this.instance).addAllAnswer(iterable);
                return this;
            }

            public Builder addAnswer(int i) {
                copyOnWrite();
                ((motion_question) this.instance).addAnswer(i);
                return this;
            }

            public Builder clearAnswer() {
                copyOnWrite();
                ((motion_question) this.instance).clearAnswer();
                return this;
            }

            public Builder clearAnswerValue() {
                copyOnWrite();
                ((motion_question) this.instance).clearAnswerValue();
                return this;
            }

            public Builder clearQuestionId() {
                copyOnWrite();
                ((motion_question) this.instance).clearQuestionId();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.motion_questionOrBuilder
            public int getAnswer(int i) {
                return ((motion_question) this.instance).getAnswer(i);
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.motion_questionOrBuilder
            public int getAnswerCount() {
                return ((motion_question) this.instance).getAnswerCount();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.motion_questionOrBuilder
            public List<Integer> getAnswerList() {
                return Collections.unmodifiableList(((motion_question) this.instance).getAnswerList());
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.motion_questionOrBuilder
            public int getAnswerValue() {
                return ((motion_question) this.instance).getAnswerValue();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.motion_questionOrBuilder
            public QUESTION_ID getQuestionId() {
                return ((motion_question) this.instance).getQuestionId();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.motion_questionOrBuilder
            public int getQuestionIdValue() {
                return ((motion_question) this.instance).getQuestionIdValue();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.motion_questionOrBuilder
            public boolean hasAnswerValue() {
                return ((motion_question) this.instance).hasAnswerValue();
            }

            public Builder setAnswer(int i, int i2) {
                copyOnWrite();
                ((motion_question) this.instance).setAnswer(i, i2);
                return this;
            }

            public Builder setAnswerValue(int i) {
                copyOnWrite();
                ((motion_question) this.instance).setAnswerValue(i);
                return this;
            }

            public Builder setQuestionId(QUESTION_ID question_id) {
                copyOnWrite();
                ((motion_question) this.instance).setQuestionId(question_id);
                return this;
            }

            public Builder setQuestionIdValue(int i) {
                copyOnWrite();
                ((motion_question) this.instance).setQuestionIdValue(i);
                return this;
            }

            private Builder() {
                super(motion_question.DEFAULT_INSTANCE);
            }
        }

        static {
            motion_question motion_questionVar = new motion_question();
            DEFAULT_INSTANCE = motion_questionVar;
            GeneratedMessageLite.registerDefaultInstance(motion_question.class, motion_questionVar);
        }

        private motion_question() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllAnswer(Iterable<? extends Integer> iterable) {
            ensureAnswerIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.answer_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAnswer(int i) {
            ensureAnswerIsMutable();
            this.answer_.addInt(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAnswer() {
            this.answer_ = GeneratedMessageLite.emptyIntList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAnswerValue() {
            this.bitField0_ &= -2;
            this.answerValue_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearQuestionId() {
            this.questionId_ = 0;
        }

        private void ensureAnswerIsMutable() {
            Internal.IntList intList = this.answer_;
            if (intList.isModifiable()) {
                return;
            }
            this.answer_ = GeneratedMessageLite.mutableCopy(intList);
        }

        public static motion_question getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static motion_question parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (motion_question) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static motion_question parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (motion_question) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<motion_question> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAnswer(int i, int i2) {
            ensureAnswerIsMutable();
            this.answer_.setInt(i, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAnswerValue(int i) {
            this.bitField0_ |= 1;
            this.answerValue_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setQuestionId(QUESTION_ID question_id) {
            this.questionId_ = question_id.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setQuestionIdValue(int i) {
            this.questionId_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new motion_question();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\f\u0002+\u0003င\u0000", new Object[]{"bitField0_", "questionId_", "answer_", "answerValue_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<motion_question> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (motion_question.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.motion_questionOrBuilder
        public int getAnswer(int i) {
            return this.answer_.getInt(i);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.motion_questionOrBuilder
        public int getAnswerCount() {
            return this.answer_.size();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.motion_questionOrBuilder
        public List<Integer> getAnswerList() {
            return this.answer_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.motion_questionOrBuilder
        public int getAnswerValue() {
            return this.answerValue_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.motion_questionOrBuilder
        public QUESTION_ID getQuestionId() {
            QUESTION_ID question_idForNumber = QUESTION_ID.forNumber(this.questionId_);
            return question_idForNumber == null ? QUESTION_ID.UNRECOGNIZED : question_idForNumber;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.motion_questionOrBuilder
        public int getQuestionIdValue() {
            return this.questionId_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.motion_questionOrBuilder
        public boolean hasAnswerValue() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(motion_question motion_questionVar) {
            return DEFAULT_INSTANCE.createBuilder(motion_questionVar);
        }

        public static motion_question parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (motion_question) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static motion_question parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (motion_question) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static motion_question parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (motion_question) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static motion_question parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (motion_question) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static motion_question parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (motion_question) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static motion_question parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (motion_question) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static motion_question parseFrom(InputStream inputStream) throws IOException {
            return (motion_question) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static motion_question parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (motion_question) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static motion_question parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (motion_question) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static motion_question parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (motion_question) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface motion_questionOrBuilder extends MessageLiteOrBuilder {
        int getAnswer(int i);

        int getAnswerCount();

        List<Integer> getAnswerList();

        int getAnswerValue();

        QUESTION_ID getQuestionId();

        int getQuestionIdValue();

        boolean hasAnswerValue();
    }

    public static final class purpose_info extends GeneratedMessageLite<purpose_info, Builder> implements purpose_infoOrBuilder {
        private static final purpose_info DEFAULT_INSTANCE;
        public static final int MODIFY_TIMESTAMP_FIELD_NUMBER = 2;
        private static volatile Parser<purpose_info> PARSER = null;
        public static final int PURPOSE_FIELD_NUMBER = 1;
        public static final int SOURCE_FIELD_NUMBER = 3;
        private int modifyTimestamp_;
        private int purpose_;
        private int source_;

        public static final class Builder extends GeneratedMessageLite.Builder<purpose_info, Builder> implements purpose_infoOrBuilder {
            public Builder clearModifyTimestamp() {
                copyOnWrite();
                ((purpose_info) this.instance).clearModifyTimestamp();
                return this;
            }

            public Builder clearPurpose() {
                copyOnWrite();
                ((purpose_info) this.instance).clearPurpose();
                return this;
            }

            public Builder clearSource() {
                copyOnWrite();
                ((purpose_info) this.instance).clearSource();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.purpose_infoOrBuilder
            public int getModifyTimestamp() {
                return ((purpose_info) this.instance).getModifyTimestamp();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.purpose_infoOrBuilder
            public GUIDE_SPORTS_PURPOSE getPurpose() {
                return ((purpose_info) this.instance).getPurpose();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.purpose_infoOrBuilder
            public int getPurposeValue() {
                return ((purpose_info) this.instance).getPurposeValue();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.purpose_infoOrBuilder
            public MODIFY_SOURCE getSource() {
                return ((purpose_info) this.instance).getSource();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.purpose_infoOrBuilder
            public int getSourceValue() {
                return ((purpose_info) this.instance).getSourceValue();
            }

            public Builder setModifyTimestamp(int i) {
                copyOnWrite();
                ((purpose_info) this.instance).setModifyTimestamp(i);
                return this;
            }

            public Builder setPurpose(GUIDE_SPORTS_PURPOSE guide_sports_purpose) {
                copyOnWrite();
                ((purpose_info) this.instance).setPurpose(guide_sports_purpose);
                return this;
            }

            public Builder setPurposeValue(int i) {
                copyOnWrite();
                ((purpose_info) this.instance).setPurposeValue(i);
                return this;
            }

            public Builder setSource(MODIFY_SOURCE modify_source) {
                copyOnWrite();
                ((purpose_info) this.instance).setSource(modify_source);
                return this;
            }

            public Builder setSourceValue(int i) {
                copyOnWrite();
                ((purpose_info) this.instance).setSourceValue(i);
                return this;
            }

            private Builder() {
                super(purpose_info.DEFAULT_INSTANCE);
            }
        }

        static {
            purpose_info purpose_infoVar = new purpose_info();
            DEFAULT_INSTANCE = purpose_infoVar;
            GeneratedMessageLite.registerDefaultInstance(purpose_info.class, purpose_infoVar);
        }

        private purpose_info() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearModifyTimestamp() {
            this.modifyTimestamp_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPurpose() {
            this.purpose_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSource() {
            this.source_ = 0;
        }

        public static purpose_info getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static purpose_info parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (purpose_info) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static purpose_info parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (purpose_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<purpose_info> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModifyTimestamp(int i) {
            this.modifyTimestamp_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPurpose(GUIDE_SPORTS_PURPOSE guide_sports_purpose) {
            this.purpose_ = guide_sports_purpose.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPurposeValue(int i) {
            this.purpose_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSource(MODIFY_SOURCE modify_source) {
            this.source_ = modify_source.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSourceValue(int i) {
            this.source_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new purpose_info();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\u000b\u0003\f", new Object[]{"purpose_", "modifyTimestamp_", "source_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<purpose_info> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (purpose_info.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.purpose_infoOrBuilder
        public int getModifyTimestamp() {
            return this.modifyTimestamp_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.purpose_infoOrBuilder
        public GUIDE_SPORTS_PURPOSE getPurpose() {
            GUIDE_SPORTS_PURPOSE guide_sports_purposeForNumber = GUIDE_SPORTS_PURPOSE.forNumber(this.purpose_);
            return guide_sports_purposeForNumber == null ? GUIDE_SPORTS_PURPOSE.UNRECOGNIZED : guide_sports_purposeForNumber;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.purpose_infoOrBuilder
        public int getPurposeValue() {
            return this.purpose_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.purpose_infoOrBuilder
        public MODIFY_SOURCE getSource() {
            MODIFY_SOURCE modify_sourceForNumber = MODIFY_SOURCE.forNumber(this.source_);
            return modify_sourceForNumber == null ? MODIFY_SOURCE.UNRECOGNIZED : modify_sourceForNumber;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.purpose_infoOrBuilder
        public int getSourceValue() {
            return this.source_;
        }

        public static Builder newBuilder(purpose_info purpose_infoVar) {
            return DEFAULT_INSTANCE.createBuilder(purpose_infoVar);
        }

        public static purpose_info parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (purpose_info) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static purpose_info parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (purpose_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static purpose_info parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (purpose_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static purpose_info parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (purpose_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static purpose_info parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (purpose_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static purpose_info parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (purpose_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static purpose_info parseFrom(InputStream inputStream) throws IOException {
            return (purpose_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static purpose_info parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (purpose_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static purpose_info parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (purpose_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static purpose_info parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (purpose_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface purpose_infoOrBuilder extends MessageLiteOrBuilder {
        int getModifyTimestamp();

        GUIDE_SPORTS_PURPOSE getPurpose();

        int getPurposeValue();

        MODIFY_SOURCE getSource();

        int getSourceValue();
    }

    public static final class question_naire extends GeneratedMessageLite<question_naire, Builder> implements question_naireOrBuilder {
        public static final int ANSWER_TIMESTAMP_FIELD_NUMBER = 1;
        public static final int ANS_FIELD_NUMBER = 3;
        private static final question_naire DEFAULT_INSTANCE;
        private static volatile Parser<question_naire> PARSER = null;
        public static final int SOURCE_FIELD_NUMBER = 2;
        private Internal.ProtobufList<motion_question> ans_ = GeneratedMessageLite.emptyProtobufList();
        private int answerTimestamp_;
        private int source_;

        public static final class Builder extends GeneratedMessageLite.Builder<question_naire, Builder> implements question_naireOrBuilder {
            public Builder addAllAns(Iterable<? extends motion_question> iterable) {
                copyOnWrite();
                ((question_naire) this.instance).addAllAns(iterable);
                return this;
            }

            public Builder addAns(motion_question motion_questionVar) {
                copyOnWrite();
                ((question_naire) this.instance).addAns(motion_questionVar);
                return this;
            }

            public Builder clearAns() {
                copyOnWrite();
                ((question_naire) this.instance).clearAns();
                return this;
            }

            public Builder clearAnswerTimestamp() {
                copyOnWrite();
                ((question_naire) this.instance).clearAnswerTimestamp();
                return this;
            }

            public Builder clearSource() {
                copyOnWrite();
                ((question_naire) this.instance).clearSource();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.question_naireOrBuilder
            public motion_question getAns(int i) {
                return ((question_naire) this.instance).getAns(i);
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.question_naireOrBuilder
            public int getAnsCount() {
                return ((question_naire) this.instance).getAnsCount();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.question_naireOrBuilder
            public List<motion_question> getAnsList() {
                return Collections.unmodifiableList(((question_naire) this.instance).getAnsList());
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.question_naireOrBuilder
            public int getAnswerTimestamp() {
                return ((question_naire) this.instance).getAnswerTimestamp();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.question_naireOrBuilder
            public MODIFY_SOURCE getSource() {
                return ((question_naire) this.instance).getSource();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.question_naireOrBuilder
            public int getSourceValue() {
                return ((question_naire) this.instance).getSourceValue();
            }

            public Builder removeAns(int i) {
                copyOnWrite();
                ((question_naire) this.instance).removeAns(i);
                return this;
            }

            public Builder setAns(int i, motion_question motion_questionVar) {
                copyOnWrite();
                ((question_naire) this.instance).setAns(i, motion_questionVar);
                return this;
            }

            public Builder setAnswerTimestamp(int i) {
                copyOnWrite();
                ((question_naire) this.instance).setAnswerTimestamp(i);
                return this;
            }

            public Builder setSource(MODIFY_SOURCE modify_source) {
                copyOnWrite();
                ((question_naire) this.instance).setSource(modify_source);
                return this;
            }

            public Builder setSourceValue(int i) {
                copyOnWrite();
                ((question_naire) this.instance).setSourceValue(i);
                return this;
            }

            private Builder() {
                super(question_naire.DEFAULT_INSTANCE);
            }

            public Builder addAns(int i, motion_question motion_questionVar) {
                copyOnWrite();
                ((question_naire) this.instance).addAns(i, motion_questionVar);
                return this;
            }

            public Builder setAns(int i, motion_question.Builder builder) {
                copyOnWrite();
                ((question_naire) this.instance).setAns(i, builder.build());
                return this;
            }

            public Builder addAns(motion_question.Builder builder) {
                copyOnWrite();
                ((question_naire) this.instance).addAns(builder.build());
                return this;
            }

            public Builder addAns(int i, motion_question.Builder builder) {
                copyOnWrite();
                ((question_naire) this.instance).addAns(i, builder.build());
                return this;
            }
        }

        static {
            question_naire question_naireVar = new question_naire();
            DEFAULT_INSTANCE = question_naireVar;
            GeneratedMessageLite.registerDefaultInstance(question_naire.class, question_naireVar);
        }

        private question_naire() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllAns(Iterable<? extends motion_question> iterable) {
            ensureAnsIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.ans_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAns(motion_question motion_questionVar) {
            motion_questionVar.getClass();
            ensureAnsIsMutable();
            this.ans_.add(motion_questionVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAns() {
            this.ans_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAnswerTimestamp() {
            this.answerTimestamp_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSource() {
            this.source_ = 0;
        }

        private void ensureAnsIsMutable() {
            Internal.ProtobufList<motion_question> protobufList = this.ans_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.ans_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static question_naire getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static question_naire parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (question_naire) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static question_naire parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (question_naire) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<question_naire> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeAns(int i) {
            ensureAnsIsMutable();
            this.ans_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAns(int i, motion_question motion_questionVar) {
            motion_questionVar.getClass();
            ensureAnsIsMutable();
            this.ans_.set(i, motion_questionVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAnswerTimestamp(int i) {
            this.answerTimestamp_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSource(MODIFY_SOURCE modify_source) {
            this.source_ = modify_source.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSourceValue(int i) {
            this.source_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new question_naire();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002\f\u0003\u001b", new Object[]{"answerTimestamp_", "source_", "ans_", motion_question.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<question_naire> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (question_naire.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.question_naireOrBuilder
        public motion_question getAns(int i) {
            return this.ans_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.question_naireOrBuilder
        public int getAnsCount() {
            return this.ans_.size();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.question_naireOrBuilder
        public List<motion_question> getAnsList() {
            return this.ans_;
        }

        public motion_questionOrBuilder getAnsOrBuilder(int i) {
            return this.ans_.get(i);
        }

        public List<? extends motion_questionOrBuilder> getAnsOrBuilderList() {
            return this.ans_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.question_naireOrBuilder
        public int getAnswerTimestamp() {
            return this.answerTimestamp_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.question_naireOrBuilder
        public MODIFY_SOURCE getSource() {
            MODIFY_SOURCE modify_sourceForNumber = MODIFY_SOURCE.forNumber(this.source_);
            return modify_sourceForNumber == null ? MODIFY_SOURCE.UNRECOGNIZED : modify_sourceForNumber;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.question_naireOrBuilder
        public int getSourceValue() {
            return this.source_;
        }

        public static Builder newBuilder(question_naire question_naireVar) {
            return DEFAULT_INSTANCE.createBuilder(question_naireVar);
        }

        public static question_naire parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (question_naire) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static question_naire parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (question_naire) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static question_naire parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (question_naire) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAns(int i, motion_question motion_questionVar) {
            motion_questionVar.getClass();
            ensureAnsIsMutable();
            this.ans_.add(i, motion_questionVar);
        }

        public static question_naire parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (question_naire) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static question_naire parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (question_naire) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static question_naire parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (question_naire) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static question_naire parseFrom(InputStream inputStream) throws IOException {
            return (question_naire) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static question_naire parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (question_naire) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static question_naire parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (question_naire) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static question_naire parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (question_naire) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface question_naireOrBuilder extends MessageLiteOrBuilder {
        motion_question getAns(int i);

        int getAnsCount();

        List<motion_question> getAnsList();

        int getAnswerTimestamp();

        MODIFY_SOURCE getSource();

        int getSourceValue();
    }

    public static final class sleep_cell extends GeneratedMessageLite<sleep_cell, Builder> implements sleep_cellOrBuilder {
        private static final sleep_cell DEFAULT_INSTANCE;
        private static volatile Parser<sleep_cell> PARSER = null;
        public static final int SLEEP_DURATION_FIELD_NUMBER = 2;
        public static final int SLEEP_SCORE_FIELD_NUMBER = 1;
        private int sleepDuration_;
        private int sleepScore_;

        public static final class Builder extends GeneratedMessageLite.Builder<sleep_cell, Builder> implements sleep_cellOrBuilder {
            public Builder clearSleepDuration() {
                copyOnWrite();
                ((sleep_cell) this.instance).clearSleepDuration();
                return this;
            }

            public Builder clearSleepScore() {
                copyOnWrite();
                ((sleep_cell) this.instance).clearSleepScore();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sleep_cellOrBuilder
            public int getSleepDuration() {
                return ((sleep_cell) this.instance).getSleepDuration();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sleep_cellOrBuilder
            public int getSleepScore() {
                return ((sleep_cell) this.instance).getSleepScore();
            }

            public Builder setSleepDuration(int i) {
                copyOnWrite();
                ((sleep_cell) this.instance).setSleepDuration(i);
                return this;
            }

            public Builder setSleepScore(int i) {
                copyOnWrite();
                ((sleep_cell) this.instance).setSleepScore(i);
                return this;
            }

            private Builder() {
                super(sleep_cell.DEFAULT_INSTANCE);
            }
        }

        static {
            sleep_cell sleep_cellVar = new sleep_cell();
            DEFAULT_INSTANCE = sleep_cellVar;
            GeneratedMessageLite.registerDefaultInstance(sleep_cell.class, sleep_cellVar);
        }

        private sleep_cell() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSleepDuration() {
            this.sleepDuration_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSleepScore() {
            this.sleepScore_ = 0;
        }

        public static sleep_cell getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static sleep_cell parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (sleep_cell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static sleep_cell parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (sleep_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<sleep_cell> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSleepDuration(int i) {
            this.sleepDuration_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSleepScore(int i) {
            this.sleepScore_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new sleep_cell();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"sleepScore_", "sleepDuration_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<sleep_cell> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (sleep_cell.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.sleep_cellOrBuilder
        public int getSleepDuration() {
            return this.sleepDuration_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.sleep_cellOrBuilder
        public int getSleepScore() {
            return this.sleepScore_;
        }

        public static Builder newBuilder(sleep_cell sleep_cellVar) {
            return DEFAULT_INSTANCE.createBuilder(sleep_cellVar);
        }

        public static sleep_cell parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (sleep_cell) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static sleep_cell parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (sleep_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static sleep_cell parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (sleep_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static sleep_cell parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (sleep_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static sleep_cell parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (sleep_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static sleep_cell parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (sleep_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static sleep_cell parseFrom(InputStream inputStream) throws IOException {
            return (sleep_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static sleep_cell parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (sleep_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static sleep_cell parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (sleep_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static sleep_cell parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (sleep_cell) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface sleep_cellOrBuilder extends MessageLiteOrBuilder {
        int getSleepDuration();

        int getSleepScore();
    }

    public static final class sport_cell_info extends GeneratedMessageLite<sport_cell_info, Builder> implements sport_cell_infoOrBuilder {
        public static final int AVG_HR_FIELD_NUMBER = 4;
        private static final sport_cell_info DEFAULT_INSTANCE;
        public static final int DURATION_FIELD_NUMBER = 3;
        public static final int KCAL_FIELD_NUMBER = 5;
        private static volatile Parser<sport_cell_info> PARSER = null;
        public static final int SPORT_MODE_FIELD_NUMBER = 2;
        public static final int SPORT_STRENGTH_FIELD_NUMBER = 6;
        public static final int START_TIME_FIELD_NUMBER = 1;
        private int avgHr_;
        private int duration_;
        private int kcal_;
        private int sportMode_;
        private int sportStrength_;
        private int startTime_;

        public static final class Builder extends GeneratedMessageLite.Builder<sport_cell_info, Builder> implements sport_cell_infoOrBuilder {
            public Builder clearAvgHr() {
                copyOnWrite();
                ((sport_cell_info) this.instance).clearAvgHr();
                return this;
            }

            public Builder clearDuration() {
                copyOnWrite();
                ((sport_cell_info) this.instance).clearDuration();
                return this;
            }

            public Builder clearKcal() {
                copyOnWrite();
                ((sport_cell_info) this.instance).clearKcal();
                return this;
            }

            public Builder clearSportMode() {
                copyOnWrite();
                ((sport_cell_info) this.instance).clearSportMode();
                return this;
            }

            public Builder clearSportStrength() {
                copyOnWrite();
                ((sport_cell_info) this.instance).clearSportStrength();
                return this;
            }

            public Builder clearStartTime() {
                copyOnWrite();
                ((sport_cell_info) this.instance).clearStartTime();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sport_cell_infoOrBuilder
            public int getAvgHr() {
                return ((sport_cell_info) this.instance).getAvgHr();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sport_cell_infoOrBuilder
            public int getDuration() {
                return ((sport_cell_info) this.instance).getDuration();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sport_cell_infoOrBuilder
            public int getKcal() {
                return ((sport_cell_info) this.instance).getKcal();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sport_cell_infoOrBuilder
            public int getSportMode() {
                return ((sport_cell_info) this.instance).getSportMode();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sport_cell_infoOrBuilder
            public MOTION_POST_SPORTS_STATUS getSportStrength() {
                return ((sport_cell_info) this.instance).getSportStrength();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sport_cell_infoOrBuilder
            public int getSportStrengthValue() {
                return ((sport_cell_info) this.instance).getSportStrengthValue();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sport_cell_infoOrBuilder
            public int getStartTime() {
                return ((sport_cell_info) this.instance).getStartTime();
            }

            public Builder setAvgHr(int i) {
                copyOnWrite();
                ((sport_cell_info) this.instance).setAvgHr(i);
                return this;
            }

            public Builder setDuration(int i) {
                copyOnWrite();
                ((sport_cell_info) this.instance).setDuration(i);
                return this;
            }

            public Builder setKcal(int i) {
                copyOnWrite();
                ((sport_cell_info) this.instance).setKcal(i);
                return this;
            }

            public Builder setSportMode(int i) {
                copyOnWrite();
                ((sport_cell_info) this.instance).setSportMode(i);
                return this;
            }

            public Builder setSportStrength(MOTION_POST_SPORTS_STATUS motion_post_sports_status) {
                copyOnWrite();
                ((sport_cell_info) this.instance).setSportStrength(motion_post_sports_status);
                return this;
            }

            public Builder setSportStrengthValue(int i) {
                copyOnWrite();
                ((sport_cell_info) this.instance).setSportStrengthValue(i);
                return this;
            }

            public Builder setStartTime(int i) {
                copyOnWrite();
                ((sport_cell_info) this.instance).setStartTime(i);
                return this;
            }

            private Builder() {
                super(sport_cell_info.DEFAULT_INSTANCE);
            }
        }

        static {
            sport_cell_info sport_cell_infoVar = new sport_cell_info();
            DEFAULT_INSTANCE = sport_cell_infoVar;
            GeneratedMessageLite.registerDefaultInstance(sport_cell_info.class, sport_cell_infoVar);
        }

        private sport_cell_info() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAvgHr() {
            this.avgHr_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDuration() {
            this.duration_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearKcal() {
            this.kcal_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSportMode() {
            this.sportMode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSportStrength() {
            this.sportStrength_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStartTime() {
            this.startTime_ = 0;
        }

        public static sport_cell_info getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static sport_cell_info parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (sport_cell_info) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static sport_cell_info parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (sport_cell_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<sport_cell_info> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAvgHr(int i) {
            this.avgHr_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDuration(int i) {
            this.duration_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setKcal(int i) {
            this.kcal_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSportMode(int i) {
            this.sportMode_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSportStrength(MOTION_POST_SPORTS_STATUS motion_post_sports_status) {
            this.sportStrength_ = motion_post_sports_status.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSportStrengthValue(int i) {
            this.sportStrength_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStartTime(int i) {
            this.startTime_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new sport_cell_info();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\u000b\u0004\u000b\u0005\u000b\u0006\f", new Object[]{"startTime_", "sportMode_", "duration_", "avgHr_", "kcal_", "sportStrength_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<sport_cell_info> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (sport_cell_info.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.sport_cell_infoOrBuilder
        public int getAvgHr() {
            return this.avgHr_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.sport_cell_infoOrBuilder
        public int getDuration() {
            return this.duration_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.sport_cell_infoOrBuilder
        public int getKcal() {
            return this.kcal_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.sport_cell_infoOrBuilder
        public int getSportMode() {
            return this.sportMode_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.sport_cell_infoOrBuilder
        public MOTION_POST_SPORTS_STATUS getSportStrength() {
            MOTION_POST_SPORTS_STATUS motion_post_sports_statusForNumber = MOTION_POST_SPORTS_STATUS.forNumber(this.sportStrength_);
            return motion_post_sports_statusForNumber == null ? MOTION_POST_SPORTS_STATUS.UNRECOGNIZED : motion_post_sports_statusForNumber;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.sport_cell_infoOrBuilder
        public int getSportStrengthValue() {
            return this.sportStrength_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.sport_cell_infoOrBuilder
        public int getStartTime() {
            return this.startTime_;
        }

        public static Builder newBuilder(sport_cell_info sport_cell_infoVar) {
            return DEFAULT_INSTANCE.createBuilder(sport_cell_infoVar);
        }

        public static sport_cell_info parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (sport_cell_info) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static sport_cell_info parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (sport_cell_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static sport_cell_info parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (sport_cell_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static sport_cell_info parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (sport_cell_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static sport_cell_info parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (sport_cell_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static sport_cell_info parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (sport_cell_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static sport_cell_info parseFrom(InputStream inputStream) throws IOException {
            return (sport_cell_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static sport_cell_info parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (sport_cell_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static sport_cell_info parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (sport_cell_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static sport_cell_info parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (sport_cell_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface sport_cell_infoOrBuilder extends MessageLiteOrBuilder {
        int getAvgHr();

        int getDuration();

        int getKcal();

        int getSportMode();

        MOTION_POST_SPORTS_STATUS getSportStrength();

        int getSportStrengthValue();

        int getStartTime();
    }

    public static final class sport_strength extends GeneratedMessageLite<sport_strength, Builder> implements sport_strengthOrBuilder {
        private static final sport_strength DEFAULT_INSTANCE;
        public static final int MAX_HR_FIELD_NUMBER = 2;
        public static final int MIN_HR_FIELD_NUMBER = 1;
        private static volatile Parser<sport_strength> PARSER;
        private int maxHr_;
        private int minHr_;

        public static final class Builder extends GeneratedMessageLite.Builder<sport_strength, Builder> implements sport_strengthOrBuilder {
            public Builder clearMaxHr() {
                copyOnWrite();
                ((sport_strength) this.instance).clearMaxHr();
                return this;
            }

            public Builder clearMinHr() {
                copyOnWrite();
                ((sport_strength) this.instance).clearMinHr();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sport_strengthOrBuilder
            public int getMaxHr() {
                return ((sport_strength) this.instance).getMaxHr();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sport_strengthOrBuilder
            public int getMinHr() {
                return ((sport_strength) this.instance).getMinHr();
            }

            public Builder setMaxHr(int i) {
                copyOnWrite();
                ((sport_strength) this.instance).setMaxHr(i);
                return this;
            }

            public Builder setMinHr(int i) {
                copyOnWrite();
                ((sport_strength) this.instance).setMinHr(i);
                return this;
            }

            private Builder() {
                super(sport_strength.DEFAULT_INSTANCE);
            }
        }

        static {
            sport_strength sport_strengthVar = new sport_strength();
            DEFAULT_INSTANCE = sport_strengthVar;
            GeneratedMessageLite.registerDefaultInstance(sport_strength.class, sport_strengthVar);
        }

        private sport_strength() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMaxHr() {
            this.maxHr_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMinHr() {
            this.minHr_ = 0;
        }

        public static sport_strength getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static sport_strength parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (sport_strength) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static sport_strength parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (sport_strength) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<sport_strength> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMaxHr(int i) {
            this.maxHr_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMinHr(int i) {
            this.minHr_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new sport_strength();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"minHr_", "maxHr_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<sport_strength> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (sport_strength.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.sport_strengthOrBuilder
        public int getMaxHr() {
            return this.maxHr_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.sport_strengthOrBuilder
        public int getMinHr() {
            return this.minHr_;
        }

        public static Builder newBuilder(sport_strength sport_strengthVar) {
            return DEFAULT_INSTANCE.createBuilder(sport_strengthVar);
        }

        public static sport_strength parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (sport_strength) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static sport_strength parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (sport_strength) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static sport_strength parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (sport_strength) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static sport_strength parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (sport_strength) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static sport_strength parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (sport_strength) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static sport_strength parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (sport_strength) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static sport_strength parseFrom(InputStream inputStream) throws IOException {
            return (sport_strength) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static sport_strength parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (sport_strength) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static sport_strength parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (sport_strength) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static sport_strength parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (sport_strength) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface sport_strengthOrBuilder extends MessageLiteOrBuilder {
        int getMaxHr();

        int getMinHr();
    }

    public static final class sport_working_info extends GeneratedMessageLite<sport_working_info, Builder> implements sport_working_infoOrBuilder {
        public static final int DATA_FIELD_NUMBER = 1;
        private static final sport_working_info DEFAULT_INSTANCE;
        private static volatile Parser<sport_working_info> PARSER;
        private Internal.ProtobufList<sport_cell_info> data_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<sport_working_info, Builder> implements sport_working_infoOrBuilder {
            public Builder addAllData(Iterable<? extends sport_cell_info> iterable) {
                copyOnWrite();
                ((sport_working_info) this.instance).addAllData(iterable);
                return this;
            }

            public Builder addData(sport_cell_info sport_cell_infoVar) {
                copyOnWrite();
                ((sport_working_info) this.instance).addData(sport_cell_infoVar);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((sport_working_info) this.instance).clearData();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sport_working_infoOrBuilder
            public sport_cell_info getData(int i) {
                return ((sport_working_info) this.instance).getData(i);
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sport_working_infoOrBuilder
            public int getDataCount() {
                return ((sport_working_info) this.instance).getDataCount();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sport_working_infoOrBuilder
            public List<sport_cell_info> getDataList() {
                return Collections.unmodifiableList(((sport_working_info) this.instance).getDataList());
            }

            public Builder removeData(int i) {
                copyOnWrite();
                ((sport_working_info) this.instance).removeData(i);
                return this;
            }

            public Builder setData(int i, sport_cell_info sport_cell_infoVar) {
                copyOnWrite();
                ((sport_working_info) this.instance).setData(i, sport_cell_infoVar);
                return this;
            }

            private Builder() {
                super(sport_working_info.DEFAULT_INSTANCE);
            }

            public Builder addData(int i, sport_cell_info sport_cell_infoVar) {
                copyOnWrite();
                ((sport_working_info) this.instance).addData(i, sport_cell_infoVar);
                return this;
            }

            public Builder setData(int i, sport_cell_info.Builder builder) {
                copyOnWrite();
                ((sport_working_info) this.instance).setData(i, builder.build());
                return this;
            }

            public Builder addData(sport_cell_info.Builder builder) {
                copyOnWrite();
                ((sport_working_info) this.instance).addData(builder.build());
                return this;
            }

            public Builder addData(int i, sport_cell_info.Builder builder) {
                copyOnWrite();
                ((sport_working_info) this.instance).addData(i, builder.build());
                return this;
            }
        }

        static {
            sport_working_info sport_working_infoVar = new sport_working_info();
            DEFAULT_INSTANCE = sport_working_infoVar;
            GeneratedMessageLite.registerDefaultInstance(sport_working_info.class, sport_working_infoVar);
        }

        private sport_working_info() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllData(Iterable<? extends sport_cell_info> iterable) {
            ensureDataIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.data_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addData(sport_cell_info sport_cell_infoVar) {
            sport_cell_infoVar.getClass();
            ensureDataIsMutable();
            this.data_.add(sport_cell_infoVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureDataIsMutable() {
            Internal.ProtobufList<sport_cell_info> protobufList = this.data_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.data_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static sport_working_info getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static sport_working_info parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (sport_working_info) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static sport_working_info parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (sport_working_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<sport_working_info> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeData(int i) {
            ensureDataIsMutable();
            this.data_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(int i, sport_cell_info sport_cell_infoVar) {
            sport_cell_infoVar.getClass();
            ensureDataIsMutable();
            this.data_.set(i, sport_cell_infoVar);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new sport_working_info();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"data_", sport_cell_info.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<sport_working_info> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (sport_working_info.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.sport_working_infoOrBuilder
        public sport_cell_info getData(int i) {
            return this.data_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.sport_working_infoOrBuilder
        public int getDataCount() {
            return this.data_.size();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.sport_working_infoOrBuilder
        public List<sport_cell_info> getDataList() {
            return this.data_;
        }

        public sport_cell_infoOrBuilder getDataOrBuilder(int i) {
            return this.data_.get(i);
        }

        public List<? extends sport_cell_infoOrBuilder> getDataOrBuilderList() {
            return this.data_;
        }

        public static Builder newBuilder(sport_working_info sport_working_infoVar) {
            return DEFAULT_INSTANCE.createBuilder(sport_working_infoVar);
        }

        public static sport_working_info parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (sport_working_info) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static sport_working_info parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (sport_working_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static sport_working_info parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (sport_working_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addData(int i, sport_cell_info sport_cell_infoVar) {
            sport_cell_infoVar.getClass();
            ensureDataIsMutable();
            this.data_.add(i, sport_cell_infoVar);
        }

        public static sport_working_info parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (sport_working_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static sport_working_info parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (sport_working_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static sport_working_info parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (sport_working_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static sport_working_info parseFrom(InputStream inputStream) throws IOException {
            return (sport_working_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static sport_working_info parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (sport_working_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static sport_working_info parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (sport_working_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static sport_working_info parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (sport_working_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface sport_working_infoOrBuilder extends MessageLiteOrBuilder {
        sport_cell_info getData(int i);

        int getDataCount();

        List<sport_cell_info> getDataList();
    }

    public static final class sports_rec extends GeneratedMessageLite<sports_rec, Builder> implements sports_recOrBuilder {
        public static final int COURSEJSONDATA_FIELD_NUMBER = 4;
        private static final sports_rec DEFAULT_INSTANCE;
        public static final int DURATION_FIELD_NUMBER = 2;
        public static final int HR_FIELD_NUMBER = 1;
        private static volatile Parser<sports_rec> PARSER = null;
        public static final int RESULT_IS_FATMAX_FIELD_NUMBER = 5;
        public static final int SPORT_TYPE_FIELD_NUMBER = 3;
        private int bitField0_;
        private ByteString courseJsonData_ = ByteString.EMPTY;
        private int duration_;
        private sport_strength hr_;
        private int resultIsFatmax_;
        private int sportType_;

        public static final class Builder extends GeneratedMessageLite.Builder<sports_rec, Builder> implements sports_recOrBuilder {
            public Builder clearCourseJsonData() {
                copyOnWrite();
                ((sports_rec) this.instance).clearCourseJsonData();
                return this;
            }

            public Builder clearDuration() {
                copyOnWrite();
                ((sports_rec) this.instance).clearDuration();
                return this;
            }

            public Builder clearHr() {
                copyOnWrite();
                ((sports_rec) this.instance).clearHr();
                return this;
            }

            public Builder clearResultIsFatmax() {
                copyOnWrite();
                ((sports_rec) this.instance).clearResultIsFatmax();
                return this;
            }

            public Builder clearSportType() {
                copyOnWrite();
                ((sports_rec) this.instance).clearSportType();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sports_recOrBuilder
            public ByteString getCourseJsonData() {
                return ((sports_rec) this.instance).getCourseJsonData();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sports_recOrBuilder
            public int getDuration() {
                return ((sports_rec) this.instance).getDuration();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sports_recOrBuilder
            public sport_strength getHr() {
                return ((sports_rec) this.instance).getHr();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sports_recOrBuilder
            public int getResultIsFatmax() {
                return ((sports_rec) this.instance).getResultIsFatmax();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sports_recOrBuilder
            public int getSportType() {
                return ((sports_rec) this.instance).getSportType();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sports_recOrBuilder
            public boolean hasCourseJsonData() {
                return ((sports_rec) this.instance).hasCourseJsonData();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.sports_recOrBuilder
            public boolean hasHr() {
                return ((sports_rec) this.instance).hasHr();
            }

            public Builder mergeHr(sport_strength sport_strengthVar) {
                copyOnWrite();
                ((sports_rec) this.instance).mergeHr(sport_strengthVar);
                return this;
            }

            public Builder setCourseJsonData(ByteString byteString) {
                copyOnWrite();
                ((sports_rec) this.instance).setCourseJsonData(byteString);
                return this;
            }

            public Builder setDuration(int i) {
                copyOnWrite();
                ((sports_rec) this.instance).setDuration(i);
                return this;
            }

            public Builder setHr(sport_strength sport_strengthVar) {
                copyOnWrite();
                ((sports_rec) this.instance).setHr(sport_strengthVar);
                return this;
            }

            public Builder setResultIsFatmax(int i) {
                copyOnWrite();
                ((sports_rec) this.instance).setResultIsFatmax(i);
                return this;
            }

            public Builder setSportType(int i) {
                copyOnWrite();
                ((sports_rec) this.instance).setSportType(i);
                return this;
            }

            private Builder() {
                super(sports_rec.DEFAULT_INSTANCE);
            }

            public Builder setHr(sport_strength.Builder builder) {
                copyOnWrite();
                ((sports_rec) this.instance).setHr(builder.build());
                return this;
            }
        }

        static {
            sports_rec sports_recVar = new sports_rec();
            DEFAULT_INSTANCE = sports_recVar;
            GeneratedMessageLite.registerDefaultInstance(sports_rec.class, sports_recVar);
        }

        private sports_rec() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCourseJsonData() {
            this.bitField0_ &= -3;
            this.courseJsonData_ = getDefaultInstance().getCourseJsonData();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDuration() {
            this.duration_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHr() {
            this.hr_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResultIsFatmax() {
            this.resultIsFatmax_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSportType() {
            this.sportType_ = 0;
        }

        public static sports_rec getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHr(sport_strength sport_strengthVar) {
            sport_strengthVar.getClass();
            sport_strength sport_strengthVar2 = this.hr_;
            if (sport_strengthVar2 == null || sport_strengthVar2 == sport_strength.getDefaultInstance()) {
                this.hr_ = sport_strengthVar;
            } else {
                this.hr_ = sport_strength.newBuilder(this.hr_).mergeFrom((sport_strength.Builder) sport_strengthVar).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static sports_rec parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (sports_rec) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static sports_rec parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (sports_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<sports_rec> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCourseJsonData(ByteString byteString) {
            byteString.getClass();
            this.bitField0_ |= 2;
            this.courseJsonData_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDuration(int i) {
            this.duration_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHr(sport_strength sport_strengthVar) {
            sport_strengthVar.getClass();
            this.hr_ = sport_strengthVar;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResultIsFatmax(int i) {
            this.resultIsFatmax_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSportType(int i) {
            this.sportType_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new sports_rec();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b\u0004ည\u0001\u0005\u000b", new Object[]{"bitField0_", "hr_", "duration_", "sportType_", "courseJsonData_", "resultIsFatmax_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<sports_rec> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (sports_rec.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.sports_recOrBuilder
        public ByteString getCourseJsonData() {
            return this.courseJsonData_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.sports_recOrBuilder
        public int getDuration() {
            return this.duration_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.sports_recOrBuilder
        public sport_strength getHr() {
            sport_strength sport_strengthVar = this.hr_;
            return sport_strengthVar == null ? sport_strength.getDefaultInstance() : sport_strengthVar;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.sports_recOrBuilder
        public int getResultIsFatmax() {
            return this.resultIsFatmax_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.sports_recOrBuilder
        public int getSportType() {
            return this.sportType_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.sports_recOrBuilder
        public boolean hasCourseJsonData() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.sports_recOrBuilder
        public boolean hasHr() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(sports_rec sports_recVar) {
            return DEFAULT_INSTANCE.createBuilder(sports_recVar);
        }

        public static sports_rec parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (sports_rec) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static sports_rec parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (sports_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static sports_rec parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (sports_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static sports_rec parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (sports_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static sports_rec parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (sports_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static sports_rec parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (sports_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static sports_rec parseFrom(InputStream inputStream) throws IOException {
            return (sports_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static sports_rec parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (sports_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static sports_rec parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (sports_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static sports_rec parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (sports_rec) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface sports_recOrBuilder extends MessageLiteOrBuilder {
        ByteString getCourseJsonData();

        int getDuration();

        sport_strength getHr();

        int getResultIsFatmax();

        int getSportType();

        boolean hasCourseJsonData();

        boolean hasHr();
    }

    public static final class status_entry extends GeneratedMessageLite<status_entry, Builder> implements status_entryOrBuilder {
        private static final status_entry DEFAULT_INSTANCE;
        public static final int ENTRY_FIELD_NUMBER = 1;
        private static volatile Parser<status_entry> PARSER;
        private Internal.ProtobufList<level_entry_data> entry_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<status_entry, Builder> implements status_entryOrBuilder {
            public Builder addAllEntry(Iterable<? extends level_entry_data> iterable) {
                copyOnWrite();
                ((status_entry) this.instance).addAllEntry(iterable);
                return this;
            }

            public Builder addEntry(level_entry_data level_entry_dataVar) {
                copyOnWrite();
                ((status_entry) this.instance).addEntry(level_entry_dataVar);
                return this;
            }

            public Builder clearEntry() {
                copyOnWrite();
                ((status_entry) this.instance).clearEntry();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.status_entryOrBuilder
            public level_entry_data getEntry(int i) {
                return ((status_entry) this.instance).getEntry(i);
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.status_entryOrBuilder
            public int getEntryCount() {
                return ((status_entry) this.instance).getEntryCount();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.status_entryOrBuilder
            public List<level_entry_data> getEntryList() {
                return Collections.unmodifiableList(((status_entry) this.instance).getEntryList());
            }

            public Builder removeEntry(int i) {
                copyOnWrite();
                ((status_entry) this.instance).removeEntry(i);
                return this;
            }

            public Builder setEntry(int i, level_entry_data level_entry_dataVar) {
                copyOnWrite();
                ((status_entry) this.instance).setEntry(i, level_entry_dataVar);
                return this;
            }

            private Builder() {
                super(status_entry.DEFAULT_INSTANCE);
            }

            public Builder addEntry(int i, level_entry_data level_entry_dataVar) {
                copyOnWrite();
                ((status_entry) this.instance).addEntry(i, level_entry_dataVar);
                return this;
            }

            public Builder setEntry(int i, level_entry_data.Builder builder) {
                copyOnWrite();
                ((status_entry) this.instance).setEntry(i, builder.build());
                return this;
            }

            public Builder addEntry(level_entry_data.Builder builder) {
                copyOnWrite();
                ((status_entry) this.instance).addEntry(builder.build());
                return this;
            }

            public Builder addEntry(int i, level_entry_data.Builder builder) {
                copyOnWrite();
                ((status_entry) this.instance).addEntry(i, builder.build());
                return this;
            }
        }

        static {
            status_entry status_entryVar = new status_entry();
            DEFAULT_INSTANCE = status_entryVar;
            GeneratedMessageLite.registerDefaultInstance(status_entry.class, status_entryVar);
        }

        private status_entry() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllEntry(Iterable<? extends level_entry_data> iterable) {
            ensureEntryIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.entry_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addEntry(level_entry_data level_entry_dataVar) {
            level_entry_dataVar.getClass();
            ensureEntryIsMutable();
            this.entry_.add(level_entry_dataVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEntry() {
            this.entry_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureEntryIsMutable() {
            Internal.ProtobufList<level_entry_data> protobufList = this.entry_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.entry_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static status_entry getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static status_entry parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (status_entry) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static status_entry parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (status_entry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<status_entry> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeEntry(int i) {
            ensureEntryIsMutable();
            this.entry_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEntry(int i, level_entry_data level_entry_dataVar) {
            level_entry_dataVar.getClass();
            ensureEntryIsMutable();
            this.entry_.set(i, level_entry_dataVar);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new status_entry();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"entry_", level_entry_data.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<status_entry> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (status_entry.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.status_entryOrBuilder
        public level_entry_data getEntry(int i) {
            return this.entry_.get(i);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.status_entryOrBuilder
        public int getEntryCount() {
            return this.entry_.size();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.status_entryOrBuilder
        public List<level_entry_data> getEntryList() {
            return this.entry_;
        }

        public level_entry_dataOrBuilder getEntryOrBuilder(int i) {
            return this.entry_.get(i);
        }

        public List<? extends level_entry_dataOrBuilder> getEntryOrBuilderList() {
            return this.entry_;
        }

        public static Builder newBuilder(status_entry status_entryVar) {
            return DEFAULT_INSTANCE.createBuilder(status_entryVar);
        }

        public static status_entry parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (status_entry) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static status_entry parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (status_entry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static status_entry parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (status_entry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addEntry(int i, level_entry_data level_entry_dataVar) {
            level_entry_dataVar.getClass();
            ensureEntryIsMutable();
            this.entry_.add(i, level_entry_dataVar);
        }

        public static status_entry parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (status_entry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static status_entry parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (status_entry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static status_entry parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (status_entry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static status_entry parseFrom(InputStream inputStream) throws IOException {
            return (status_entry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static status_entry parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (status_entry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static status_entry parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (status_entry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static status_entry parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (status_entry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface status_entryOrBuilder extends MessageLiteOrBuilder {
        level_entry_data getEntry(int i);

        int getEntryCount();

        List<level_entry_data> getEntryList();
    }

    public static final class user_base_hr_info extends GeneratedMessageLite<user_base_hr_info, Builder> implements user_base_hr_infoOrBuilder {
        private static final user_base_hr_info DEFAULT_INSTANCE;
        public static final int HR_SEC_FIELD_NUMBER = 3;
        public static final int MAX_HR_FIELD_NUMBER = 2;
        private static volatile Parser<user_base_hr_info> PARSER = null;
        public static final int REST_HR_FIELD_NUMBER = 1;
        private int hrSecMemoizedSerializedSize = -1;
        private Internal.IntList hrSec_ = GeneratedMessageLite.emptyIntList();
        private int maxHr_;
        private int restHr_;

        public static final class Builder extends GeneratedMessageLite.Builder<user_base_hr_info, Builder> implements user_base_hr_infoOrBuilder {
            public Builder addAllHrSec(Iterable<? extends Integer> iterable) {
                copyOnWrite();
                ((user_base_hr_info) this.instance).addAllHrSec(iterable);
                return this;
            }

            public Builder addHrSec(int i) {
                copyOnWrite();
                ((user_base_hr_info) this.instance).addHrSec(i);
                return this;
            }

            public Builder clearHrSec() {
                copyOnWrite();
                ((user_base_hr_info) this.instance).clearHrSec();
                return this;
            }

            public Builder clearMaxHr() {
                copyOnWrite();
                ((user_base_hr_info) this.instance).clearMaxHr();
                return this;
            }

            public Builder clearRestHr() {
                copyOnWrite();
                ((user_base_hr_info) this.instance).clearRestHr();
                return this;
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.user_base_hr_infoOrBuilder
            public int getHrSec(int i) {
                return ((user_base_hr_info) this.instance).getHrSec(i);
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.user_base_hr_infoOrBuilder
            public int getHrSecCount() {
                return ((user_base_hr_info) this.instance).getHrSecCount();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.user_base_hr_infoOrBuilder
            public List<Integer> getHrSecList() {
                return Collections.unmodifiableList(((user_base_hr_info) this.instance).getHrSecList());
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.user_base_hr_infoOrBuilder
            public int getMaxHr() {
                return ((user_base_hr_info) this.instance).getMaxHr();
            }

            @Override // com.heytap.sportwatch.proto.RecommendProto.user_base_hr_infoOrBuilder
            public int getRestHr() {
                return ((user_base_hr_info) this.instance).getRestHr();
            }

            public Builder setHrSec(int i, int i2) {
                copyOnWrite();
                ((user_base_hr_info) this.instance).setHrSec(i, i2);
                return this;
            }

            public Builder setMaxHr(int i) {
                copyOnWrite();
                ((user_base_hr_info) this.instance).setMaxHr(i);
                return this;
            }

            public Builder setRestHr(int i) {
                copyOnWrite();
                ((user_base_hr_info) this.instance).setRestHr(i);
                return this;
            }

            private Builder() {
                super(user_base_hr_info.DEFAULT_INSTANCE);
            }
        }

        static {
            user_base_hr_info user_base_hr_infoVar = new user_base_hr_info();
            DEFAULT_INSTANCE = user_base_hr_infoVar;
            GeneratedMessageLite.registerDefaultInstance(user_base_hr_info.class, user_base_hr_infoVar);
        }

        private user_base_hr_info() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllHrSec(Iterable<? extends Integer> iterable) {
            ensureHrSecIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.hrSec_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addHrSec(int i) {
            ensureHrSecIsMutable();
            this.hrSec_.addInt(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHrSec() {
            this.hrSec_ = GeneratedMessageLite.emptyIntList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMaxHr() {
            this.maxHr_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRestHr() {
            this.restHr_ = 0;
        }

        private void ensureHrSecIsMutable() {
            Internal.IntList intList = this.hrSec_;
            if (intList.isModifiable()) {
                return;
            }
            this.hrSec_ = GeneratedMessageLite.mutableCopy(intList);
        }

        public static user_base_hr_info getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static user_base_hr_info parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (user_base_hr_info) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static user_base_hr_info parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (user_base_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<user_base_hr_info> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHrSec(int i, int i2) {
            ensureHrSecIsMutable();
            this.hrSec_.setInt(i, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMaxHr(int i) {
            this.maxHr_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRestHr(int i) {
            this.restHr_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new user_base_hr_info();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003+", new Object[]{"restHr_", "maxHr_", "hrSec_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<user_base_hr_info> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (user_base_hr_info.class) {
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

        @Override // com.heytap.sportwatch.proto.RecommendProto.user_base_hr_infoOrBuilder
        public int getHrSec(int i) {
            return this.hrSec_.getInt(i);
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.user_base_hr_infoOrBuilder
        public int getHrSecCount() {
            return this.hrSec_.size();
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.user_base_hr_infoOrBuilder
        public List<Integer> getHrSecList() {
            return this.hrSec_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.user_base_hr_infoOrBuilder
        public int getMaxHr() {
            return this.maxHr_;
        }

        @Override // com.heytap.sportwatch.proto.RecommendProto.user_base_hr_infoOrBuilder
        public int getRestHr() {
            return this.restHr_;
        }

        public static Builder newBuilder(user_base_hr_info user_base_hr_infoVar) {
            return DEFAULT_INSTANCE.createBuilder(user_base_hr_infoVar);
        }

        public static user_base_hr_info parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (user_base_hr_info) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static user_base_hr_info parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (user_base_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static user_base_hr_info parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (user_base_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static user_base_hr_info parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (user_base_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static user_base_hr_info parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (user_base_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static user_base_hr_info parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (user_base_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static user_base_hr_info parseFrom(InputStream inputStream) throws IOException {
            return (user_base_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static user_base_hr_info parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (user_base_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static user_base_hr_info parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (user_base_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static user_base_hr_info parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (user_base_hr_info) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface user_base_hr_infoOrBuilder extends MessageLiteOrBuilder {
        int getHrSec(int i);

        int getHrSecCount();

        List<Integer> getHrSecList();

        int getMaxHr();

        int getRestHr();
    }

    private RecommendProto() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
