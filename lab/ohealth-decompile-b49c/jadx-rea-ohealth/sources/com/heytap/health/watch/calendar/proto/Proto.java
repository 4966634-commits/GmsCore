package com.heytap.health.watch.calendar.proto;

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

/* loaded from: classes2.dex */
public final class Proto {

    /* renamed from: com.heytap.health.watch.calendar.proto.Proto$1, reason: invalid class name */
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

    public static final class AckMessage extends GeneratedMessageLite<AckMessage, Builder> implements AckMessageOrBuilder {
        public static final int ASK_COMMAND_FIELD_NUMBER = 1;
        private static final AckMessage DEFAULT_INSTANCE;
        private static volatile Parser<AckMessage> PARSER = null;
        public static final int REQUEST_TIME_FIELD_NUMBER = 2;
        public static final int RSP_STATUS_FIELD_NUMBER = 3;
        private int askCommand_;
        private long requestTime_;
        private int rspStatus_;

        public static final class Builder extends GeneratedMessageLite.Builder<AckMessage, Builder> implements AckMessageOrBuilder {
            public Builder clearAskCommand() {
                copyOnWrite();
                ((AckMessage) this.instance).clearAskCommand();
                return this;
            }

            public Builder clearRequestTime() {
                copyOnWrite();
                ((AckMessage) this.instance).clearRequestTime();
                return this;
            }

            public Builder clearRspStatus() {
                copyOnWrite();
                ((AckMessage) this.instance).clearRspStatus();
                return this;
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.AckMessageOrBuilder
            public int getAskCommand() {
                return ((AckMessage) this.instance).getAskCommand();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.AckMessageOrBuilder
            public long getRequestTime() {
                return ((AckMessage) this.instance).getRequestTime();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.AckMessageOrBuilder
            public int getRspStatus() {
                return ((AckMessage) this.instance).getRspStatus();
            }

            public Builder setAskCommand(int i) {
                copyOnWrite();
                ((AckMessage) this.instance).setAskCommand(i);
                return this;
            }

            public Builder setRequestTime(long j) {
                copyOnWrite();
                ((AckMessage) this.instance).setRequestTime(j);
                return this;
            }

            public Builder setRspStatus(int i) {
                copyOnWrite();
                ((AckMessage) this.instance).setRspStatus(i);
                return this;
            }

            private Builder() {
                super(AckMessage.DEFAULT_INSTANCE);
            }
        }

        static {
            AckMessage ackMessage = new AckMessage();
            DEFAULT_INSTANCE = ackMessage;
            GeneratedMessageLite.registerDefaultInstance(AckMessage.class, ackMessage);
        }

        private AckMessage() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAskCommand() {
            this.askCommand_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequestTime() {
            this.requestTime_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRspStatus() {
            this.rspStatus_ = 0;
        }

        public static AckMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static AckMessage parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AckMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AckMessage parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (AckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<AckMessage> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAskCommand(int i) {
            this.askCommand_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequestTime(long j) {
            this.requestTime_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRspStatus(int i) {
            this.rspStatus_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new AckMessage();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0002\u0003\u0004", new Object[]{"askCommand_", "requestTime_", "rspStatus_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AckMessage> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (AckMessage.class) {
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

        @Override // com.heytap.health.watch.calendar.proto.Proto.AckMessageOrBuilder
        public int getAskCommand() {
            return this.askCommand_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.AckMessageOrBuilder
        public long getRequestTime() {
            return this.requestTime_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.AckMessageOrBuilder
        public int getRspStatus() {
            return this.rspStatus_;
        }

        public static Builder newBuilder(AckMessage ackMessage) {
            return DEFAULT_INSTANCE.createBuilder(ackMessage);
        }

        public static AckMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AckMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AckMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static AckMessage parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (AckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static AckMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static AckMessage parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (AckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static AckMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static AckMessage parseFrom(InputStream inputStream) throws IOException {
            return (AckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AckMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AckMessage parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static AckMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface AckMessageOrBuilder extends MessageLiteOrBuilder {
        int getAskCommand();

        long getRequestTime();

        int getRspStatus();
    }

    public static final class CalendarInfo extends GeneratedMessageLite<CalendarInfo, Builder> implements CalendarInfoOrBuilder {
        public static final int CALENDAR_BEAN_FIELD_NUMBER = 3;
        public static final int COMMAND_FLAG_FIELD_NUMBER = 4;
        public static final int COMMAND_ID_FIELD_NUMBER = 2;
        private static final CalendarInfo DEFAULT_INSTANCE;
        private static volatile Parser<CalendarInfo> PARSER = null;
        public static final int REQUEST_TIME_FIELD_NUMBER = 1;
        public static final int SYNC_FLAG_FIELD_NUMBER = 5;
        private Internal.ProtobufList<CalendarProtoBean> calendarBean_ = GeneratedMessageLite.emptyProtobufList();
        private String commandFlag_ = "";
        private int commandId_;
        private long requestTime_;
        private int syncFlag_;

        public static final class Builder extends GeneratedMessageLite.Builder<CalendarInfo, Builder> implements CalendarInfoOrBuilder {
            public Builder addAllCalendarBean(Iterable<? extends CalendarProtoBean> iterable) {
                copyOnWrite();
                ((CalendarInfo) this.instance).addAllCalendarBean(iterable);
                return this;
            }

            public Builder addCalendarBean(CalendarProtoBean calendarProtoBean) {
                copyOnWrite();
                ((CalendarInfo) this.instance).addCalendarBean(calendarProtoBean);
                return this;
            }

            public Builder clearCalendarBean() {
                copyOnWrite();
                ((CalendarInfo) this.instance).clearCalendarBean();
                return this;
            }

            public Builder clearCommandFlag() {
                copyOnWrite();
                ((CalendarInfo) this.instance).clearCommandFlag();
                return this;
            }

            public Builder clearCommandId() {
                copyOnWrite();
                ((CalendarInfo) this.instance).clearCommandId();
                return this;
            }

            public Builder clearRequestTime() {
                copyOnWrite();
                ((CalendarInfo) this.instance).clearRequestTime();
                return this;
            }

            public Builder clearSyncFlag() {
                copyOnWrite();
                ((CalendarInfo) this.instance).clearSyncFlag();
                return this;
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarInfoOrBuilder
            public CalendarProtoBean getCalendarBean(int i) {
                return ((CalendarInfo) this.instance).getCalendarBean(i);
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarInfoOrBuilder
            public int getCalendarBeanCount() {
                return ((CalendarInfo) this.instance).getCalendarBeanCount();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarInfoOrBuilder
            public List<CalendarProtoBean> getCalendarBeanList() {
                return Collections.unmodifiableList(((CalendarInfo) this.instance).getCalendarBeanList());
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarInfoOrBuilder
            public String getCommandFlag() {
                return ((CalendarInfo) this.instance).getCommandFlag();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarInfoOrBuilder
            public ByteString getCommandFlagBytes() {
                return ((CalendarInfo) this.instance).getCommandFlagBytes();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarInfoOrBuilder
            public int getCommandId() {
                return ((CalendarInfo) this.instance).getCommandId();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarInfoOrBuilder
            public long getRequestTime() {
                return ((CalendarInfo) this.instance).getRequestTime();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarInfoOrBuilder
            public int getSyncFlag() {
                return ((CalendarInfo) this.instance).getSyncFlag();
            }

            public Builder removeCalendarBean(int i) {
                copyOnWrite();
                ((CalendarInfo) this.instance).removeCalendarBean(i);
                return this;
            }

            public Builder setCalendarBean(int i, CalendarProtoBean calendarProtoBean) {
                copyOnWrite();
                ((CalendarInfo) this.instance).setCalendarBean(i, calendarProtoBean);
                return this;
            }

            public Builder setCommandFlag(String str) {
                copyOnWrite();
                ((CalendarInfo) this.instance).setCommandFlag(str);
                return this;
            }

            public Builder setCommandFlagBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CalendarInfo) this.instance).setCommandFlagBytes(byteString);
                return this;
            }

            public Builder setCommandId(int i) {
                copyOnWrite();
                ((CalendarInfo) this.instance).setCommandId(i);
                return this;
            }

            public Builder setRequestTime(long j) {
                copyOnWrite();
                ((CalendarInfo) this.instance).setRequestTime(j);
                return this;
            }

            public Builder setSyncFlag(int i) {
                copyOnWrite();
                ((CalendarInfo) this.instance).setSyncFlag(i);
                return this;
            }

            private Builder() {
                super(CalendarInfo.DEFAULT_INSTANCE);
            }

            public Builder addCalendarBean(int i, CalendarProtoBean calendarProtoBean) {
                copyOnWrite();
                ((CalendarInfo) this.instance).addCalendarBean(i, calendarProtoBean);
                return this;
            }

            public Builder setCalendarBean(int i, CalendarProtoBean.Builder builder) {
                copyOnWrite();
                ((CalendarInfo) this.instance).setCalendarBean(i, builder.build());
                return this;
            }

            public Builder addCalendarBean(CalendarProtoBean.Builder builder) {
                copyOnWrite();
                ((CalendarInfo) this.instance).addCalendarBean(builder.build());
                return this;
            }

            public Builder addCalendarBean(int i, CalendarProtoBean.Builder builder) {
                copyOnWrite();
                ((CalendarInfo) this.instance).addCalendarBean(i, builder.build());
                return this;
            }
        }

        static {
            CalendarInfo calendarInfo = new CalendarInfo();
            DEFAULT_INSTANCE = calendarInfo;
            GeneratedMessageLite.registerDefaultInstance(CalendarInfo.class, calendarInfo);
        }

        private CalendarInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllCalendarBean(Iterable<? extends CalendarProtoBean> iterable) {
            ensureCalendarBeanIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.calendarBean_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addCalendarBean(CalendarProtoBean calendarProtoBean) {
            calendarProtoBean.getClass();
            ensureCalendarBeanIsMutable();
            this.calendarBean_.add(calendarProtoBean);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCalendarBean() {
            this.calendarBean_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCommandFlag() {
            this.commandFlag_ = getDefaultInstance().getCommandFlag();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCommandId() {
            this.commandId_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequestTime() {
            this.requestTime_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSyncFlag() {
            this.syncFlag_ = 0;
        }

        private void ensureCalendarBeanIsMutable() {
            Internal.ProtobufList<CalendarProtoBean> protobufList = this.calendarBean_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.calendarBean_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static CalendarInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static CalendarInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CalendarInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CalendarInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CalendarInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<CalendarInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeCalendarBean(int i) {
            ensureCalendarBeanIsMutable();
            this.calendarBean_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCalendarBean(int i, CalendarProtoBean calendarProtoBean) {
            calendarProtoBean.getClass();
            ensureCalendarBeanIsMutable();
            this.calendarBean_.set(i, calendarProtoBean);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCommandFlag(String str) {
            str.getClass();
            this.commandFlag_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCommandFlagBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.commandFlag_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCommandId(int i) {
            this.commandId_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequestTime(long j) {
            this.requestTime_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSyncFlag(int i) {
            this.syncFlag_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new CalendarInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u0002\u0002\u0004\u0003\u001b\u0004Ȉ\u0005\u0004", new Object[]{"requestTime_", "commandId_", "calendarBean_", CalendarProtoBean.class, "commandFlag_", "syncFlag_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CalendarInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (CalendarInfo.class) {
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

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarInfoOrBuilder
        public CalendarProtoBean getCalendarBean(int i) {
            return this.calendarBean_.get(i);
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarInfoOrBuilder
        public int getCalendarBeanCount() {
            return this.calendarBean_.size();
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarInfoOrBuilder
        public List<CalendarProtoBean> getCalendarBeanList() {
            return this.calendarBean_;
        }

        public CalendarProtoBeanOrBuilder getCalendarBeanOrBuilder(int i) {
            return this.calendarBean_.get(i);
        }

        public List<? extends CalendarProtoBeanOrBuilder> getCalendarBeanOrBuilderList() {
            return this.calendarBean_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarInfoOrBuilder
        public String getCommandFlag() {
            return this.commandFlag_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarInfoOrBuilder
        public ByteString getCommandFlagBytes() {
            return ByteString.copyFromUtf8(this.commandFlag_);
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarInfoOrBuilder
        public int getCommandId() {
            return this.commandId_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarInfoOrBuilder
        public long getRequestTime() {
            return this.requestTime_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarInfoOrBuilder
        public int getSyncFlag() {
            return this.syncFlag_;
        }

        public static Builder newBuilder(CalendarInfo calendarInfo) {
            return DEFAULT_INSTANCE.createBuilder(calendarInfo);
        }

        public static CalendarInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CalendarInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CalendarInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CalendarInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static CalendarInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CalendarInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addCalendarBean(int i, CalendarProtoBean calendarProtoBean) {
            calendarProtoBean.getClass();
            ensureCalendarBeanIsMutable();
            this.calendarBean_.add(i, calendarProtoBean);
        }

        public static CalendarInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CalendarInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static CalendarInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CalendarInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CalendarInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CalendarInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static CalendarInfo parseFrom(InputStream inputStream) throws IOException {
            return (CalendarInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CalendarInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CalendarInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CalendarInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CalendarInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static CalendarInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CalendarInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface CalendarInfoOrBuilder extends MessageLiteOrBuilder {
        CalendarProtoBean getCalendarBean(int i);

        int getCalendarBeanCount();

        List<CalendarProtoBean> getCalendarBeanList();

        String getCommandFlag();

        ByteString getCommandFlagBytes();

        int getCommandId();

        long getRequestTime();

        int getSyncFlag();
    }

    public enum CalendarOperateType implements Internal.EnumLite {
        none(0),
        insert(1),
        modify(2),
        delete(3),
        query(4),
        UNRECOGNIZED(-1);

        public static final int delete_VALUE = 3;
        public static final int insert_VALUE = 1;
        private static final Internal.EnumLiteMap<CalendarOperateType> internalValueMap = new Internal.EnumLiteMap<CalendarOperateType>() { // from class: com.heytap.health.watch.calendar.proto.Proto.CalendarOperateType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public CalendarOperateType findValueByNumber(int i) {
                return CalendarOperateType.forNumber(i);
            }
        };
        public static final int modify_VALUE = 2;
        public static final int none_VALUE = 0;
        public static final int query_VALUE = 4;
        private final int value;

        public static final class CalendarOperateTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new CalendarOperateTypeVerifier();

            private CalendarOperateTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return CalendarOperateType.forNumber(i) != null;
            }
        }

        CalendarOperateType(int i) {
            this.value = i;
        }

        public static CalendarOperateType forNumber(int i) {
            if (i == 0) {
                return none;
            }
            if (i == 1) {
                return insert;
            }
            if (i == 2) {
                return modify;
            }
            if (i == 3) {
                return delete;
            }
            if (i != 4) {
                return null;
            }
            return query;
        }

        public static Internal.EnumLiteMap<CalendarOperateType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return CalendarOperateTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static CalendarOperateType valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class CalendarProtoBean extends GeneratedMessageLite<CalendarProtoBean, Builder> implements CalendarProtoBeanOrBuilder {
        public static final int ALL_DAY_FIELD_NUMBER = 8;
        public static final int CALENDAR_COLOR_FIELD_NUMBER = 31;
        public static final int CALENDAR_ID_FIELD_NUMBER = 14;
        public static final int CALENDAR_NAME_FIELD_NUMBER = 30;
        public static final int DATA_TYPE_FIELD_NUMBER = 15;
        private static final CalendarProtoBean DEFAULT_INSTANCE;
        public static final int DESCRIPTION_FIELD_NUMBER = 4;
        public static final int DURATION_FIELD_NUMBER = 13;
        public static final int END_TIME_FIELD_NUMBER = 6;
        public static final int EVENTSTATUS_FIELD_NUMBER = 27;
        public static final int EVENT_ID_FIELD_NUMBER = 1;
        public static final int EVENT_UPDATE_TIME_FIELD_NUMBER = 32;
        public static final int EXDATE_FIELD_NUMBER = 23;
        public static final int EXRULE_FIELD_NUMBER = 22;
        public static final int HAS_ALARM_FIELD_NUMBER = 9;
        public static final int LOCATION_FIELD_NUMBER = 3;
        public static final int MINUTE_FIELD_NUMBER = 11;
        public static final int OPERATE_TYPE_FIELD_NUMBER = 18;
        public static final int ORIGINALALLDAY_FIELD_NUMBER = 26;
        public static final int ORIGINALID_FIELD_NUMBER = 24;
        public static final int ORIGINALINSTANCETIME_FIELD_NUMBER = 25;
        public static final int OTHER_FIELD_NUMBER = 17;
        private static volatile Parser<CalendarProtoBean> PARSER = null;
        public static final int PHONE_EVENT_ID_FIELD_NUMBER = 28;
        public static final int RDATE_FIELD_NUMBER = 21;
        public static final int REMINDERTIME_FIELD_NUMBER = 20;
        public static final int REMINDER_FIELD_NUMBER = 19;
        public static final int REMINDER_METHOD_FIELD_NUMBER = 10;
        public static final int REPEAT_TYPE_FIELD_NUMBER = 12;
        public static final int START_TIME_FIELD_NUMBER = 5;
        public static final int STATE_FIELD_NUMBER = 16;
        public static final int TIME_ZONE_FIELD_NUMBER = 7;
        public static final int TITLE_FIELD_NUMBER = 2;
        public static final int WATCH_EVENT_ID_FIELD_NUMBER = 29;
        private int allDay_;
        private int calendarColor_;
        private int calendarId_;
        private int dataType_;
        private long endTime_;
        private int eventId_;
        private int eventStatus_;
        private long eventUpdateTime_;
        private int hasAlarm_;
        private int minute_;
        private int operateType_;
        private int other_;
        private int reminderMethod_;
        private int reminder_;
        private long startTime_;
        private int state_;
        private int watchEventId_;
        private int reminderTimeMemoizedSerializedSize = -1;
        private String title_ = "";
        private String location_ = "";
        private String description_ = "";
        private String timeZone_ = "";
        private String repeatType_ = "";
        private String duration_ = "";
        private Internal.IntList reminderTime_ = GeneratedMessageLite.emptyIntList();
        private String rDate_ = "";
        private String exRule_ = "";
        private String exDate_ = "";
        private String originalId_ = "";
        private String originalInstanceTime_ = "";
        private String originalAllDay_ = "";
        private String phoneEventId_ = "";
        private String calendarName_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<CalendarProtoBean, Builder> implements CalendarProtoBeanOrBuilder {
            public Builder addAllReminderTime(Iterable<? extends Integer> iterable) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).addAllReminderTime(iterable);
                return this;
            }

            public Builder addReminderTime(int i) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).addReminderTime(i);
                return this;
            }

            public Builder clearAllDay() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearAllDay();
                return this;
            }

            public Builder clearCalendarColor() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearCalendarColor();
                return this;
            }

            public Builder clearCalendarId() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearCalendarId();
                return this;
            }

            public Builder clearCalendarName() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearCalendarName();
                return this;
            }

            public Builder clearDataType() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearDataType();
                return this;
            }

            public Builder clearDescription() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearDescription();
                return this;
            }

            public Builder clearDuration() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearDuration();
                return this;
            }

            public Builder clearEndTime() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearEndTime();
                return this;
            }

            public Builder clearEventId() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearEventId();
                return this;
            }

            public Builder clearEventStatus() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearEventStatus();
                return this;
            }

            public Builder clearEventUpdateTime() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearEventUpdateTime();
                return this;
            }

            public Builder clearExDate() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearExDate();
                return this;
            }

            public Builder clearExRule() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearExRule();
                return this;
            }

            public Builder clearHasAlarm() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearHasAlarm();
                return this;
            }

            public Builder clearLocation() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearLocation();
                return this;
            }

            public Builder clearMinute() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearMinute();
                return this;
            }

            public Builder clearOperateType() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearOperateType();
                return this;
            }

            public Builder clearOriginalAllDay() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearOriginalAllDay();
                return this;
            }

            public Builder clearOriginalId() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearOriginalId();
                return this;
            }

            public Builder clearOriginalInstanceTime() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearOriginalInstanceTime();
                return this;
            }

            public Builder clearOther() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearOther();
                return this;
            }

            public Builder clearPhoneEventId() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearPhoneEventId();
                return this;
            }

            public Builder clearRDate() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearRDate();
                return this;
            }

            public Builder clearReminder() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearReminder();
                return this;
            }

            public Builder clearReminderMethod() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearReminderMethod();
                return this;
            }

            public Builder clearReminderTime() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearReminderTime();
                return this;
            }

            public Builder clearRepeatType() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearRepeatType();
                return this;
            }

            public Builder clearStartTime() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearStartTime();
                return this;
            }

            public Builder clearState() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearState();
                return this;
            }

            public Builder clearTimeZone() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearTimeZone();
                return this;
            }

            public Builder clearTitle() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearTitle();
                return this;
            }

            public Builder clearWatchEventId() {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).clearWatchEventId();
                return this;
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public int getAllDay() {
                return ((CalendarProtoBean) this.instance).getAllDay();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public int getCalendarColor() {
                return ((CalendarProtoBean) this.instance).getCalendarColor();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public int getCalendarId() {
                return ((CalendarProtoBean) this.instance).getCalendarId();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public String getCalendarName() {
                return ((CalendarProtoBean) this.instance).getCalendarName();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public ByteString getCalendarNameBytes() {
                return ((CalendarProtoBean) this.instance).getCalendarNameBytes();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public int getDataType() {
                return ((CalendarProtoBean) this.instance).getDataType();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public String getDescription() {
                return ((CalendarProtoBean) this.instance).getDescription();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public ByteString getDescriptionBytes() {
                return ((CalendarProtoBean) this.instance).getDescriptionBytes();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public String getDuration() {
                return ((CalendarProtoBean) this.instance).getDuration();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public ByteString getDurationBytes() {
                return ((CalendarProtoBean) this.instance).getDurationBytes();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public long getEndTime() {
                return ((CalendarProtoBean) this.instance).getEndTime();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public int getEventId() {
                return ((CalendarProtoBean) this.instance).getEventId();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public int getEventStatus() {
                return ((CalendarProtoBean) this.instance).getEventStatus();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public long getEventUpdateTime() {
                return ((CalendarProtoBean) this.instance).getEventUpdateTime();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public String getExDate() {
                return ((CalendarProtoBean) this.instance).getExDate();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public ByteString getExDateBytes() {
                return ((CalendarProtoBean) this.instance).getExDateBytes();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public String getExRule() {
                return ((CalendarProtoBean) this.instance).getExRule();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public ByteString getExRuleBytes() {
                return ((CalendarProtoBean) this.instance).getExRuleBytes();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public int getHasAlarm() {
                return ((CalendarProtoBean) this.instance).getHasAlarm();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public String getLocation() {
                return ((CalendarProtoBean) this.instance).getLocation();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public ByteString getLocationBytes() {
                return ((CalendarProtoBean) this.instance).getLocationBytes();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public int getMinute() {
                return ((CalendarProtoBean) this.instance).getMinute();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public int getOperateType() {
                return ((CalendarProtoBean) this.instance).getOperateType();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public String getOriginalAllDay() {
                return ((CalendarProtoBean) this.instance).getOriginalAllDay();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public ByteString getOriginalAllDayBytes() {
                return ((CalendarProtoBean) this.instance).getOriginalAllDayBytes();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public String getOriginalId() {
                return ((CalendarProtoBean) this.instance).getOriginalId();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public ByteString getOriginalIdBytes() {
                return ((CalendarProtoBean) this.instance).getOriginalIdBytes();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public String getOriginalInstanceTime() {
                return ((CalendarProtoBean) this.instance).getOriginalInstanceTime();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public ByteString getOriginalInstanceTimeBytes() {
                return ((CalendarProtoBean) this.instance).getOriginalInstanceTimeBytes();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public int getOther() {
                return ((CalendarProtoBean) this.instance).getOther();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public String getPhoneEventId() {
                return ((CalendarProtoBean) this.instance).getPhoneEventId();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public ByteString getPhoneEventIdBytes() {
                return ((CalendarProtoBean) this.instance).getPhoneEventIdBytes();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public String getRDate() {
                return ((CalendarProtoBean) this.instance).getRDate();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public ByteString getRDateBytes() {
                return ((CalendarProtoBean) this.instance).getRDateBytes();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public int getReminder() {
                return ((CalendarProtoBean) this.instance).getReminder();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public int getReminderMethod() {
                return ((CalendarProtoBean) this.instance).getReminderMethod();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public int getReminderTime(int i) {
                return ((CalendarProtoBean) this.instance).getReminderTime(i);
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public int getReminderTimeCount() {
                return ((CalendarProtoBean) this.instance).getReminderTimeCount();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public List<Integer> getReminderTimeList() {
                return Collections.unmodifiableList(((CalendarProtoBean) this.instance).getReminderTimeList());
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public String getRepeatType() {
                return ((CalendarProtoBean) this.instance).getRepeatType();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public ByteString getRepeatTypeBytes() {
                return ((CalendarProtoBean) this.instance).getRepeatTypeBytes();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public long getStartTime() {
                return ((CalendarProtoBean) this.instance).getStartTime();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public int getState() {
                return ((CalendarProtoBean) this.instance).getState();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public String getTimeZone() {
                return ((CalendarProtoBean) this.instance).getTimeZone();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public ByteString getTimeZoneBytes() {
                return ((CalendarProtoBean) this.instance).getTimeZoneBytes();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public String getTitle() {
                return ((CalendarProtoBean) this.instance).getTitle();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public ByteString getTitleBytes() {
                return ((CalendarProtoBean) this.instance).getTitleBytes();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
            public int getWatchEventId() {
                return ((CalendarProtoBean) this.instance).getWatchEventId();
            }

            public Builder setAllDay(int i) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setAllDay(i);
                return this;
            }

            public Builder setCalendarColor(int i) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setCalendarColor(i);
                return this;
            }

            public Builder setCalendarId(int i) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setCalendarId(i);
                return this;
            }

            public Builder setCalendarName(String str) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setCalendarName(str);
                return this;
            }

            public Builder setCalendarNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setCalendarNameBytes(byteString);
                return this;
            }

            public Builder setDataType(int i) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setDataType(i);
                return this;
            }

            public Builder setDescription(String str) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setDescription(str);
                return this;
            }

            public Builder setDescriptionBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setDescriptionBytes(byteString);
                return this;
            }

            public Builder setDuration(String str) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setDuration(str);
                return this;
            }

            public Builder setDurationBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setDurationBytes(byteString);
                return this;
            }

            public Builder setEndTime(long j) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setEndTime(j);
                return this;
            }

            public Builder setEventId(int i) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setEventId(i);
                return this;
            }

            public Builder setEventStatus(int i) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setEventStatus(i);
                return this;
            }

            public Builder setEventUpdateTime(long j) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setEventUpdateTime(j);
                return this;
            }

            public Builder setExDate(String str) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setExDate(str);
                return this;
            }

            public Builder setExDateBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setExDateBytes(byteString);
                return this;
            }

            public Builder setExRule(String str) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setExRule(str);
                return this;
            }

            public Builder setExRuleBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setExRuleBytes(byteString);
                return this;
            }

            public Builder setHasAlarm(int i) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setHasAlarm(i);
                return this;
            }

            public Builder setLocation(String str) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setLocation(str);
                return this;
            }

            public Builder setLocationBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setLocationBytes(byteString);
                return this;
            }

            public Builder setMinute(int i) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setMinute(i);
                return this;
            }

            public Builder setOperateType(int i) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setOperateType(i);
                return this;
            }

            public Builder setOriginalAllDay(String str) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setOriginalAllDay(str);
                return this;
            }

            public Builder setOriginalAllDayBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setOriginalAllDayBytes(byteString);
                return this;
            }

            public Builder setOriginalId(String str) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setOriginalId(str);
                return this;
            }

            public Builder setOriginalIdBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setOriginalIdBytes(byteString);
                return this;
            }

            public Builder setOriginalInstanceTime(String str) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setOriginalInstanceTime(str);
                return this;
            }

            public Builder setOriginalInstanceTimeBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setOriginalInstanceTimeBytes(byteString);
                return this;
            }

            public Builder setOther(int i) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setOther(i);
                return this;
            }

            public Builder setPhoneEventId(String str) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setPhoneEventId(str);
                return this;
            }

            public Builder setPhoneEventIdBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setPhoneEventIdBytes(byteString);
                return this;
            }

            public Builder setRDate(String str) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setRDate(str);
                return this;
            }

            public Builder setRDateBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setRDateBytes(byteString);
                return this;
            }

            public Builder setReminder(int i) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setReminder(i);
                return this;
            }

            public Builder setReminderMethod(int i) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setReminderMethod(i);
                return this;
            }

            public Builder setReminderTime(int i, int i2) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setReminderTime(i, i2);
                return this;
            }

            public Builder setRepeatType(String str) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setRepeatType(str);
                return this;
            }

            public Builder setRepeatTypeBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setRepeatTypeBytes(byteString);
                return this;
            }

            public Builder setStartTime(long j) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setStartTime(j);
                return this;
            }

            public Builder setState(int i) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setState(i);
                return this;
            }

            public Builder setTimeZone(String str) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setTimeZone(str);
                return this;
            }

            public Builder setTimeZoneBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setTimeZoneBytes(byteString);
                return this;
            }

            public Builder setTitle(String str) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setTitle(str);
                return this;
            }

            public Builder setTitleBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setTitleBytes(byteString);
                return this;
            }

            public Builder setWatchEventId(int i) {
                copyOnWrite();
                ((CalendarProtoBean) this.instance).setWatchEventId(i);
                return this;
            }

            private Builder() {
                super(CalendarProtoBean.DEFAULT_INSTANCE);
            }
        }

        static {
            CalendarProtoBean calendarProtoBean = new CalendarProtoBean();
            DEFAULT_INSTANCE = calendarProtoBean;
            GeneratedMessageLite.registerDefaultInstance(CalendarProtoBean.class, calendarProtoBean);
        }

        private CalendarProtoBean() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllReminderTime(Iterable<? extends Integer> iterable) {
            ensureReminderTimeIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.reminderTime_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addReminderTime(int i) {
            ensureReminderTimeIsMutable();
            this.reminderTime_.addInt(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAllDay() {
            this.allDay_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCalendarColor() {
            this.calendarColor_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCalendarId() {
            this.calendarId_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCalendarName() {
            this.calendarName_ = getDefaultInstance().getCalendarName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDataType() {
            this.dataType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDescription() {
            this.description_ = getDefaultInstance().getDescription();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDuration() {
            this.duration_ = getDefaultInstance().getDuration();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEndTime() {
            this.endTime_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEventId() {
            this.eventId_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEventStatus() {
            this.eventStatus_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEventUpdateTime() {
            this.eventUpdateTime_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExDate() {
            this.exDate_ = getDefaultInstance().getExDate();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExRule() {
            this.exRule_ = getDefaultInstance().getExRule();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHasAlarm() {
            this.hasAlarm_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLocation() {
            this.location_ = getDefaultInstance().getLocation();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMinute() {
            this.minute_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOperateType() {
            this.operateType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOriginalAllDay() {
            this.originalAllDay_ = getDefaultInstance().getOriginalAllDay();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOriginalId() {
            this.originalId_ = getDefaultInstance().getOriginalId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOriginalInstanceTime() {
            this.originalInstanceTime_ = getDefaultInstance().getOriginalInstanceTime();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOther() {
            this.other_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPhoneEventId() {
            this.phoneEventId_ = getDefaultInstance().getPhoneEventId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRDate() {
            this.rDate_ = getDefaultInstance().getRDate();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReminder() {
            this.reminder_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReminderMethod() {
            this.reminderMethod_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReminderTime() {
            this.reminderTime_ = GeneratedMessageLite.emptyIntList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRepeatType() {
            this.repeatType_ = getDefaultInstance().getRepeatType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStartTime() {
            this.startTime_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearState() {
            this.state_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTimeZone() {
            this.timeZone_ = getDefaultInstance().getTimeZone();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTitle() {
            this.title_ = getDefaultInstance().getTitle();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWatchEventId() {
            this.watchEventId_ = 0;
        }

        private void ensureReminderTimeIsMutable() {
            Internal.IntList intList = this.reminderTime_;
            if (intList.isModifiable()) {
                return;
            }
            this.reminderTime_ = GeneratedMessageLite.mutableCopy(intList);
        }

        public static CalendarProtoBean getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static CalendarProtoBean parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CalendarProtoBean) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CalendarProtoBean parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CalendarProtoBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<CalendarProtoBean> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAllDay(int i) {
            this.allDay_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCalendarColor(int i) {
            this.calendarColor_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCalendarId(int i) {
            this.calendarId_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCalendarName(String str) {
            str.getClass();
            this.calendarName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCalendarNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.calendarName_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDataType(int i) {
            this.dataType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDescription(String str) {
            str.getClass();
            this.description_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDescriptionBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.description_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDuration(String str) {
            str.getClass();
            this.duration_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDurationBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.duration_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEndTime(long j) {
            this.endTime_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventId(int i) {
            this.eventId_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventStatus(int i) {
            this.eventStatus_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventUpdateTime(long j) {
            this.eventUpdateTime_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExDate(String str) {
            str.getClass();
            this.exDate_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExDateBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.exDate_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExRule(String str) {
            str.getClass();
            this.exRule_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExRuleBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.exRule_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHasAlarm(int i) {
            this.hasAlarm_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLocation(String str) {
            str.getClass();
            this.location_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLocationBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.location_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMinute(int i) {
            this.minute_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOperateType(int i) {
            this.operateType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOriginalAllDay(String str) {
            str.getClass();
            this.originalAllDay_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOriginalAllDayBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.originalAllDay_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOriginalId(String str) {
            str.getClass();
            this.originalId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOriginalIdBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.originalId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOriginalInstanceTime(String str) {
            str.getClass();
            this.originalInstanceTime_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOriginalInstanceTimeBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.originalInstanceTime_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOther(int i) {
            this.other_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPhoneEventId(String str) {
            str.getClass();
            this.phoneEventId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPhoneEventIdBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.phoneEventId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRDate(String str) {
            str.getClass();
            this.rDate_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRDateBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.rDate_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReminder(int i) {
            this.reminder_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReminderMethod(int i) {
            this.reminderMethod_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReminderTime(int i, int i2) {
            ensureReminderTimeIsMutable();
            this.reminderTime_.setInt(i, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRepeatType(String str) {
            str.getClass();
            this.repeatType_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRepeatTypeBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.repeatType_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStartTime(long j) {
            this.startTime_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setState(int i) {
            this.state_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTimeZone(String str) {
            str.getClass();
            this.timeZone_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTimeZoneBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.timeZone_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTitle(String str) {
            str.getClass();
            this.title_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTitleBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.title_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWatchEventId(int i) {
            this.watchEventId_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new CalendarProtoBean();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000 \u0000\u0000\u0001  \u0000\u0001\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005\u0002\u0006\u0002\u0007Ȉ\b\u0004\t\u0004\n\u0004\u000b\u0004\fȈ\rȈ\u000e\u0004\u000f\u0004\u0010\u0004\u0011\u0004\u0012\u0004\u0013\u0004\u0014'\u0015Ȉ\u0016Ȉ\u0017Ȉ\u0018Ȉ\u0019Ȉ\u001aȈ\u001b\u0004\u001cȈ\u001d\u0004\u001eȈ\u001f\u0004 \u0002", new Object[]{"eventId_", "title_", "location_", "description_", "startTime_", "endTime_", "timeZone_", "allDay_", "hasAlarm_", "reminderMethod_", "minute_", "repeatType_", "duration_", "calendarId_", "dataType_", "state_", "other_", "operateType_", "reminder_", "reminderTime_", "rDate_", "exRule_", "exDate_", "originalId_", "originalInstanceTime_", "originalAllDay_", "eventStatus_", "phoneEventId_", "watchEventId_", "calendarName_", "calendarColor_", "eventUpdateTime_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CalendarProtoBean> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (CalendarProtoBean.class) {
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

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public int getAllDay() {
            return this.allDay_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public int getCalendarColor() {
            return this.calendarColor_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public int getCalendarId() {
            return this.calendarId_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public String getCalendarName() {
            return this.calendarName_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public ByteString getCalendarNameBytes() {
            return ByteString.copyFromUtf8(this.calendarName_);
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public int getDataType() {
            return this.dataType_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public String getDescription() {
            return this.description_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public ByteString getDescriptionBytes() {
            return ByteString.copyFromUtf8(this.description_);
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public String getDuration() {
            return this.duration_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public ByteString getDurationBytes() {
            return ByteString.copyFromUtf8(this.duration_);
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public long getEndTime() {
            return this.endTime_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public int getEventId() {
            return this.eventId_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public int getEventStatus() {
            return this.eventStatus_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public long getEventUpdateTime() {
            return this.eventUpdateTime_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public String getExDate() {
            return this.exDate_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public ByteString getExDateBytes() {
            return ByteString.copyFromUtf8(this.exDate_);
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public String getExRule() {
            return this.exRule_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public ByteString getExRuleBytes() {
            return ByteString.copyFromUtf8(this.exRule_);
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public int getHasAlarm() {
            return this.hasAlarm_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public String getLocation() {
            return this.location_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public ByteString getLocationBytes() {
            return ByteString.copyFromUtf8(this.location_);
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public int getMinute() {
            return this.minute_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public int getOperateType() {
            return this.operateType_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public String getOriginalAllDay() {
            return this.originalAllDay_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public ByteString getOriginalAllDayBytes() {
            return ByteString.copyFromUtf8(this.originalAllDay_);
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public String getOriginalId() {
            return this.originalId_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public ByteString getOriginalIdBytes() {
            return ByteString.copyFromUtf8(this.originalId_);
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public String getOriginalInstanceTime() {
            return this.originalInstanceTime_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public ByteString getOriginalInstanceTimeBytes() {
            return ByteString.copyFromUtf8(this.originalInstanceTime_);
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public int getOther() {
            return this.other_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public String getPhoneEventId() {
            return this.phoneEventId_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public ByteString getPhoneEventIdBytes() {
            return ByteString.copyFromUtf8(this.phoneEventId_);
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public String getRDate() {
            return this.rDate_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public ByteString getRDateBytes() {
            return ByteString.copyFromUtf8(this.rDate_);
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public int getReminder() {
            return this.reminder_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public int getReminderMethod() {
            return this.reminderMethod_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public int getReminderTime(int i) {
            return this.reminderTime_.getInt(i);
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public int getReminderTimeCount() {
            return this.reminderTime_.size();
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public List<Integer> getReminderTimeList() {
            return this.reminderTime_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public String getRepeatType() {
            return this.repeatType_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public ByteString getRepeatTypeBytes() {
            return ByteString.copyFromUtf8(this.repeatType_);
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public long getStartTime() {
            return this.startTime_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public int getState() {
            return this.state_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public String getTimeZone() {
            return this.timeZone_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public ByteString getTimeZoneBytes() {
            return ByteString.copyFromUtf8(this.timeZone_);
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public String getTitle() {
            return this.title_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public ByteString getTitleBytes() {
            return ByteString.copyFromUtf8(this.title_);
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CalendarProtoBeanOrBuilder
        public int getWatchEventId() {
            return this.watchEventId_;
        }

        public static Builder newBuilder(CalendarProtoBean calendarProtoBean) {
            return DEFAULT_INSTANCE.createBuilder(calendarProtoBean);
        }

        public static CalendarProtoBean parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CalendarProtoBean) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CalendarProtoBean parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CalendarProtoBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static CalendarProtoBean parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CalendarProtoBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static CalendarProtoBean parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CalendarProtoBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static CalendarProtoBean parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CalendarProtoBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CalendarProtoBean parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CalendarProtoBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static CalendarProtoBean parseFrom(InputStream inputStream) throws IOException {
            return (CalendarProtoBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CalendarProtoBean parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CalendarProtoBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CalendarProtoBean parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CalendarProtoBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static CalendarProtoBean parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CalendarProtoBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface CalendarProtoBeanOrBuilder extends MessageLiteOrBuilder {
        int getAllDay();

        int getCalendarColor();

        int getCalendarId();

        String getCalendarName();

        ByteString getCalendarNameBytes();

        int getDataType();

        String getDescription();

        ByteString getDescriptionBytes();

        String getDuration();

        ByteString getDurationBytes();

        long getEndTime();

        int getEventId();

        int getEventStatus();

        long getEventUpdateTime();

        String getExDate();

        ByteString getExDateBytes();

        String getExRule();

        ByteString getExRuleBytes();

        int getHasAlarm();

        String getLocation();

        ByteString getLocationBytes();

        int getMinute();

        int getOperateType();

        String getOriginalAllDay();

        ByteString getOriginalAllDayBytes();

        String getOriginalId();

        ByteString getOriginalIdBytes();

        String getOriginalInstanceTime();

        ByteString getOriginalInstanceTimeBytes();

        int getOther();

        String getPhoneEventId();

        ByteString getPhoneEventIdBytes();

        String getRDate();

        ByteString getRDateBytes();

        int getReminder();

        int getReminderMethod();

        int getReminderTime(int i);

        int getReminderTimeCount();

        List<Integer> getReminderTimeList();

        String getRepeatType();

        ByteString getRepeatTypeBytes();

        long getStartTime();

        int getState();

        String getTimeZone();

        ByteString getTimeZoneBytes();

        String getTitle();

        ByteString getTitleBytes();

        int getWatchEventId();
    }

    public enum CalendarStatusType implements Internal.EnumLite {
        status_none(0),
        status_success(1),
        status_fail(2),
        status_other(3),
        UNRECOGNIZED(-1);

        private static final Internal.EnumLiteMap<CalendarStatusType> internalValueMap = new Internal.EnumLiteMap<CalendarStatusType>() { // from class: com.heytap.health.watch.calendar.proto.Proto.CalendarStatusType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public CalendarStatusType findValueByNumber(int i) {
                return CalendarStatusType.forNumber(i);
            }
        };
        public static final int status_fail_VALUE = 2;
        public static final int status_none_VALUE = 0;
        public static final int status_other_VALUE = 3;
        public static final int status_success_VALUE = 1;
        private final int value;

        public static final class CalendarStatusTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new CalendarStatusTypeVerifier();

            private CalendarStatusTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return CalendarStatusType.forNumber(i) != null;
            }
        }

        CalendarStatusType(int i) {
            this.value = i;
        }

        public static CalendarStatusType forNumber(int i) {
            if (i == 0) {
                return status_none;
            }
            if (i == 1) {
                return status_success;
            }
            if (i == 2) {
                return status_fail;
            }
            if (i != 3) {
                return null;
            }
            return status_other;
        }

        public static Internal.EnumLiteMap<CalendarStatusType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return CalendarStatusTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static CalendarStatusType valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class CommandClearInfo extends GeneratedMessageLite<CommandClearInfo, Builder> implements CommandClearInfoOrBuilder {
        public static final int CLEAR_FLAG_FIELD_NUMBER = 2;
        private static final CommandClearInfo DEFAULT_INSTANCE;
        private static volatile Parser<CommandClearInfo> PARSER = null;
        public static final int REQUEST_TIME_FIELD_NUMBER = 1;
        public static final int SYNC_FLAG_FIELD_NUMBER = 3;
        private boolean clearFlag_;
        private long requestTime_;
        private int syncFlag_;

        public static final class Builder extends GeneratedMessageLite.Builder<CommandClearInfo, Builder> implements CommandClearInfoOrBuilder {
            public Builder clearClearFlag() {
                copyOnWrite();
                ((CommandClearInfo) this.instance).clearClearFlag();
                return this;
            }

            public Builder clearRequestTime() {
                copyOnWrite();
                ((CommandClearInfo) this.instance).clearRequestTime();
                return this;
            }

            public Builder clearSyncFlag() {
                copyOnWrite();
                ((CommandClearInfo) this.instance).clearSyncFlag();
                return this;
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CommandClearInfoOrBuilder
            public boolean getClearFlag() {
                return ((CommandClearInfo) this.instance).getClearFlag();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CommandClearInfoOrBuilder
            public long getRequestTime() {
                return ((CommandClearInfo) this.instance).getRequestTime();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CommandClearInfoOrBuilder
            public int getSyncFlag() {
                return ((CommandClearInfo) this.instance).getSyncFlag();
            }

            public Builder setClearFlag(boolean z) {
                copyOnWrite();
                ((CommandClearInfo) this.instance).setClearFlag(z);
                return this;
            }

            public Builder setRequestTime(long j) {
                copyOnWrite();
                ((CommandClearInfo) this.instance).setRequestTime(j);
                return this;
            }

            public Builder setSyncFlag(int i) {
                copyOnWrite();
                ((CommandClearInfo) this.instance).setSyncFlag(i);
                return this;
            }

            private Builder() {
                super(CommandClearInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            CommandClearInfo commandClearInfo = new CommandClearInfo();
            DEFAULT_INSTANCE = commandClearInfo;
            GeneratedMessageLite.registerDefaultInstance(CommandClearInfo.class, commandClearInfo);
        }

        private CommandClearInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClearFlag() {
            this.clearFlag_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequestTime() {
            this.requestTime_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSyncFlag() {
            this.syncFlag_ = 0;
        }

        public static CommandClearInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static CommandClearInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CommandClearInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CommandClearInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CommandClearInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<CommandClearInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClearFlag(boolean z) {
            this.clearFlag_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequestTime(long j) {
            this.requestTime_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSyncFlag(int i) {
            this.syncFlag_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new CommandClearInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0002\u0002\u0007\u0003\u0004", new Object[]{"requestTime_", "clearFlag_", "syncFlag_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CommandClearInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (CommandClearInfo.class) {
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

        @Override // com.heytap.health.watch.calendar.proto.Proto.CommandClearInfoOrBuilder
        public boolean getClearFlag() {
            return this.clearFlag_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CommandClearInfoOrBuilder
        public long getRequestTime() {
            return this.requestTime_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CommandClearInfoOrBuilder
        public int getSyncFlag() {
            return this.syncFlag_;
        }

        public static Builder newBuilder(CommandClearInfo commandClearInfo) {
            return DEFAULT_INSTANCE.createBuilder(commandClearInfo);
        }

        public static CommandClearInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CommandClearInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CommandClearInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CommandClearInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static CommandClearInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CommandClearInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static CommandClearInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CommandClearInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static CommandClearInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CommandClearInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CommandClearInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CommandClearInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static CommandClearInfo parseFrom(InputStream inputStream) throws IOException {
            return (CommandClearInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CommandClearInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CommandClearInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CommandClearInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CommandClearInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static CommandClearInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CommandClearInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface CommandClearInfoOrBuilder extends MessageLiteOrBuilder {
        boolean getClearFlag();

        long getRequestTime();

        int getSyncFlag();
    }

    public static final class CommandSyncInfo extends GeneratedMessageLite<CommandSyncInfo, Builder> implements CommandSyncInfoOrBuilder {
        private static final CommandSyncInfo DEFAULT_INSTANCE;
        private static volatile Parser<CommandSyncInfo> PARSER = null;
        public static final int REQUEST_TIME_FIELD_NUMBER = 1;
        public static final int SYNC_FLAG_FIELD_NUMBER = 2;
        private long requestTime_;
        private int syncFlag_;

        public static final class Builder extends GeneratedMessageLite.Builder<CommandSyncInfo, Builder> implements CommandSyncInfoOrBuilder {
            public Builder clearRequestTime() {
                copyOnWrite();
                ((CommandSyncInfo) this.instance).clearRequestTime();
                return this;
            }

            public Builder clearSyncFlag() {
                copyOnWrite();
                ((CommandSyncInfo) this.instance).clearSyncFlag();
                return this;
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CommandSyncInfoOrBuilder
            public long getRequestTime() {
                return ((CommandSyncInfo) this.instance).getRequestTime();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.CommandSyncInfoOrBuilder
            public int getSyncFlag() {
                return ((CommandSyncInfo) this.instance).getSyncFlag();
            }

            public Builder setRequestTime(long j) {
                copyOnWrite();
                ((CommandSyncInfo) this.instance).setRequestTime(j);
                return this;
            }

            public Builder setSyncFlag(int i) {
                copyOnWrite();
                ((CommandSyncInfo) this.instance).setSyncFlag(i);
                return this;
            }

            private Builder() {
                super(CommandSyncInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            CommandSyncInfo commandSyncInfo = new CommandSyncInfo();
            DEFAULT_INSTANCE = commandSyncInfo;
            GeneratedMessageLite.registerDefaultInstance(CommandSyncInfo.class, commandSyncInfo);
        }

        private CommandSyncInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequestTime() {
            this.requestTime_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSyncFlag() {
            this.syncFlag_ = 0;
        }

        public static CommandSyncInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static CommandSyncInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CommandSyncInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CommandSyncInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CommandSyncInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<CommandSyncInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequestTime(long j) {
            this.requestTime_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSyncFlag(int i) {
            this.syncFlag_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new CommandSyncInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"requestTime_", "syncFlag_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CommandSyncInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (CommandSyncInfo.class) {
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

        @Override // com.heytap.health.watch.calendar.proto.Proto.CommandSyncInfoOrBuilder
        public long getRequestTime() {
            return this.requestTime_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.CommandSyncInfoOrBuilder
        public int getSyncFlag() {
            return this.syncFlag_;
        }

        public static Builder newBuilder(CommandSyncInfo commandSyncInfo) {
            return DEFAULT_INSTANCE.createBuilder(commandSyncInfo);
        }

        public static CommandSyncInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CommandSyncInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CommandSyncInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CommandSyncInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static CommandSyncInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CommandSyncInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static CommandSyncInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CommandSyncInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static CommandSyncInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CommandSyncInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CommandSyncInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CommandSyncInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static CommandSyncInfo parseFrom(InputStream inputStream) throws IOException {
            return (CommandSyncInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CommandSyncInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CommandSyncInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CommandSyncInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CommandSyncInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static CommandSyncInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CommandSyncInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface CommandSyncInfoOrBuilder extends MessageLiteOrBuilder {
        long getRequestTime();

        int getSyncFlag();
    }

    public enum ForceReminderType implements Internal.EnumLite {
        force(0),
        unForce(1),
        UNRECOGNIZED(-1);

        public static final int force_VALUE = 0;
        private static final Internal.EnumLiteMap<ForceReminderType> internalValueMap = new Internal.EnumLiteMap<ForceReminderType>() { // from class: com.heytap.health.watch.calendar.proto.Proto.ForceReminderType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ForceReminderType findValueByNumber(int i) {
                return ForceReminderType.forNumber(i);
            }
        };
        public static final int unForce_VALUE = 1;
        private final int value;

        public static final class ForceReminderTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ForceReminderTypeVerifier();

            private ForceReminderTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ForceReminderType.forNumber(i) != null;
            }
        }

        ForceReminderType(int i) {
            this.value = i;
        }

        public static ForceReminderType forNumber(int i) {
            if (i == 0) {
                return force;
            }
            if (i != 1) {
                return null;
            }
            return unForce;
        }

        public static Internal.EnumLiteMap<ForceReminderType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ForceReminderTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ForceReminderType valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class HolidayInfo extends GeneratedMessageLite<HolidayInfo, Builder> implements HolidayInfoOrBuilder {
        private static final HolidayInfo DEFAULT_INSTANCE;
        private static volatile Parser<HolidayInfo> PARSER = null;
        public static final int VACATION_BEAN_FIELD_NUMBER = 2;
        public static final int VERSION_FIELD_NUMBER = 1;
        private Internal.ProtobufList<WorkVacation> vacationBean_ = GeneratedMessageLite.emptyProtobufList();
        private int version_;

        public static final class Builder extends GeneratedMessageLite.Builder<HolidayInfo, Builder> implements HolidayInfoOrBuilder {
            public Builder addAllVacationBean(Iterable<? extends WorkVacation> iterable) {
                copyOnWrite();
                ((HolidayInfo) this.instance).addAllVacationBean(iterable);
                return this;
            }

            public Builder addVacationBean(WorkVacation workVacation) {
                copyOnWrite();
                ((HolidayInfo) this.instance).addVacationBean(workVacation);
                return this;
            }

            public Builder clearVacationBean() {
                copyOnWrite();
                ((HolidayInfo) this.instance).clearVacationBean();
                return this;
            }

            public Builder clearVersion() {
                copyOnWrite();
                ((HolidayInfo) this.instance).clearVersion();
                return this;
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.HolidayInfoOrBuilder
            public WorkVacation getVacationBean(int i) {
                return ((HolidayInfo) this.instance).getVacationBean(i);
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.HolidayInfoOrBuilder
            public int getVacationBeanCount() {
                return ((HolidayInfo) this.instance).getVacationBeanCount();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.HolidayInfoOrBuilder
            public List<WorkVacation> getVacationBeanList() {
                return Collections.unmodifiableList(((HolidayInfo) this.instance).getVacationBeanList());
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.HolidayInfoOrBuilder
            public int getVersion() {
                return ((HolidayInfo) this.instance).getVersion();
            }

            public Builder removeVacationBean(int i) {
                copyOnWrite();
                ((HolidayInfo) this.instance).removeVacationBean(i);
                return this;
            }

            public Builder setVacationBean(int i, WorkVacation workVacation) {
                copyOnWrite();
                ((HolidayInfo) this.instance).setVacationBean(i, workVacation);
                return this;
            }

            public Builder setVersion(int i) {
                copyOnWrite();
                ((HolidayInfo) this.instance).setVersion(i);
                return this;
            }

            private Builder() {
                super(HolidayInfo.DEFAULT_INSTANCE);
            }

            public Builder addVacationBean(int i, WorkVacation workVacation) {
                copyOnWrite();
                ((HolidayInfo) this.instance).addVacationBean(i, workVacation);
                return this;
            }

            public Builder setVacationBean(int i, WorkVacation.Builder builder) {
                copyOnWrite();
                ((HolidayInfo) this.instance).setVacationBean(i, builder.build());
                return this;
            }

            public Builder addVacationBean(WorkVacation.Builder builder) {
                copyOnWrite();
                ((HolidayInfo) this.instance).addVacationBean(builder.build());
                return this;
            }

            public Builder addVacationBean(int i, WorkVacation.Builder builder) {
                copyOnWrite();
                ((HolidayInfo) this.instance).addVacationBean(i, builder.build());
                return this;
            }
        }

        static {
            HolidayInfo holidayInfo = new HolidayInfo();
            DEFAULT_INSTANCE = holidayInfo;
            GeneratedMessageLite.registerDefaultInstance(HolidayInfo.class, holidayInfo);
        }

        private HolidayInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllVacationBean(Iterable<? extends WorkVacation> iterable) {
            ensureVacationBeanIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.vacationBean_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addVacationBean(WorkVacation workVacation) {
            workVacation.getClass();
            ensureVacationBeanIsMutable();
            this.vacationBean_.add(workVacation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVacationBean() {
            this.vacationBean_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVersion() {
            this.version_ = 0;
        }

        private void ensureVacationBeanIsMutable() {
            Internal.ProtobufList<WorkVacation> protobufList = this.vacationBean_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.vacationBean_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static HolidayInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static HolidayInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (HolidayInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HolidayInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (HolidayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<HolidayInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeVacationBean(int i) {
            ensureVacationBeanIsMutable();
            this.vacationBean_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVacationBean(int i, WorkVacation workVacation) {
            workVacation.getClass();
            ensureVacationBeanIsMutable();
            this.vacationBean_.set(i, workVacation);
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
                    return new HolidayInfo();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"version_", "vacationBean_", WorkVacation.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<HolidayInfo> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (HolidayInfo.class) {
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

        @Override // com.heytap.health.watch.calendar.proto.Proto.HolidayInfoOrBuilder
        public WorkVacation getVacationBean(int i) {
            return this.vacationBean_.get(i);
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.HolidayInfoOrBuilder
        public int getVacationBeanCount() {
            return this.vacationBean_.size();
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.HolidayInfoOrBuilder
        public List<WorkVacation> getVacationBeanList() {
            return this.vacationBean_;
        }

        public WorkVacationOrBuilder getVacationBeanOrBuilder(int i) {
            return this.vacationBean_.get(i);
        }

        public List<? extends WorkVacationOrBuilder> getVacationBeanOrBuilderList() {
            return this.vacationBean_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.HolidayInfoOrBuilder
        public int getVersion() {
            return this.version_;
        }

        public static Builder newBuilder(HolidayInfo holidayInfo) {
            return DEFAULT_INSTANCE.createBuilder(holidayInfo);
        }

        public static HolidayInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HolidayInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static HolidayInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HolidayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static HolidayInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (HolidayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addVacationBean(int i, WorkVacation workVacation) {
            workVacation.getClass();
            ensureVacationBeanIsMutable();
            this.vacationBean_.add(i, workVacation);
        }

        public static HolidayInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HolidayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static HolidayInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (HolidayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static HolidayInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HolidayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static HolidayInfo parseFrom(InputStream inputStream) throws IOException {
            return (HolidayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HolidayInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HolidayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static HolidayInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (HolidayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static HolidayInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HolidayInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface HolidayInfoOrBuilder extends MessageLiteOrBuilder {
        WorkVacation getVacationBean(int i);

        int getVacationBeanCount();

        List<WorkVacation> getVacationBeanList();

        int getVersion();
    }

    public static final class HolidayVersion extends GeneratedMessageLite<HolidayVersion, Builder> implements HolidayVersionOrBuilder {
        private static final HolidayVersion DEFAULT_INSTANCE;
        private static volatile Parser<HolidayVersion> PARSER = null;
        public static final int VERSION_FIELD_NUMBER = 1;
        private int version_;

        public static final class Builder extends GeneratedMessageLite.Builder<HolidayVersion, Builder> implements HolidayVersionOrBuilder {
            public Builder clearVersion() {
                copyOnWrite();
                ((HolidayVersion) this.instance).clearVersion();
                return this;
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.HolidayVersionOrBuilder
            public int getVersion() {
                return ((HolidayVersion) this.instance).getVersion();
            }

            public Builder setVersion(int i) {
                copyOnWrite();
                ((HolidayVersion) this.instance).setVersion(i);
                return this;
            }

            private Builder() {
                super(HolidayVersion.DEFAULT_INSTANCE);
            }
        }

        static {
            HolidayVersion holidayVersion = new HolidayVersion();
            DEFAULT_INSTANCE = holidayVersion;
            GeneratedMessageLite.registerDefaultInstance(HolidayVersion.class, holidayVersion);
        }

        private HolidayVersion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVersion() {
            this.version_ = 0;
        }

        public static HolidayVersion getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static HolidayVersion parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (HolidayVersion) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HolidayVersion parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (HolidayVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<HolidayVersion> parser() {
            return DEFAULT_INSTANCE.getParserForType();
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
                    return new HolidayVersion();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"version_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<HolidayVersion> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (HolidayVersion.class) {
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

        @Override // com.heytap.health.watch.calendar.proto.Proto.HolidayVersionOrBuilder
        public int getVersion() {
            return this.version_;
        }

        public static Builder newBuilder(HolidayVersion holidayVersion) {
            return DEFAULT_INSTANCE.createBuilder(holidayVersion);
        }

        public static HolidayVersion parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HolidayVersion) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static HolidayVersion parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HolidayVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static HolidayVersion parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (HolidayVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static HolidayVersion parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HolidayVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static HolidayVersion parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (HolidayVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static HolidayVersion parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HolidayVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static HolidayVersion parseFrom(InputStream inputStream) throws IOException {
            return (HolidayVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HolidayVersion parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HolidayVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static HolidayVersion parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (HolidayVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static HolidayVersion parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HolidayVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface HolidayVersionOrBuilder extends MessageLiteOrBuilder {
        int getVersion();
    }

    public static final class NotifyMessage extends GeneratedMessageLite<NotifyMessage, Builder> implements NotifyMessageOrBuilder {
        private static final NotifyMessage DEFAULT_INSTANCE;
        private static volatile Parser<NotifyMessage> PARSER = null;
        public static final int REQUEST_COMMAND_FIELD_NUMBER = 1;
        private int requestCommand_;

        public static final class Builder extends GeneratedMessageLite.Builder<NotifyMessage, Builder> implements NotifyMessageOrBuilder {
            public Builder clearRequestCommand() {
                copyOnWrite();
                ((NotifyMessage) this.instance).clearRequestCommand();
                return this;
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.NotifyMessageOrBuilder
            public int getRequestCommand() {
                return ((NotifyMessage) this.instance).getRequestCommand();
            }

            public Builder setRequestCommand(int i) {
                copyOnWrite();
                ((NotifyMessage) this.instance).setRequestCommand(i);
                return this;
            }

            private Builder() {
                super(NotifyMessage.DEFAULT_INSTANCE);
            }
        }

        static {
            NotifyMessage notifyMessage = new NotifyMessage();
            DEFAULT_INSTANCE = notifyMessage;
            GeneratedMessageLite.registerDefaultInstance(NotifyMessage.class, notifyMessage);
        }

        private NotifyMessage() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequestCommand() {
            this.requestCommand_ = 0;
        }

        public static NotifyMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static NotifyMessage parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (NotifyMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static NotifyMessage parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (NotifyMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<NotifyMessage> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequestCommand(int i) {
            this.requestCommand_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new NotifyMessage();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004", new Object[]{"requestCommand_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<NotifyMessage> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (NotifyMessage.class) {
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

        @Override // com.heytap.health.watch.calendar.proto.Proto.NotifyMessageOrBuilder
        public int getRequestCommand() {
            return this.requestCommand_;
        }

        public static Builder newBuilder(NotifyMessage notifyMessage) {
            return DEFAULT_INSTANCE.createBuilder(notifyMessage);
        }

        public static NotifyMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NotifyMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static NotifyMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NotifyMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static NotifyMessage parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (NotifyMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static NotifyMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NotifyMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static NotifyMessage parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (NotifyMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static NotifyMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NotifyMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static NotifyMessage parseFrom(InputStream inputStream) throws IOException {
            return (NotifyMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static NotifyMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NotifyMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static NotifyMessage parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (NotifyMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static NotifyMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NotifyMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface NotifyMessageOrBuilder extends MessageLiteOrBuilder {
        int getRequestCommand();
    }

    public static final class RequestCheckMessage extends GeneratedMessageLite<RequestCheckMessage, Builder> implements RequestCheckMessageOrBuilder {
        private static final RequestCheckMessage DEFAULT_INSTANCE;
        private static volatile Parser<RequestCheckMessage> PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 1;
        private int value_;

        public static final class Builder extends GeneratedMessageLite.Builder<RequestCheckMessage, Builder> implements RequestCheckMessageOrBuilder {
            public Builder clearValue() {
                copyOnWrite();
                ((RequestCheckMessage) this.instance).clearValue();
                return this;
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.RequestCheckMessageOrBuilder
            public int getValue() {
                return ((RequestCheckMessage) this.instance).getValue();
            }

            public Builder setValue(int i) {
                copyOnWrite();
                ((RequestCheckMessage) this.instance).setValue(i);
                return this;
            }

            private Builder() {
                super(RequestCheckMessage.DEFAULT_INSTANCE);
            }
        }

        static {
            RequestCheckMessage requestCheckMessage = new RequestCheckMessage();
            DEFAULT_INSTANCE = requestCheckMessage;
            GeneratedMessageLite.registerDefaultInstance(RequestCheckMessage.class, requestCheckMessage);
        }

        private RequestCheckMessage() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = 0;
        }

        public static RequestCheckMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static RequestCheckMessage parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (RequestCheckMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RequestCheckMessage parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (RequestCheckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<RequestCheckMessage> parser() {
            return DEFAULT_INSTANCE.getParserForType();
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
                    return new RequestCheckMessage();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004", new Object[]{"value_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<RequestCheckMessage> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (RequestCheckMessage.class) {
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

        @Override // com.heytap.health.watch.calendar.proto.Proto.RequestCheckMessageOrBuilder
        public int getValue() {
            return this.value_;
        }

        public static Builder newBuilder(RequestCheckMessage requestCheckMessage) {
            return DEFAULT_INSTANCE.createBuilder(requestCheckMessage);
        }

        public static RequestCheckMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RequestCheckMessage) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RequestCheckMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RequestCheckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static RequestCheckMessage parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (RequestCheckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static RequestCheckMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RequestCheckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static RequestCheckMessage parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (RequestCheckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static RequestCheckMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RequestCheckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static RequestCheckMessage parseFrom(InputStream inputStream) throws IOException {
            return (RequestCheckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RequestCheckMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RequestCheckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RequestCheckMessage parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (RequestCheckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static RequestCheckMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RequestCheckMessage) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface RequestCheckMessageOrBuilder extends MessageLiteOrBuilder {
        int getValue();
    }

    public enum SyncFlag implements Internal.EnumLite {
        end(0),
        start(1),
        fail(2),
        noPermission(3),
        UNRECOGNIZED(-1);

        public static final int end_VALUE = 0;
        public static final int fail_VALUE = 2;
        private static final Internal.EnumLiteMap<SyncFlag> internalValueMap = new Internal.EnumLiteMap<SyncFlag>() { // from class: com.heytap.health.watch.calendar.proto.Proto.SyncFlag.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public SyncFlag findValueByNumber(int i) {
                return SyncFlag.forNumber(i);
            }
        };
        public static final int noPermission_VALUE = 3;
        public static final int start_VALUE = 1;
        private final int value;

        public static final class SyncFlagVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new SyncFlagVerifier();

            private SyncFlagVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return SyncFlag.forNumber(i) != null;
            }
        }

        SyncFlag(int i) {
            this.value = i;
        }

        public static SyncFlag forNumber(int i) {
            if (i == 0) {
                return end;
            }
            if (i == 1) {
                return start;
            }
            if (i == 2) {
                return fail;
            }
            if (i != 3) {
                return null;
            }
            return noPermission;
        }

        public static Internal.EnumLiteMap<SyncFlag> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return SyncFlagVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static SyncFlag valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class WorkVacation extends GeneratedMessageLite<WorkVacation, Builder> implements WorkVacationOrBuilder {
        private static final WorkVacation DEFAULT_INSTANCE;
        private static volatile Parser<WorkVacation> PARSER = null;
        public static final int START_TIME_FIELD_NUMBER = 2;
        public static final int VACATION_STATE_FIELD_NUMBER = 1;
        private long startTime_;
        private boolean vacationState_;

        public static final class Builder extends GeneratedMessageLite.Builder<WorkVacation, Builder> implements WorkVacationOrBuilder {
            public Builder clearStartTime() {
                copyOnWrite();
                ((WorkVacation) this.instance).clearStartTime();
                return this;
            }

            public Builder clearVacationState() {
                copyOnWrite();
                ((WorkVacation) this.instance).clearVacationState();
                return this;
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.WorkVacationOrBuilder
            public long getStartTime() {
                return ((WorkVacation) this.instance).getStartTime();
            }

            @Override // com.heytap.health.watch.calendar.proto.Proto.WorkVacationOrBuilder
            public boolean getVacationState() {
                return ((WorkVacation) this.instance).getVacationState();
            }

            public Builder setStartTime(long j) {
                copyOnWrite();
                ((WorkVacation) this.instance).setStartTime(j);
                return this;
            }

            public Builder setVacationState(boolean z) {
                copyOnWrite();
                ((WorkVacation) this.instance).setVacationState(z);
                return this;
            }

            private Builder() {
                super(WorkVacation.DEFAULT_INSTANCE);
            }
        }

        static {
            WorkVacation workVacation = new WorkVacation();
            DEFAULT_INSTANCE = workVacation;
            GeneratedMessageLite.registerDefaultInstance(WorkVacation.class, workVacation);
        }

        private WorkVacation() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStartTime() {
            this.startTime_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVacationState() {
            this.vacationState_ = false;
        }

        public static WorkVacation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WorkVacation parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WorkVacation) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WorkVacation parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WorkVacation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WorkVacation> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStartTime(long j) {
            this.startTime_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVacationState(boolean z) {
            this.vacationState_ = z;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WorkVacation();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0002\u0002", new Object[]{"vacationState_", "startTime_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WorkVacation> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WorkVacation.class) {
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

        @Override // com.heytap.health.watch.calendar.proto.Proto.WorkVacationOrBuilder
        public long getStartTime() {
            return this.startTime_;
        }

        @Override // com.heytap.health.watch.calendar.proto.Proto.WorkVacationOrBuilder
        public boolean getVacationState() {
            return this.vacationState_;
        }

        public static Builder newBuilder(WorkVacation workVacation) {
            return DEFAULT_INSTANCE.createBuilder(workVacation);
        }

        public static WorkVacation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WorkVacation) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WorkVacation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WorkVacation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WorkVacation parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WorkVacation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static WorkVacation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WorkVacation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WorkVacation parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WorkVacation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WorkVacation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WorkVacation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WorkVacation parseFrom(InputStream inputStream) throws IOException {
            return (WorkVacation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WorkVacation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WorkVacation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WorkVacation parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WorkVacation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WorkVacation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WorkVacation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WorkVacationOrBuilder extends MessageLiteOrBuilder {
        long getStartTime();

        boolean getVacationState();
    }

    private Proto() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
