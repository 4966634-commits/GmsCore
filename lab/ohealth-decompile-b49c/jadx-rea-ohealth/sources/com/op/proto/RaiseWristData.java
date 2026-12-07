package com.op.proto;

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
import java.util.List;

/* loaded from: classes7.dex */
public final class RaiseWristData {

    /* renamed from: com.op.proto.RaiseWristData$1, reason: invalid class name */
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

    public static final class auto_light_screen_enable_t extends GeneratedMessageLite<auto_light_screen_enable_t, Builder> implements auto_light_screen_enable_tOrBuilder {
        private static final auto_light_screen_enable_t DEFAULT_INSTANCE;
        private static volatile Parser<auto_light_screen_enable_t> PARSER = null;
        public static final int SW_FIELD_NUMBER = 1;
        public static final int TIME_SETS_FIELD_NUMBER = 2;
        private int sw_;
        private Internal.ProtobufList<time_range_t> timeSets_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<auto_light_screen_enable_t, Builder> implements auto_light_screen_enable_tOrBuilder {
            public Builder addAllTimeSets(Iterable<? extends time_range_t> iterable) {
                copyOnWrite();
                ((auto_light_screen_enable_t) this.instance).addAllTimeSets(iterable);
                return this;
            }

            public Builder addTimeSets(time_range_t time_range_tVar) {
                copyOnWrite();
                ((auto_light_screen_enable_t) this.instance).addTimeSets(time_range_tVar);
                return this;
            }

            public Builder clearSw() {
                copyOnWrite();
                ((auto_light_screen_enable_t) this.instance).clearSw();
                return this;
            }

            public Builder clearTimeSets() {
                copyOnWrite();
                ((auto_light_screen_enable_t) this.instance).clearTimeSets();
                return this;
            }

            @Override // com.op.proto.RaiseWristData.auto_light_screen_enable_tOrBuilder
            public int getSw() {
                return ((auto_light_screen_enable_t) this.instance).getSw();
            }

            @Override // com.op.proto.RaiseWristData.auto_light_screen_enable_tOrBuilder
            public time_range_t getTimeSets(int i) {
                return ((auto_light_screen_enable_t) this.instance).getTimeSets(i);
            }

            @Override // com.op.proto.RaiseWristData.auto_light_screen_enable_tOrBuilder
            public int getTimeSetsCount() {
                return ((auto_light_screen_enable_t) this.instance).getTimeSetsCount();
            }

            @Override // com.op.proto.RaiseWristData.auto_light_screen_enable_tOrBuilder
            public List<time_range_t> getTimeSetsList() {
                return Collections.unmodifiableList(((auto_light_screen_enable_t) this.instance).getTimeSetsList());
            }

            public Builder removeTimeSets(int i) {
                copyOnWrite();
                ((auto_light_screen_enable_t) this.instance).removeTimeSets(i);
                return this;
            }

            public Builder setSw(int i) {
                copyOnWrite();
                ((auto_light_screen_enable_t) this.instance).setSw(i);
                return this;
            }

            public Builder setTimeSets(int i, time_range_t time_range_tVar) {
                copyOnWrite();
                ((auto_light_screen_enable_t) this.instance).setTimeSets(i, time_range_tVar);
                return this;
            }

            private Builder() {
                super(auto_light_screen_enable_t.DEFAULT_INSTANCE);
            }

            public Builder addTimeSets(int i, time_range_t time_range_tVar) {
                copyOnWrite();
                ((auto_light_screen_enable_t) this.instance).addTimeSets(i, time_range_tVar);
                return this;
            }

            public Builder setTimeSets(int i, time_range_t.Builder builder) {
                copyOnWrite();
                ((auto_light_screen_enable_t) this.instance).setTimeSets(i, builder.build());
                return this;
            }

            public Builder addTimeSets(time_range_t.Builder builder) {
                copyOnWrite();
                ((auto_light_screen_enable_t) this.instance).addTimeSets(builder.build());
                return this;
            }

            public Builder addTimeSets(int i, time_range_t.Builder builder) {
                copyOnWrite();
                ((auto_light_screen_enable_t) this.instance).addTimeSets(i, builder.build());
                return this;
            }
        }

        static {
            auto_light_screen_enable_t auto_light_screen_enable_tVar = new auto_light_screen_enable_t();
            DEFAULT_INSTANCE = auto_light_screen_enable_tVar;
            GeneratedMessageLite.registerDefaultInstance(auto_light_screen_enable_t.class, auto_light_screen_enable_tVar);
        }

        private auto_light_screen_enable_t() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllTimeSets(Iterable<? extends time_range_t> iterable) {
            ensureTimeSetsIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.timeSets_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addTimeSets(time_range_t time_range_tVar) {
            time_range_tVar.getClass();
            ensureTimeSetsIsMutable();
            this.timeSets_.add(time_range_tVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSw() {
            this.sw_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTimeSets() {
            this.timeSets_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureTimeSetsIsMutable() {
            Internal.ProtobufList<time_range_t> protobufList = this.timeSets_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.timeSets_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static auto_light_screen_enable_t getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static auto_light_screen_enable_t parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (auto_light_screen_enable_t) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static auto_light_screen_enable_t parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (auto_light_screen_enable_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<auto_light_screen_enable_t> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeTimeSets(int i) {
            ensureTimeSetsIsMutable();
            this.timeSets_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSw(int i) {
            this.sw_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTimeSets(int i, time_range_t time_range_tVar) {
            time_range_tVar.getClass();
            ensureTimeSetsIsMutable();
            this.timeSets_.set(i, time_range_tVar);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new auto_light_screen_enable_t();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"sw_", "timeSets_", time_range_t.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<auto_light_screen_enable_t> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (auto_light_screen_enable_t.class) {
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

        @Override // com.op.proto.RaiseWristData.auto_light_screen_enable_tOrBuilder
        public int getSw() {
            return this.sw_;
        }

        @Override // com.op.proto.RaiseWristData.auto_light_screen_enable_tOrBuilder
        public time_range_t getTimeSets(int i) {
            return this.timeSets_.get(i);
        }

        @Override // com.op.proto.RaiseWristData.auto_light_screen_enable_tOrBuilder
        public int getTimeSetsCount() {
            return this.timeSets_.size();
        }

        @Override // com.op.proto.RaiseWristData.auto_light_screen_enable_tOrBuilder
        public List<time_range_t> getTimeSetsList() {
            return this.timeSets_;
        }

        public time_range_tOrBuilder getTimeSetsOrBuilder(int i) {
            return this.timeSets_.get(i);
        }

        public List<? extends time_range_tOrBuilder> getTimeSetsOrBuilderList() {
            return this.timeSets_;
        }

        public static Builder newBuilder(auto_light_screen_enable_t auto_light_screen_enable_tVar) {
            return DEFAULT_INSTANCE.createBuilder(auto_light_screen_enable_tVar);
        }

        public static auto_light_screen_enable_t parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (auto_light_screen_enable_t) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static auto_light_screen_enable_t parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (auto_light_screen_enable_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static auto_light_screen_enable_t parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (auto_light_screen_enable_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addTimeSets(int i, time_range_t time_range_tVar) {
            time_range_tVar.getClass();
            ensureTimeSetsIsMutable();
            this.timeSets_.add(i, time_range_tVar);
        }

        public static auto_light_screen_enable_t parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (auto_light_screen_enable_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static auto_light_screen_enable_t parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (auto_light_screen_enable_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static auto_light_screen_enable_t parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (auto_light_screen_enable_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static auto_light_screen_enable_t parseFrom(InputStream inputStream) throws IOException {
            return (auto_light_screen_enable_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static auto_light_screen_enable_t parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (auto_light_screen_enable_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static auto_light_screen_enable_t parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (auto_light_screen_enable_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static auto_light_screen_enable_t parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (auto_light_screen_enable_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface auto_light_screen_enable_tOrBuilder extends MessageLiteOrBuilder {
        int getSw();

        time_range_t getTimeSets(int i);

        int getTimeSetsCount();

        List<time_range_t> getTimeSetsList();
    }

    public static final class time_range_t extends GeneratedMessageLite<time_range_t, Builder> implements time_range_tOrBuilder {
        private static final time_range_t DEFAULT_INSTANCE;
        public static final int ENDTIME_FIELD_NUMBER = 2;
        private static volatile Parser<time_range_t> PARSER = null;
        public static final int STARTTIME_FIELD_NUMBER = 1;
        private int endTime_;
        private int startTime_;

        public static final class Builder extends GeneratedMessageLite.Builder<time_range_t, Builder> implements time_range_tOrBuilder {
            public Builder clearEndTime() {
                copyOnWrite();
                ((time_range_t) this.instance).clearEndTime();
                return this;
            }

            public Builder clearStartTime() {
                copyOnWrite();
                ((time_range_t) this.instance).clearStartTime();
                return this;
            }

            @Override // com.op.proto.RaiseWristData.time_range_tOrBuilder
            public int getEndTime() {
                return ((time_range_t) this.instance).getEndTime();
            }

            @Override // com.op.proto.RaiseWristData.time_range_tOrBuilder
            public int getStartTime() {
                return ((time_range_t) this.instance).getStartTime();
            }

            public Builder setEndTime(int i) {
                copyOnWrite();
                ((time_range_t) this.instance).setEndTime(i);
                return this;
            }

            public Builder setStartTime(int i) {
                copyOnWrite();
                ((time_range_t) this.instance).setStartTime(i);
                return this;
            }

            private Builder() {
                super(time_range_t.DEFAULT_INSTANCE);
            }
        }

        static {
            time_range_t time_range_tVar = new time_range_t();
            DEFAULT_INSTANCE = time_range_tVar;
            GeneratedMessageLite.registerDefaultInstance(time_range_t.class, time_range_tVar);
        }

        private time_range_t() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEndTime() {
            this.endTime_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStartTime() {
            this.startTime_ = 0;
        }

        public static time_range_t getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static time_range_t parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (time_range_t) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static time_range_t parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (time_range_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<time_range_t> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEndTime(int i) {
            this.endTime_ = i;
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
                    return new time_range_t();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"startTime_", "endTime_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<time_range_t> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (time_range_t.class) {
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

        @Override // com.op.proto.RaiseWristData.time_range_tOrBuilder
        public int getEndTime() {
            return this.endTime_;
        }

        @Override // com.op.proto.RaiseWristData.time_range_tOrBuilder
        public int getStartTime() {
            return this.startTime_;
        }

        public static Builder newBuilder(time_range_t time_range_tVar) {
            return DEFAULT_INSTANCE.createBuilder(time_range_tVar);
        }

        public static time_range_t parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (time_range_t) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static time_range_t parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (time_range_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static time_range_t parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (time_range_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static time_range_t parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (time_range_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static time_range_t parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (time_range_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static time_range_t parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (time_range_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static time_range_t parseFrom(InputStream inputStream) throws IOException {
            return (time_range_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static time_range_t parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (time_range_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static time_range_t parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (time_range_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static time_range_t parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (time_range_t) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface time_range_tOrBuilder extends MessageLiteOrBuilder {
        int getEndTime();

        int getStartTime();
    }

    private RaiseWristData() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
