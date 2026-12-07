package com.heytap.health.band.data;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.heytap.health.band.data.PressTestProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public final class PressCmd {

    /* renamed from: com.heytap.health.band.data.PressCmd$1, reason: invalid class name */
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

    public enum CMD_Tpye implements Internal.EnumLite {
        CMD_UNDEFINE(0),
        CMD_DEVICE_STATE(1),
        CMD_FREE_SPACE_NOT_ENOUGH(2),
        UNRECOGNIZED(-1);

        public static final int CMD_DEVICE_STATE_VALUE = 1;
        public static final int CMD_FREE_SPACE_NOT_ENOUGH_VALUE = 2;
        public static final int CMD_UNDEFINE_VALUE = 0;
        private static final Internal.EnumLiteMap<CMD_Tpye> internalValueMap = new Internal.EnumLiteMap<CMD_Tpye>() { // from class: com.heytap.health.band.data.PressCmd.CMD_Tpye.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public CMD_Tpye findValueByNumber(int i) {
                return CMD_Tpye.forNumber(i);
            }
        };
        private final int value;

        public static final class CMD_TpyeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new CMD_TpyeVerifier();

            private CMD_TpyeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return CMD_Tpye.forNumber(i) != null;
            }
        }

        CMD_Tpye(int i) {
            this.value = i;
        }

        public static CMD_Tpye forNumber(int i) {
            if (i == 0) {
                return CMD_UNDEFINE;
            }
            if (i == 1) {
                return CMD_DEVICE_STATE;
            }
            if (i != 2) {
                return null;
            }
            return CMD_FREE_SPACE_NOT_ENOUGH;
        }

        public static Internal.EnumLiteMap<CMD_Tpye> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return CMD_TpyeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static CMD_Tpye valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class Cmd extends GeneratedMessageLite<Cmd, Builder> implements CmdOrBuilder {
        public static final int CMD_FIELD_NUMBER = 1;
        private static final Cmd DEFAULT_INSTANCE;
        public static final int DIRECTION_FIELD_NUMBER = 2;
        public static final int PARAMDATA_FIELD_NUMBER = 3;
        private static volatile Parser<Cmd> PARSER;
        private int cmd_;
        private int direction_;
        private ByteString paramData_ = ByteString.EMPTY;

        public static final class Builder extends GeneratedMessageLite.Builder<Cmd, Builder> implements CmdOrBuilder {
            public Builder clearCmd() {
                copyOnWrite();
                ((Cmd) this.instance).clearCmd();
                return this;
            }

            public Builder clearDirection() {
                copyOnWrite();
                ((Cmd) this.instance).clearDirection();
                return this;
            }

            public Builder clearParamData() {
                copyOnWrite();
                ((Cmd) this.instance).clearParamData();
                return this;
            }

            @Override // com.heytap.health.band.data.PressCmd.CmdOrBuilder
            public CMD_Tpye getCmd() {
                return ((Cmd) this.instance).getCmd();
            }

            @Override // com.heytap.health.band.data.PressCmd.CmdOrBuilder
            public int getCmdValue() {
                return ((Cmd) this.instance).getCmdValue();
            }

            @Override // com.heytap.health.band.data.PressCmd.CmdOrBuilder
            public PressTestProto.DIRECTION getDirection() {
                return ((Cmd) this.instance).getDirection();
            }

            @Override // com.heytap.health.band.data.PressCmd.CmdOrBuilder
            public int getDirectionValue() {
                return ((Cmd) this.instance).getDirectionValue();
            }

            @Override // com.heytap.health.band.data.PressCmd.CmdOrBuilder
            public ByteString getParamData() {
                return ((Cmd) this.instance).getParamData();
            }

            public Builder setCmd(CMD_Tpye cMD_Tpye) {
                copyOnWrite();
                ((Cmd) this.instance).setCmd(cMD_Tpye);
                return this;
            }

            public Builder setCmdValue(int i) {
                copyOnWrite();
                ((Cmd) this.instance).setCmdValue(i);
                return this;
            }

            public Builder setDirection(PressTestProto.DIRECTION direction) {
                copyOnWrite();
                ((Cmd) this.instance).setDirection(direction);
                return this;
            }

            public Builder setDirectionValue(int i) {
                copyOnWrite();
                ((Cmd) this.instance).setDirectionValue(i);
                return this;
            }

            public Builder setParamData(ByteString byteString) {
                copyOnWrite();
                ((Cmd) this.instance).setParamData(byteString);
                return this;
            }

            private Builder() {
                super(Cmd.DEFAULT_INSTANCE);
            }
        }

        static {
            Cmd cmd = new Cmd();
            DEFAULT_INSTANCE = cmd;
            GeneratedMessageLite.registerDefaultInstance(Cmd.class, cmd);
        }

        private Cmd() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCmd() {
            this.cmd_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDirection() {
            this.direction_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearParamData() {
            this.paramData_ = getDefaultInstance().getParamData();
        }

        public static Cmd getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Cmd parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Cmd) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Cmd parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Cmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Cmd> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCmd(CMD_Tpye cMD_Tpye) {
            this.cmd_ = cMD_Tpye.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCmdValue(int i) {
            this.cmd_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDirection(PressTestProto.DIRECTION direction) {
            this.direction_ = direction.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDirectionValue(int i) {
            this.direction_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setParamData(ByteString byteString) {
            byteString.getClass();
            this.paramData_ = byteString;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new Cmd();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\n", new Object[]{"cmd_", "direction_", "paramData_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Cmd> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (Cmd.class) {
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

        @Override // com.heytap.health.band.data.PressCmd.CmdOrBuilder
        public CMD_Tpye getCmd() {
            CMD_Tpye cMD_TpyeForNumber = CMD_Tpye.forNumber(this.cmd_);
            return cMD_TpyeForNumber == null ? CMD_Tpye.UNRECOGNIZED : cMD_TpyeForNumber;
        }

        @Override // com.heytap.health.band.data.PressCmd.CmdOrBuilder
        public int getCmdValue() {
            return this.cmd_;
        }

        @Override // com.heytap.health.band.data.PressCmd.CmdOrBuilder
        public PressTestProto.DIRECTION getDirection() {
            PressTestProto.DIRECTION directionForNumber = PressTestProto.DIRECTION.forNumber(this.direction_);
            return directionForNumber == null ? PressTestProto.DIRECTION.UNRECOGNIZED : directionForNumber;
        }

        @Override // com.heytap.health.band.data.PressCmd.CmdOrBuilder
        public int getDirectionValue() {
            return this.direction_;
        }

        @Override // com.heytap.health.band.data.PressCmd.CmdOrBuilder
        public ByteString getParamData() {
            return this.paramData_;
        }

        public static Builder newBuilder(Cmd cmd) {
            return DEFAULT_INSTANCE.createBuilder(cmd);
        }

        public static Cmd parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Cmd) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Cmd parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Cmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Cmd parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Cmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Cmd parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Cmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Cmd parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Cmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Cmd parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Cmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Cmd parseFrom(InputStream inputStream) throws IOException {
            return (Cmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Cmd parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Cmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Cmd parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Cmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Cmd parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Cmd) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface CmdOrBuilder extends MessageLiteOrBuilder {
        CMD_Tpye getCmd();

        int getCmdValue();

        PressTestProto.DIRECTION getDirection();

        int getDirectionValue();

        ByteString getParamData();
    }

    public static final class DeviceStatus extends GeneratedMessageLite<DeviceStatus, Builder> implements DeviceStatusOrBuilder {
        public static final int BATTERY_FIELD_NUMBER = 8;
        private static final DeviceStatus DEFAULT_INSTANCE;
        public static final int FREESPACE_FIELD_NUMBER = 6;
        private static volatile Parser<DeviceStatus> PARSER = null;
        public static final int PIDHEALTHTRANSPORT_FIELD_NUMBER = 3;
        public static final int PIDLINKSERVICE_FIELD_NUMBER = 2;
        public static final int PIDTESTAPP_FIELD_NUMBER = 1;
        public static final int PIDTESTTRANSPORT_FIELD_NUMBER = 4;
        public static final int REASON_FIELD_NUMBER = 9;
        public static final int TOTALSPACE_FIELD_NUMBER = 7;
        public static final int UPTIME_FIELD_NUMBER = 5;
        private long battery_;
        private long freeSpace_;
        private int pidHealthTransPort_;
        private int pidLinkService_;
        private int pidTestApp_;
        private int pidTestTransPort_;
        private String reason_ = "";
        private long totalSpace_;
        private long upTime_;

        public static final class Builder extends GeneratedMessageLite.Builder<DeviceStatus, Builder> implements DeviceStatusOrBuilder {
            public Builder clearBattery() {
                copyOnWrite();
                ((DeviceStatus) this.instance).clearBattery();
                return this;
            }

            public Builder clearFreeSpace() {
                copyOnWrite();
                ((DeviceStatus) this.instance).clearFreeSpace();
                return this;
            }

            public Builder clearPidHealthTransPort() {
                copyOnWrite();
                ((DeviceStatus) this.instance).clearPidHealthTransPort();
                return this;
            }

            public Builder clearPidLinkService() {
                copyOnWrite();
                ((DeviceStatus) this.instance).clearPidLinkService();
                return this;
            }

            public Builder clearPidTestApp() {
                copyOnWrite();
                ((DeviceStatus) this.instance).clearPidTestApp();
                return this;
            }

            public Builder clearPidTestTransPort() {
                copyOnWrite();
                ((DeviceStatus) this.instance).clearPidTestTransPort();
                return this;
            }

            public Builder clearReason() {
                copyOnWrite();
                ((DeviceStatus) this.instance).clearReason();
                return this;
            }

            public Builder clearTotalSpace() {
                copyOnWrite();
                ((DeviceStatus) this.instance).clearTotalSpace();
                return this;
            }

            public Builder clearUpTime() {
                copyOnWrite();
                ((DeviceStatus) this.instance).clearUpTime();
                return this;
            }

            @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
            public long getBattery() {
                return ((DeviceStatus) this.instance).getBattery();
            }

            @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
            public long getFreeSpace() {
                return ((DeviceStatus) this.instance).getFreeSpace();
            }

            @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
            public int getPidHealthTransPort() {
                return ((DeviceStatus) this.instance).getPidHealthTransPort();
            }

            @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
            public int getPidLinkService() {
                return ((DeviceStatus) this.instance).getPidLinkService();
            }

            @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
            public int getPidTestApp() {
                return ((DeviceStatus) this.instance).getPidTestApp();
            }

            @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
            public int getPidTestTransPort() {
                return ((DeviceStatus) this.instance).getPidTestTransPort();
            }

            @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
            public String getReason() {
                return ((DeviceStatus) this.instance).getReason();
            }

            @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
            public ByteString getReasonBytes() {
                return ((DeviceStatus) this.instance).getReasonBytes();
            }

            @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
            public long getTotalSpace() {
                return ((DeviceStatus) this.instance).getTotalSpace();
            }

            @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
            public long getUpTime() {
                return ((DeviceStatus) this.instance).getUpTime();
            }

            public Builder setBattery(long j) {
                copyOnWrite();
                ((DeviceStatus) this.instance).setBattery(j);
                return this;
            }

            public Builder setFreeSpace(long j) {
                copyOnWrite();
                ((DeviceStatus) this.instance).setFreeSpace(j);
                return this;
            }

            public Builder setPidHealthTransPort(int i) {
                copyOnWrite();
                ((DeviceStatus) this.instance).setPidHealthTransPort(i);
                return this;
            }

            public Builder setPidLinkService(int i) {
                copyOnWrite();
                ((DeviceStatus) this.instance).setPidLinkService(i);
                return this;
            }

            public Builder setPidTestApp(int i) {
                copyOnWrite();
                ((DeviceStatus) this.instance).setPidTestApp(i);
                return this;
            }

            public Builder setPidTestTransPort(int i) {
                copyOnWrite();
                ((DeviceStatus) this.instance).setPidTestTransPort(i);
                return this;
            }

            public Builder setReason(String str) {
                copyOnWrite();
                ((DeviceStatus) this.instance).setReason(str);
                return this;
            }

            public Builder setReasonBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((DeviceStatus) this.instance).setReasonBytes(byteString);
                return this;
            }

            public Builder setTotalSpace(long j) {
                copyOnWrite();
                ((DeviceStatus) this.instance).setTotalSpace(j);
                return this;
            }

            public Builder setUpTime(long j) {
                copyOnWrite();
                ((DeviceStatus) this.instance).setUpTime(j);
                return this;
            }

            private Builder() {
                super(DeviceStatus.DEFAULT_INSTANCE);
            }
        }

        static {
            DeviceStatus deviceStatus = new DeviceStatus();
            DEFAULT_INSTANCE = deviceStatus;
            GeneratedMessageLite.registerDefaultInstance(DeviceStatus.class, deviceStatus);
        }

        private DeviceStatus() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBattery() {
            this.battery_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFreeSpace() {
            this.freeSpace_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPidHealthTransPort() {
            this.pidHealthTransPort_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPidLinkService() {
            this.pidLinkService_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPidTestApp() {
            this.pidTestApp_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPidTestTransPort() {
            this.pidTestTransPort_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReason() {
            this.reason_ = getDefaultInstance().getReason();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTotalSpace() {
            this.totalSpace_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUpTime() {
            this.upTime_ = 0L;
        }

        public static DeviceStatus getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DeviceStatus parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DeviceStatus) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DeviceStatus parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DeviceStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<DeviceStatus> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBattery(long j) {
            this.battery_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFreeSpace(long j) {
            this.freeSpace_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPidHealthTransPort(int i) {
            this.pidHealthTransPort_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPidLinkService(int i) {
            this.pidLinkService_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPidTestApp(int i) {
            this.pidTestApp_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPidTestTransPort(int i) {
            this.pidTestTransPort_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReason(String str) {
            str.getClass();
            this.reason_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReasonBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.reason_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTotalSpace(long j) {
            this.totalSpace_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUpTime(long j) {
            this.upTime_ = j;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new DeviceStatus();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0000\u0001\t\t\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\u0004\u0005\u0003\u0006\u0003\u0007\u0003\b\u0003\tȈ", new Object[]{"pidTestApp_", "pidLinkService_", "pidHealthTransPort_", "pidTestTransPort_", "upTime_", "freeSpace_", "totalSpace_", "battery_", "reason_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DeviceStatus> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (DeviceStatus.class) {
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

        @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
        public long getBattery() {
            return this.battery_;
        }

        @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
        public long getFreeSpace() {
            return this.freeSpace_;
        }

        @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
        public int getPidHealthTransPort() {
            return this.pidHealthTransPort_;
        }

        @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
        public int getPidLinkService() {
            return this.pidLinkService_;
        }

        @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
        public int getPidTestApp() {
            return this.pidTestApp_;
        }

        @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
        public int getPidTestTransPort() {
            return this.pidTestTransPort_;
        }

        @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
        public String getReason() {
            return this.reason_;
        }

        @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
        public ByteString getReasonBytes() {
            return ByteString.copyFromUtf8(this.reason_);
        }

        @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
        public long getTotalSpace() {
            return this.totalSpace_;
        }

        @Override // com.heytap.health.band.data.PressCmd.DeviceStatusOrBuilder
        public long getUpTime() {
            return this.upTime_;
        }

        public static Builder newBuilder(DeviceStatus deviceStatus) {
            return DEFAULT_INSTANCE.createBuilder(deviceStatus);
        }

        public static DeviceStatus parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DeviceStatus) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DeviceStatus parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static DeviceStatus parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DeviceStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static DeviceStatus parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static DeviceStatus parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DeviceStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DeviceStatus parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static DeviceStatus parseFrom(InputStream inputStream) throws IOException {
            return (DeviceStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DeviceStatus parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DeviceStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DeviceStatus parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (DeviceStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static DeviceStatus parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DeviceStatus) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface DeviceStatusOrBuilder extends MessageLiteOrBuilder {
        long getBattery();

        long getFreeSpace();

        int getPidHealthTransPort();

        int getPidLinkService();

        int getPidTestApp();

        int getPidTestTransPort();

        String getReason();

        ByteString getReasonBytes();

        long getTotalSpace();

        long getUpTime();
    }

    public static final class FreeSpaceNotEnough extends GeneratedMessageLite<FreeSpaceNotEnough, Builder> implements FreeSpaceNotEnoughOrBuilder {
        private static final FreeSpaceNotEnough DEFAULT_INSTANCE;
        public static final int FILENAME_FIELD_NUMBER = 1;
        private static volatile Parser<FreeSpaceNotEnough> PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        private int bitField0_;
        private String fileName_ = "";
        private DeviceStatus status_;

        public static final class Builder extends GeneratedMessageLite.Builder<FreeSpaceNotEnough, Builder> implements FreeSpaceNotEnoughOrBuilder {
            public Builder clearFileName() {
                copyOnWrite();
                ((FreeSpaceNotEnough) this.instance).clearFileName();
                return this;
            }

            public Builder clearStatus() {
                copyOnWrite();
                ((FreeSpaceNotEnough) this.instance).clearStatus();
                return this;
            }

            @Override // com.heytap.health.band.data.PressCmd.FreeSpaceNotEnoughOrBuilder
            public String getFileName() {
                return ((FreeSpaceNotEnough) this.instance).getFileName();
            }

            @Override // com.heytap.health.band.data.PressCmd.FreeSpaceNotEnoughOrBuilder
            public ByteString getFileNameBytes() {
                return ((FreeSpaceNotEnough) this.instance).getFileNameBytes();
            }

            @Override // com.heytap.health.band.data.PressCmd.FreeSpaceNotEnoughOrBuilder
            public DeviceStatus getStatus() {
                return ((FreeSpaceNotEnough) this.instance).getStatus();
            }

            @Override // com.heytap.health.band.data.PressCmd.FreeSpaceNotEnoughOrBuilder
            public boolean hasStatus() {
                return ((FreeSpaceNotEnough) this.instance).hasStatus();
            }

            public Builder mergeStatus(DeviceStatus deviceStatus) {
                copyOnWrite();
                ((FreeSpaceNotEnough) this.instance).mergeStatus(deviceStatus);
                return this;
            }

            public Builder setFileName(String str) {
                copyOnWrite();
                ((FreeSpaceNotEnough) this.instance).setFileName(str);
                return this;
            }

            public Builder setFileNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((FreeSpaceNotEnough) this.instance).setFileNameBytes(byteString);
                return this;
            }

            public Builder setStatus(DeviceStatus deviceStatus) {
                copyOnWrite();
                ((FreeSpaceNotEnough) this.instance).setStatus(deviceStatus);
                return this;
            }

            private Builder() {
                super(FreeSpaceNotEnough.DEFAULT_INSTANCE);
            }

            public Builder setStatus(DeviceStatus.Builder builder) {
                copyOnWrite();
                ((FreeSpaceNotEnough) this.instance).setStatus(builder.build());
                return this;
            }
        }

        static {
            FreeSpaceNotEnough freeSpaceNotEnough = new FreeSpaceNotEnough();
            DEFAULT_INSTANCE = freeSpaceNotEnough;
            GeneratedMessageLite.registerDefaultInstance(FreeSpaceNotEnough.class, freeSpaceNotEnough);
        }

        private FreeSpaceNotEnough() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFileName() {
            this.fileName_ = getDefaultInstance().getFileName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStatus() {
            this.status_ = null;
            this.bitField0_ &= -2;
        }

        public static FreeSpaceNotEnough getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeStatus(DeviceStatus deviceStatus) {
            deviceStatus.getClass();
            DeviceStatus deviceStatus2 = this.status_;
            if (deviceStatus2 == null || deviceStatus2 == DeviceStatus.getDefaultInstance()) {
                this.status_ = deviceStatus;
            } else {
                this.status_ = DeviceStatus.newBuilder(this.status_).mergeFrom((DeviceStatus.Builder) deviceStatus).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static FreeSpaceNotEnough parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (FreeSpaceNotEnough) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FreeSpaceNotEnough parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (FreeSpaceNotEnough) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<FreeSpaceNotEnough> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFileName(String str) {
            str.getClass();
            this.fileName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFileNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.fileName_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatus(DeviceStatus deviceStatus) {
            deviceStatus.getClass();
            this.status_ = deviceStatus;
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new FreeSpaceNotEnough();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "fileName_", "status_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FreeSpaceNotEnough> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (FreeSpaceNotEnough.class) {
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

        @Override // com.heytap.health.band.data.PressCmd.FreeSpaceNotEnoughOrBuilder
        public String getFileName() {
            return this.fileName_;
        }

        @Override // com.heytap.health.band.data.PressCmd.FreeSpaceNotEnoughOrBuilder
        public ByteString getFileNameBytes() {
            return ByteString.copyFromUtf8(this.fileName_);
        }

        @Override // com.heytap.health.band.data.PressCmd.FreeSpaceNotEnoughOrBuilder
        public DeviceStatus getStatus() {
            DeviceStatus deviceStatus = this.status_;
            return deviceStatus == null ? DeviceStatus.getDefaultInstance() : deviceStatus;
        }

        @Override // com.heytap.health.band.data.PressCmd.FreeSpaceNotEnoughOrBuilder
        public boolean hasStatus() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(FreeSpaceNotEnough freeSpaceNotEnough) {
            return DEFAULT_INSTANCE.createBuilder(freeSpaceNotEnough);
        }

        public static FreeSpaceNotEnough parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FreeSpaceNotEnough) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static FreeSpaceNotEnough parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FreeSpaceNotEnough) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static FreeSpaceNotEnough parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (FreeSpaceNotEnough) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static FreeSpaceNotEnough parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FreeSpaceNotEnough) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static FreeSpaceNotEnough parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (FreeSpaceNotEnough) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static FreeSpaceNotEnough parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FreeSpaceNotEnough) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static FreeSpaceNotEnough parseFrom(InputStream inputStream) throws IOException {
            return (FreeSpaceNotEnough) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FreeSpaceNotEnough parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FreeSpaceNotEnough) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static FreeSpaceNotEnough parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (FreeSpaceNotEnough) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static FreeSpaceNotEnough parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FreeSpaceNotEnough) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface FreeSpaceNotEnoughOrBuilder extends MessageLiteOrBuilder {
        String getFileName();

        ByteString getFileNameBytes();

        DeviceStatus getStatus();

        boolean hasStatus();
    }

    private PressCmd() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
