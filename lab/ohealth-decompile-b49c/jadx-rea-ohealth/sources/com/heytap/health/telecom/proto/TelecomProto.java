package com.heytap.health.telecom.proto;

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

/* loaded from: classes11.dex */
public final class TelecomProto {

    /* renamed from: com.heytap.health.telecom.proto.TelecomProto$1, reason: invalid class name */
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

    public enum HfpCmdId implements Internal.EnumLite {
        CMD_ID_HFP_UNDEFINE(0),
        CMD_ID_HFP_PHONE_CALL_CHANGE_STATUS(1),
        CMD_ID_HFP_WATCH_CALL_CHANGE_STATUS(2),
        CMD_ID_HFP_CONTROL_PHONE_PLACE_CALL(3),
        CMD_ID_HFP_PHONE_SIM_STATE_CHANGE(6),
        UNRECOGNIZED(-1);

        public static final int CMD_ID_HFP_CONTROL_PHONE_PLACE_CALL_VALUE = 3;
        public static final int CMD_ID_HFP_PHONE_CALL_CHANGE_STATUS_VALUE = 1;
        public static final int CMD_ID_HFP_PHONE_SIM_STATE_CHANGE_VALUE = 6;
        public static final int CMD_ID_HFP_UNDEFINE_VALUE = 0;
        public static final int CMD_ID_HFP_WATCH_CALL_CHANGE_STATUS_VALUE = 2;
        private static final Internal.EnumLiteMap<HfpCmdId> internalValueMap = new Internal.EnumLiteMap<HfpCmdId>() { // from class: com.heytap.health.telecom.proto.TelecomProto.HfpCmdId.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public HfpCmdId findValueByNumber(int i) {
                return HfpCmdId.forNumber(i);
            }
        };
        private final int value;

        public static final class HfpCmdIdVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new HfpCmdIdVerifier();

            private HfpCmdIdVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return HfpCmdId.forNumber(i) != null;
            }
        }

        HfpCmdId(int i) {
            this.value = i;
        }

        public static HfpCmdId forNumber(int i) {
            if (i == 0) {
                return CMD_ID_HFP_UNDEFINE;
            }
            if (i == 1) {
                return CMD_ID_HFP_PHONE_CALL_CHANGE_STATUS;
            }
            if (i == 2) {
                return CMD_ID_HFP_WATCH_CALL_CHANGE_STATUS;
            }
            if (i == 3) {
                return CMD_ID_HFP_CONTROL_PHONE_PLACE_CALL;
            }
            if (i != 6) {
                return null;
            }
            return CMD_ID_HFP_PHONE_SIM_STATE_CHANGE;
        }

        public static Internal.EnumLiteMap<HfpCmdId> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return HfpCmdIdVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static HfpCmdId valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum HfpServiceId implements Internal.EnumLite {
        SERVICE_ID_HFP_UNDEFINE(0),
        SERVICE_ID_HFP_EXTEND(6),
        UNRECOGNIZED(-1);

        public static final int SERVICE_ID_HFP_EXTEND_VALUE = 6;
        public static final int SERVICE_ID_HFP_UNDEFINE_VALUE = 0;
        private static final Internal.EnumLiteMap<HfpServiceId> internalValueMap = new Internal.EnumLiteMap<HfpServiceId>() { // from class: com.heytap.health.telecom.proto.TelecomProto.HfpServiceId.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public HfpServiceId findValueByNumber(int i) {
                return HfpServiceId.forNumber(i);
            }
        };
        private final int value;

        public static final class HfpServiceIdVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new HfpServiceIdVerifier();

            private HfpServiceIdVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return HfpServiceId.forNumber(i) != null;
            }
        }

        HfpServiceId(int i) {
            this.value = i;
        }

        public static HfpServiceId forNumber(int i) {
            if (i == 0) {
                return SERVICE_ID_HFP_UNDEFINE;
            }
            if (i != 6) {
                return null;
            }
            return SERVICE_ID_HFP_EXTEND;
        }

        public static Internal.EnumLiteMap<HfpServiceId> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return HfpServiceIdVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static HfpServiceId valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class PhoneCallChange extends GeneratedMessageLite<PhoneCallChange, Builder> implements PhoneCallChangeOrBuilder {
        public static final int CALLREMOTENUMBER_FIELD_NUMBER = 2;
        public static final int CALLSLOTICCID_FIELD_NUMBER = 5;
        public static final int CALLSLOTID_FIELD_NUMBER = 3;
        public static final int CALLSLOTIMSI_FIELD_NUMBER = 6;
        public static final int CALLSLOTNUMBER_FIELD_NUMBER = 7;
        public static final int CALLSLOTSUBID_FIELD_NUMBER = 4;
        public static final int CANSMSREJECT_FIELD_NUMBER = 12;
        public static final int CHANGESTATUS_FIELD_NUMBER = 1;
        private static final PhoneCallChange DEFAULT_INSTANCE;
        public static final int DISCONNECTCAUSE_FIELD_NUMBER = 8;
        public static final int DISPLAYNAME_FIELD_NUMBER = 10;
        public static final int ISCONTACTCALL_FIELD_NUMBER = 9;
        public static final int MUTE_FIELD_NUMBER = 11;
        private static volatile Parser<PhoneCallChange> PARSER = null;
        public static final int PRIMARY_FIELD_NUMBER = 13;
        private int callSlotId_;
        private int callSlotSubId_;
        private boolean canSmsReject_;
        private int changeStatus_;
        private int disconnectCause_;
        private boolean isContactCall_;
        private boolean mute_;
        private boolean primary_;
        private String callRemoteNumber_ = "";
        private String callSlotIccId_ = "";
        private String callSlotImsi_ = "";
        private String callSlotNumber_ = "";
        private String displayName_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<PhoneCallChange, Builder> implements PhoneCallChangeOrBuilder {
            public Builder clearCallRemoteNumber() {
                copyOnWrite();
                ((PhoneCallChange) this.instance).clearCallRemoteNumber();
                return this;
            }

            public Builder clearCallSlotIccId() {
                copyOnWrite();
                ((PhoneCallChange) this.instance).clearCallSlotIccId();
                return this;
            }

            public Builder clearCallSlotId() {
                copyOnWrite();
                ((PhoneCallChange) this.instance).clearCallSlotId();
                return this;
            }

            public Builder clearCallSlotImsi() {
                copyOnWrite();
                ((PhoneCallChange) this.instance).clearCallSlotImsi();
                return this;
            }

            public Builder clearCallSlotNumber() {
                copyOnWrite();
                ((PhoneCallChange) this.instance).clearCallSlotNumber();
                return this;
            }

            public Builder clearCallSlotSubId() {
                copyOnWrite();
                ((PhoneCallChange) this.instance).clearCallSlotSubId();
                return this;
            }

            public Builder clearCanSmsReject() {
                copyOnWrite();
                ((PhoneCallChange) this.instance).clearCanSmsReject();
                return this;
            }

            public Builder clearChangeStatus() {
                copyOnWrite();
                ((PhoneCallChange) this.instance).clearChangeStatus();
                return this;
            }

            public Builder clearDisconnectCause() {
                copyOnWrite();
                ((PhoneCallChange) this.instance).clearDisconnectCause();
                return this;
            }

            public Builder clearDisplayName() {
                copyOnWrite();
                ((PhoneCallChange) this.instance).clearDisplayName();
                return this;
            }

            public Builder clearIsContactCall() {
                copyOnWrite();
                ((PhoneCallChange) this.instance).clearIsContactCall();
                return this;
            }

            public Builder clearMute() {
                copyOnWrite();
                ((PhoneCallChange) this.instance).clearMute();
                return this;
            }

            public Builder clearPrimary() {
                copyOnWrite();
                ((PhoneCallChange) this.instance).clearPrimary();
                return this;
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
            public String getCallRemoteNumber() {
                return ((PhoneCallChange) this.instance).getCallRemoteNumber();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
            public ByteString getCallRemoteNumberBytes() {
                return ((PhoneCallChange) this.instance).getCallRemoteNumberBytes();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
            public String getCallSlotIccId() {
                return ((PhoneCallChange) this.instance).getCallSlotIccId();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
            public ByteString getCallSlotIccIdBytes() {
                return ((PhoneCallChange) this.instance).getCallSlotIccIdBytes();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
            public int getCallSlotId() {
                return ((PhoneCallChange) this.instance).getCallSlotId();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
            public String getCallSlotImsi() {
                return ((PhoneCallChange) this.instance).getCallSlotImsi();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
            public ByteString getCallSlotImsiBytes() {
                return ((PhoneCallChange) this.instance).getCallSlotImsiBytes();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
            public String getCallSlotNumber() {
                return ((PhoneCallChange) this.instance).getCallSlotNumber();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
            public ByteString getCallSlotNumberBytes() {
                return ((PhoneCallChange) this.instance).getCallSlotNumberBytes();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
            public int getCallSlotSubId() {
                return ((PhoneCallChange) this.instance).getCallSlotSubId();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
            public boolean getCanSmsReject() {
                return ((PhoneCallChange) this.instance).getCanSmsReject();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
            public int getChangeStatus() {
                return ((PhoneCallChange) this.instance).getChangeStatus();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
            public int getDisconnectCause() {
                return ((PhoneCallChange) this.instance).getDisconnectCause();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
            public String getDisplayName() {
                return ((PhoneCallChange) this.instance).getDisplayName();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
            public ByteString getDisplayNameBytes() {
                return ((PhoneCallChange) this.instance).getDisplayNameBytes();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
            public boolean getIsContactCall() {
                return ((PhoneCallChange) this.instance).getIsContactCall();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
            public boolean getMute() {
                return ((PhoneCallChange) this.instance).getMute();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
            public boolean getPrimary() {
                return ((PhoneCallChange) this.instance).getPrimary();
            }

            public Builder setCallRemoteNumber(String str) {
                copyOnWrite();
                ((PhoneCallChange) this.instance).setCallRemoteNumber(str);
                return this;
            }

            public Builder setCallRemoteNumberBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PhoneCallChange) this.instance).setCallRemoteNumberBytes(byteString);
                return this;
            }

            public Builder setCallSlotIccId(String str) {
                copyOnWrite();
                ((PhoneCallChange) this.instance).setCallSlotIccId(str);
                return this;
            }

            public Builder setCallSlotIccIdBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PhoneCallChange) this.instance).setCallSlotIccIdBytes(byteString);
                return this;
            }

            public Builder setCallSlotId(int i) {
                copyOnWrite();
                ((PhoneCallChange) this.instance).setCallSlotId(i);
                return this;
            }

            public Builder setCallSlotImsi(String str) {
                copyOnWrite();
                ((PhoneCallChange) this.instance).setCallSlotImsi(str);
                return this;
            }

            public Builder setCallSlotImsiBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PhoneCallChange) this.instance).setCallSlotImsiBytes(byteString);
                return this;
            }

            public Builder setCallSlotNumber(String str) {
                copyOnWrite();
                ((PhoneCallChange) this.instance).setCallSlotNumber(str);
                return this;
            }

            public Builder setCallSlotNumberBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PhoneCallChange) this.instance).setCallSlotNumberBytes(byteString);
                return this;
            }

            public Builder setCallSlotSubId(int i) {
                copyOnWrite();
                ((PhoneCallChange) this.instance).setCallSlotSubId(i);
                return this;
            }

            public Builder setCanSmsReject(boolean z) {
                copyOnWrite();
                ((PhoneCallChange) this.instance).setCanSmsReject(z);
                return this;
            }

            public Builder setChangeStatus(int i) {
                copyOnWrite();
                ((PhoneCallChange) this.instance).setChangeStatus(i);
                return this;
            }

            public Builder setDisconnectCause(int i) {
                copyOnWrite();
                ((PhoneCallChange) this.instance).setDisconnectCause(i);
                return this;
            }

            public Builder setDisplayName(String str) {
                copyOnWrite();
                ((PhoneCallChange) this.instance).setDisplayName(str);
                return this;
            }

            public Builder setDisplayNameBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PhoneCallChange) this.instance).setDisplayNameBytes(byteString);
                return this;
            }

            public Builder setIsContactCall(boolean z) {
                copyOnWrite();
                ((PhoneCallChange) this.instance).setIsContactCall(z);
                return this;
            }

            public Builder setMute(boolean z) {
                copyOnWrite();
                ((PhoneCallChange) this.instance).setMute(z);
                return this;
            }

            public Builder setPrimary(boolean z) {
                copyOnWrite();
                ((PhoneCallChange) this.instance).setPrimary(z);
                return this;
            }

            private Builder() {
                super(PhoneCallChange.DEFAULT_INSTANCE);
            }
        }

        static {
            PhoneCallChange phoneCallChange = new PhoneCallChange();
            DEFAULT_INSTANCE = phoneCallChange;
            GeneratedMessageLite.registerDefaultInstance(PhoneCallChange.class, phoneCallChange);
        }

        private PhoneCallChange() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCallRemoteNumber() {
            this.callRemoteNumber_ = getDefaultInstance().getCallRemoteNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCallSlotIccId() {
            this.callSlotIccId_ = getDefaultInstance().getCallSlotIccId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCallSlotId() {
            this.callSlotId_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCallSlotImsi() {
            this.callSlotImsi_ = getDefaultInstance().getCallSlotImsi();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCallSlotNumber() {
            this.callSlotNumber_ = getDefaultInstance().getCallSlotNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCallSlotSubId() {
            this.callSlotSubId_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCanSmsReject() {
            this.canSmsReject_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearChangeStatus() {
            this.changeStatus_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDisconnectCause() {
            this.disconnectCause_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDisplayName() {
            this.displayName_ = getDefaultInstance().getDisplayName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsContactCall() {
            this.isContactCall_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMute() {
            this.mute_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPrimary() {
            this.primary_ = false;
        }

        public static PhoneCallChange getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static PhoneCallChange parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PhoneCallChange) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PhoneCallChange parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PhoneCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<PhoneCallChange> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallRemoteNumber(String str) {
            str.getClass();
            this.callRemoteNumber_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallRemoteNumberBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.callRemoteNumber_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallSlotIccId(String str) {
            str.getClass();
            this.callSlotIccId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallSlotIccIdBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.callSlotIccId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallSlotId(int i) {
            this.callSlotId_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallSlotImsi(String str) {
            str.getClass();
            this.callSlotImsi_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallSlotImsiBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.callSlotImsi_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallSlotNumber(String str) {
            str.getClass();
            this.callSlotNumber_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallSlotNumberBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.callSlotNumber_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallSlotSubId(int i) {
            this.callSlotSubId_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCanSmsReject(boolean z) {
            this.canSmsReject_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChangeStatus(int i) {
            this.changeStatus_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDisconnectCause(int i) {
            this.disconnectCause_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDisplayName(String str) {
            str.getClass();
            this.displayName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDisplayNameBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.displayName_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsContactCall(boolean z) {
            this.isContactCall_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMute(boolean z) {
            this.mute_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPrimary(boolean z) {
            this.primary_ = z;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new PhoneCallChange();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\r\u0000\u0000\u0001\r\r\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003\u0004\u0004\u0004\u0005Ȉ\u0006Ȉ\u0007Ȉ\b\u0004\t\u0007\nȈ\u000b\u0007\f\u0007\r\u0007", new Object[]{"changeStatus_", "callRemoteNumber_", "callSlotId_", "callSlotSubId_", "callSlotIccId_", "callSlotImsi_", "callSlotNumber_", "disconnectCause_", "isContactCall_", "displayName_", "mute_", "canSmsReject_", "primary_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PhoneCallChange> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (PhoneCallChange.class) {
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

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
        public String getCallRemoteNumber() {
            return this.callRemoteNumber_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
        public ByteString getCallRemoteNumberBytes() {
            return ByteString.copyFromUtf8(this.callRemoteNumber_);
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
        public String getCallSlotIccId() {
            return this.callSlotIccId_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
        public ByteString getCallSlotIccIdBytes() {
            return ByteString.copyFromUtf8(this.callSlotIccId_);
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
        public int getCallSlotId() {
            return this.callSlotId_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
        public String getCallSlotImsi() {
            return this.callSlotImsi_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
        public ByteString getCallSlotImsiBytes() {
            return ByteString.copyFromUtf8(this.callSlotImsi_);
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
        public String getCallSlotNumber() {
            return this.callSlotNumber_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
        public ByteString getCallSlotNumberBytes() {
            return ByteString.copyFromUtf8(this.callSlotNumber_);
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
        public int getCallSlotSubId() {
            return this.callSlotSubId_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
        public boolean getCanSmsReject() {
            return this.canSmsReject_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
        public int getChangeStatus() {
            return this.changeStatus_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
        public int getDisconnectCause() {
            return this.disconnectCause_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
        public String getDisplayName() {
            return this.displayName_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
        public ByteString getDisplayNameBytes() {
            return ByteString.copyFromUtf8(this.displayName_);
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
        public boolean getIsContactCall() {
            return this.isContactCall_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
        public boolean getMute() {
            return this.mute_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeOrBuilder
        public boolean getPrimary() {
            return this.primary_;
        }

        public static Builder newBuilder(PhoneCallChange phoneCallChange) {
            return DEFAULT_INSTANCE.createBuilder(phoneCallChange);
        }

        public static PhoneCallChange parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PhoneCallChange) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PhoneCallChange parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PhoneCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PhoneCallChange parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PhoneCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PhoneCallChange parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PhoneCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PhoneCallChange parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PhoneCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PhoneCallChange parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PhoneCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PhoneCallChange parseFrom(InputStream inputStream) throws IOException {
            return (PhoneCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PhoneCallChange parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PhoneCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PhoneCallChange parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PhoneCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PhoneCallChange parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PhoneCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface PhoneCallChangeOrBuilder extends MessageLiteOrBuilder {
        String getCallRemoteNumber();

        ByteString getCallRemoteNumberBytes();

        String getCallSlotIccId();

        ByteString getCallSlotIccIdBytes();

        int getCallSlotId();

        String getCallSlotImsi();

        ByteString getCallSlotImsiBytes();

        String getCallSlotNumber();

        ByteString getCallSlotNumberBytes();

        int getCallSlotSubId();

        boolean getCanSmsReject();

        int getChangeStatus();

        int getDisconnectCause();

        String getDisplayName();

        ByteString getDisplayNameBytes();

        boolean getIsContactCall();

        boolean getMute();

        boolean getPrimary();
    }

    public enum PhoneCallChangeStatus implements Internal.EnumLite {
        PCCS_UNDEFINE(0),
        PCCS_STATUS_01(1),
        PCCS_STATUS_02(2),
        PCCS_STATUS_03(3),
        PCCS_STATUS_04(4),
        PCCS_STATUS_05(5),
        PCCS_STATUS_06(6),
        PCCS_STATUS_07(7),
        PCCS_STATUS_08(8),
        PCCS_STATUS_09(9),
        PCCS_STATUS_10(10),
        PCCS_STATUS_11(11),
        PCCS_STATUS_12(12),
        UNRECOGNIZED(-1);

        public static final int PCCS_STATUS_01_VALUE = 1;
        public static final int PCCS_STATUS_02_VALUE = 2;
        public static final int PCCS_STATUS_03_VALUE = 3;
        public static final int PCCS_STATUS_04_VALUE = 4;
        public static final int PCCS_STATUS_05_VALUE = 5;
        public static final int PCCS_STATUS_06_VALUE = 6;
        public static final int PCCS_STATUS_07_VALUE = 7;
        public static final int PCCS_STATUS_08_VALUE = 8;
        public static final int PCCS_STATUS_09_VALUE = 9;
        public static final int PCCS_STATUS_10_VALUE = 10;
        public static final int PCCS_STATUS_11_VALUE = 11;
        public static final int PCCS_STATUS_12_VALUE = 12;
        public static final int PCCS_UNDEFINE_VALUE = 0;
        private static final Internal.EnumLiteMap<PhoneCallChangeStatus> internalValueMap = new Internal.EnumLiteMap<PhoneCallChangeStatus>() { // from class: com.heytap.health.telecom.proto.TelecomProto.PhoneCallChangeStatus.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public PhoneCallChangeStatus findValueByNumber(int i) {
                return PhoneCallChangeStatus.forNumber(i);
            }
        };
        private final int value;

        public static final class PhoneCallChangeStatusVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new PhoneCallChangeStatusVerifier();

            private PhoneCallChangeStatusVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return PhoneCallChangeStatus.forNumber(i) != null;
            }
        }

        PhoneCallChangeStatus(int i) {
            this.value = i;
        }

        public static PhoneCallChangeStatus forNumber(int i) {
            switch (i) {
                case 0:
                    return PCCS_UNDEFINE;
                case 1:
                    return PCCS_STATUS_01;
                case 2:
                    return PCCS_STATUS_02;
                case 3:
                    return PCCS_STATUS_03;
                case 4:
                    return PCCS_STATUS_04;
                case 5:
                    return PCCS_STATUS_05;
                case 6:
                    return PCCS_STATUS_06;
                case 7:
                    return PCCS_STATUS_07;
                case 8:
                    return PCCS_STATUS_08;
                case 9:
                    return PCCS_STATUS_09;
                case 10:
                    return PCCS_STATUS_10;
                case 11:
                    return PCCS_STATUS_11;
                case 12:
                    return PCCS_STATUS_12;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<PhoneCallChangeStatus> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return PhoneCallChangeStatusVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static PhoneCallChangeStatus valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class PhoneSimStateChange extends GeneratedMessageLite<PhoneSimStateChange, Builder> implements PhoneSimStateChangeOrBuilder {
        private static final PhoneSimStateChange DEFAULT_INSTANCE;
        public static final int ISDEFAULTCALLCARD_FIELD_NUMBER = 6;
        private static volatile Parser<PhoneSimStateChange> PARSER = null;
        public static final int SLOTICCID_FIELD_NUMBER = 3;
        public static final int SLOTID_FIELD_NUMBER = 1;
        public static final int SLOTIMSI_FIELD_NUMBER = 4;
        public static final int SLOTSIMSTATE_FIELD_NUMBER = 5;
        public static final int SLOTSUBID_FIELD_NUMBER = 2;
        private boolean isDefaultCallCard_;
        private int slotId_;
        private int slotSimState_;
        private int slotSubId_;
        private String slotIccId_ = "";
        private String slotImsi_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<PhoneSimStateChange, Builder> implements PhoneSimStateChangeOrBuilder {
            public Builder clearIsDefaultCallCard() {
                copyOnWrite();
                ((PhoneSimStateChange) this.instance).clearIsDefaultCallCard();
                return this;
            }

            public Builder clearSlotIccId() {
                copyOnWrite();
                ((PhoneSimStateChange) this.instance).clearSlotIccId();
                return this;
            }

            public Builder clearSlotId() {
                copyOnWrite();
                ((PhoneSimStateChange) this.instance).clearSlotId();
                return this;
            }

            public Builder clearSlotImsi() {
                copyOnWrite();
                ((PhoneSimStateChange) this.instance).clearSlotImsi();
                return this;
            }

            public Builder clearSlotSimState() {
                copyOnWrite();
                ((PhoneSimStateChange) this.instance).clearSlotSimState();
                return this;
            }

            public Builder clearSlotSubId() {
                copyOnWrite();
                ((PhoneSimStateChange) this.instance).clearSlotSubId();
                return this;
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeOrBuilder
            public boolean getIsDefaultCallCard() {
                return ((PhoneSimStateChange) this.instance).getIsDefaultCallCard();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeOrBuilder
            public String getSlotIccId() {
                return ((PhoneSimStateChange) this.instance).getSlotIccId();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeOrBuilder
            public ByteString getSlotIccIdBytes() {
                return ((PhoneSimStateChange) this.instance).getSlotIccIdBytes();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeOrBuilder
            public int getSlotId() {
                return ((PhoneSimStateChange) this.instance).getSlotId();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeOrBuilder
            public String getSlotImsi() {
                return ((PhoneSimStateChange) this.instance).getSlotImsi();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeOrBuilder
            public ByteString getSlotImsiBytes() {
                return ((PhoneSimStateChange) this.instance).getSlotImsiBytes();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeOrBuilder
            public int getSlotSimState() {
                return ((PhoneSimStateChange) this.instance).getSlotSimState();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeOrBuilder
            public int getSlotSubId() {
                return ((PhoneSimStateChange) this.instance).getSlotSubId();
            }

            public Builder setIsDefaultCallCard(boolean z) {
                copyOnWrite();
                ((PhoneSimStateChange) this.instance).setIsDefaultCallCard(z);
                return this;
            }

            public Builder setSlotIccId(String str) {
                copyOnWrite();
                ((PhoneSimStateChange) this.instance).setSlotIccId(str);
                return this;
            }

            public Builder setSlotIccIdBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PhoneSimStateChange) this.instance).setSlotIccIdBytes(byteString);
                return this;
            }

            public Builder setSlotId(int i) {
                copyOnWrite();
                ((PhoneSimStateChange) this.instance).setSlotId(i);
                return this;
            }

            public Builder setSlotImsi(String str) {
                copyOnWrite();
                ((PhoneSimStateChange) this.instance).setSlotImsi(str);
                return this;
            }

            public Builder setSlotImsiBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PhoneSimStateChange) this.instance).setSlotImsiBytes(byteString);
                return this;
            }

            public Builder setSlotSimState(int i) {
                copyOnWrite();
                ((PhoneSimStateChange) this.instance).setSlotSimState(i);
                return this;
            }

            public Builder setSlotSubId(int i) {
                copyOnWrite();
                ((PhoneSimStateChange) this.instance).setSlotSubId(i);
                return this;
            }

            private Builder() {
                super(PhoneSimStateChange.DEFAULT_INSTANCE);
            }
        }

        static {
            PhoneSimStateChange phoneSimStateChange = new PhoneSimStateChange();
            DEFAULT_INSTANCE = phoneSimStateChange;
            GeneratedMessageLite.registerDefaultInstance(PhoneSimStateChange.class, phoneSimStateChange);
        }

        private PhoneSimStateChange() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsDefaultCallCard() {
            this.isDefaultCallCard_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSlotIccId() {
            this.slotIccId_ = getDefaultInstance().getSlotIccId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSlotId() {
            this.slotId_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSlotImsi() {
            this.slotImsi_ = getDefaultInstance().getSlotImsi();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSlotSimState() {
            this.slotSimState_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSlotSubId() {
            this.slotSubId_ = 0;
        }

        public static PhoneSimStateChange getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static PhoneSimStateChange parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PhoneSimStateChange) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PhoneSimStateChange parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PhoneSimStateChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<PhoneSimStateChange> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsDefaultCallCard(boolean z) {
            this.isDefaultCallCard_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSlotIccId(String str) {
            str.getClass();
            this.slotIccId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSlotIccIdBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.slotIccId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSlotId(int i) {
            this.slotId_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSlotImsi(String str) {
            str.getClass();
            this.slotImsi_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSlotImsiBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.slotImsi_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSlotSimState(int i) {
            this.slotSimState_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSlotSubId(int i) {
            this.slotSubId_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new PhoneSimStateChange();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003Ȉ\u0004Ȉ\u0005\u0004\u0006\u0007", new Object[]{"slotId_", "slotSubId_", "slotIccId_", "slotImsi_", "slotSimState_", "isDefaultCallCard_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PhoneSimStateChange> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (PhoneSimStateChange.class) {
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

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeOrBuilder
        public boolean getIsDefaultCallCard() {
            return this.isDefaultCallCard_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeOrBuilder
        public String getSlotIccId() {
            return this.slotIccId_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeOrBuilder
        public ByteString getSlotIccIdBytes() {
            return ByteString.copyFromUtf8(this.slotIccId_);
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeOrBuilder
        public int getSlotId() {
            return this.slotId_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeOrBuilder
        public String getSlotImsi() {
            return this.slotImsi_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeOrBuilder
        public ByteString getSlotImsiBytes() {
            return ByteString.copyFromUtf8(this.slotImsi_);
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeOrBuilder
        public int getSlotSimState() {
            return this.slotSimState_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeOrBuilder
        public int getSlotSubId() {
            return this.slotSubId_;
        }

        public static Builder newBuilder(PhoneSimStateChange phoneSimStateChange) {
            return DEFAULT_INSTANCE.createBuilder(phoneSimStateChange);
        }

        public static PhoneSimStateChange parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PhoneSimStateChange) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PhoneSimStateChange parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PhoneSimStateChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PhoneSimStateChange parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PhoneSimStateChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PhoneSimStateChange parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PhoneSimStateChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PhoneSimStateChange parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PhoneSimStateChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PhoneSimStateChange parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PhoneSimStateChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PhoneSimStateChange parseFrom(InputStream inputStream) throws IOException {
            return (PhoneSimStateChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PhoneSimStateChange parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PhoneSimStateChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PhoneSimStateChange parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PhoneSimStateChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PhoneSimStateChange parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PhoneSimStateChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class PhoneSimStateChangeList extends GeneratedMessageLite<PhoneSimStateChangeList, Builder> implements PhoneSimStateChangeListOrBuilder {
        private static final PhoneSimStateChangeList DEFAULT_INSTANCE;
        public static final int LIST_FIELD_NUMBER = 1;
        private static volatile Parser<PhoneSimStateChangeList> PARSER = null;
        public static final int PRIMARY_FIELD_NUMBER = 2;
        private Internal.ProtobufList<PhoneSimStateChange> list_ = GeneratedMessageLite.emptyProtobufList();
        private boolean primary_;

        public static final class Builder extends GeneratedMessageLite.Builder<PhoneSimStateChangeList, Builder> implements PhoneSimStateChangeListOrBuilder {
            public Builder addAllList(Iterable<? extends PhoneSimStateChange> iterable) {
                copyOnWrite();
                ((PhoneSimStateChangeList) this.instance).addAllList(iterable);
                return this;
            }

            public Builder addList(PhoneSimStateChange phoneSimStateChange) {
                copyOnWrite();
                ((PhoneSimStateChangeList) this.instance).addList(phoneSimStateChange);
                return this;
            }

            public Builder clearList() {
                copyOnWrite();
                ((PhoneSimStateChangeList) this.instance).clearList();
                return this;
            }

            public Builder clearPrimary() {
                copyOnWrite();
                ((PhoneSimStateChangeList) this.instance).clearPrimary();
                return this;
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeListOrBuilder
            public PhoneSimStateChange getList(int i) {
                return ((PhoneSimStateChangeList) this.instance).getList(i);
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeListOrBuilder
            public int getListCount() {
                return ((PhoneSimStateChangeList) this.instance).getListCount();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeListOrBuilder
            public List<PhoneSimStateChange> getListList() {
                return Collections.unmodifiableList(((PhoneSimStateChangeList) this.instance).getListList());
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeListOrBuilder
            public boolean getPrimary() {
                return ((PhoneSimStateChangeList) this.instance).getPrimary();
            }

            public Builder removeList(int i) {
                copyOnWrite();
                ((PhoneSimStateChangeList) this.instance).removeList(i);
                return this;
            }

            public Builder setList(int i, PhoneSimStateChange phoneSimStateChange) {
                copyOnWrite();
                ((PhoneSimStateChangeList) this.instance).setList(i, phoneSimStateChange);
                return this;
            }

            public Builder setPrimary(boolean z) {
                copyOnWrite();
                ((PhoneSimStateChangeList) this.instance).setPrimary(z);
                return this;
            }

            private Builder() {
                super(PhoneSimStateChangeList.DEFAULT_INSTANCE);
            }

            public Builder addList(int i, PhoneSimStateChange phoneSimStateChange) {
                copyOnWrite();
                ((PhoneSimStateChangeList) this.instance).addList(i, phoneSimStateChange);
                return this;
            }

            public Builder setList(int i, PhoneSimStateChange.Builder builder) {
                copyOnWrite();
                ((PhoneSimStateChangeList) this.instance).setList(i, builder.build());
                return this;
            }

            public Builder addList(PhoneSimStateChange.Builder builder) {
                copyOnWrite();
                ((PhoneSimStateChangeList) this.instance).addList(builder.build());
                return this;
            }

            public Builder addList(int i, PhoneSimStateChange.Builder builder) {
                copyOnWrite();
                ((PhoneSimStateChangeList) this.instance).addList(i, builder.build());
                return this;
            }
        }

        static {
            PhoneSimStateChangeList phoneSimStateChangeList = new PhoneSimStateChangeList();
            DEFAULT_INSTANCE = phoneSimStateChangeList;
            GeneratedMessageLite.registerDefaultInstance(PhoneSimStateChangeList.class, phoneSimStateChangeList);
        }

        private PhoneSimStateChangeList() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllList(Iterable<? extends PhoneSimStateChange> iterable) {
            ensureListIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.list_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addList(PhoneSimStateChange phoneSimStateChange) {
            phoneSimStateChange.getClass();
            ensureListIsMutable();
            this.list_.add(phoneSimStateChange);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearList() {
            this.list_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPrimary() {
            this.primary_ = false;
        }

        private void ensureListIsMutable() {
            Internal.ProtobufList<PhoneSimStateChange> protobufList = this.list_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.list_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static PhoneSimStateChangeList getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static PhoneSimStateChangeList parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PhoneSimStateChangeList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PhoneSimStateChangeList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PhoneSimStateChangeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<PhoneSimStateChangeList> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeList(int i) {
            ensureListIsMutable();
            this.list_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setList(int i, PhoneSimStateChange phoneSimStateChange) {
            phoneSimStateChange.getClass();
            ensureListIsMutable();
            this.list_.set(i, phoneSimStateChange);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPrimary(boolean z) {
            this.primary_ = z;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new PhoneSimStateChangeList();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0007", new Object[]{"list_", PhoneSimStateChange.class, "primary_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PhoneSimStateChangeList> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (PhoneSimStateChangeList.class) {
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

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeListOrBuilder
        public PhoneSimStateChange getList(int i) {
            return this.list_.get(i);
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeListOrBuilder
        public int getListCount() {
            return this.list_.size();
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeListOrBuilder
        public List<PhoneSimStateChange> getListList() {
            return this.list_;
        }

        public PhoneSimStateChangeOrBuilder getListOrBuilder(int i) {
            return this.list_.get(i);
        }

        public List<? extends PhoneSimStateChangeOrBuilder> getListOrBuilderList() {
            return this.list_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PhoneSimStateChangeListOrBuilder
        public boolean getPrimary() {
            return this.primary_;
        }

        public static Builder newBuilder(PhoneSimStateChangeList phoneSimStateChangeList) {
            return DEFAULT_INSTANCE.createBuilder(phoneSimStateChangeList);
        }

        public static PhoneSimStateChangeList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PhoneSimStateChangeList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PhoneSimStateChangeList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PhoneSimStateChangeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PhoneSimStateChangeList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PhoneSimStateChangeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addList(int i, PhoneSimStateChange phoneSimStateChange) {
            phoneSimStateChange.getClass();
            ensureListIsMutable();
            this.list_.add(i, phoneSimStateChange);
        }

        public static PhoneSimStateChangeList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PhoneSimStateChangeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PhoneSimStateChangeList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PhoneSimStateChangeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PhoneSimStateChangeList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PhoneSimStateChangeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PhoneSimStateChangeList parseFrom(InputStream inputStream) throws IOException {
            return (PhoneSimStateChangeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PhoneSimStateChangeList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PhoneSimStateChangeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PhoneSimStateChangeList parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PhoneSimStateChangeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PhoneSimStateChangeList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PhoneSimStateChangeList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface PhoneSimStateChangeListOrBuilder extends MessageLiteOrBuilder {
        PhoneSimStateChange getList(int i);

        int getListCount();

        List<PhoneSimStateChange> getListList();

        boolean getPrimary();
    }

    public interface PhoneSimStateChangeOrBuilder extends MessageLiteOrBuilder {
        boolean getIsDefaultCallCard();

        String getSlotIccId();

        ByteString getSlotIccIdBytes();

        int getSlotId();

        String getSlotImsi();

        ByteString getSlotImsiBytes();

        int getSlotSimState();

        int getSlotSubId();
    }

    public static final class PlacePhoneCall extends GeneratedMessageLite<PlacePhoneCall, Builder> implements PlacePhoneCallOrBuilder {
        public static final int CALLLOCALCONTACT_FIELD_NUMBER = 7;
        public static final int CALLREMOTENUMBER_FIELD_NUMBER = 1;
        public static final int CALLSLOTICCID_FIELD_NUMBER = 4;
        public static final int CALLSLOTID_FIELD_NUMBER = 2;
        public static final int CALLSLOTIMSI_FIELD_NUMBER = 5;
        public static final int CALLSLOTNUMBER_FIELD_NUMBER = 6;
        public static final int CALLSLOTSUBID_FIELD_NUMBER = 3;
        private static final PlacePhoneCall DEFAULT_INSTANCE;
        private static volatile Parser<PlacePhoneCall> PARSER;
        private int callSlotId_;
        private int callSlotSubId_;
        private String callRemoteNumber_ = "";
        private String callSlotIccId_ = "";
        private String callSlotImsi_ = "";
        private String callSlotNumber_ = "";
        private String callLocalContact_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<PlacePhoneCall, Builder> implements PlacePhoneCallOrBuilder {
            public Builder clearCallLocalContact() {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).clearCallLocalContact();
                return this;
            }

            public Builder clearCallRemoteNumber() {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).clearCallRemoteNumber();
                return this;
            }

            public Builder clearCallSlotIccId() {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).clearCallSlotIccId();
                return this;
            }

            public Builder clearCallSlotId() {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).clearCallSlotId();
                return this;
            }

            public Builder clearCallSlotImsi() {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).clearCallSlotImsi();
                return this;
            }

            public Builder clearCallSlotNumber() {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).clearCallSlotNumber();
                return this;
            }

            public Builder clearCallSlotSubId() {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).clearCallSlotSubId();
                return this;
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
            public String getCallLocalContact() {
                return ((PlacePhoneCall) this.instance).getCallLocalContact();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
            public ByteString getCallLocalContactBytes() {
                return ((PlacePhoneCall) this.instance).getCallLocalContactBytes();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
            public String getCallRemoteNumber() {
                return ((PlacePhoneCall) this.instance).getCallRemoteNumber();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
            public ByteString getCallRemoteNumberBytes() {
                return ((PlacePhoneCall) this.instance).getCallRemoteNumberBytes();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
            public String getCallSlotIccId() {
                return ((PlacePhoneCall) this.instance).getCallSlotIccId();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
            public ByteString getCallSlotIccIdBytes() {
                return ((PlacePhoneCall) this.instance).getCallSlotIccIdBytes();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
            public int getCallSlotId() {
                return ((PlacePhoneCall) this.instance).getCallSlotId();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
            public String getCallSlotImsi() {
                return ((PlacePhoneCall) this.instance).getCallSlotImsi();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
            public ByteString getCallSlotImsiBytes() {
                return ((PlacePhoneCall) this.instance).getCallSlotImsiBytes();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
            public String getCallSlotNumber() {
                return ((PlacePhoneCall) this.instance).getCallSlotNumber();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
            public ByteString getCallSlotNumberBytes() {
                return ((PlacePhoneCall) this.instance).getCallSlotNumberBytes();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
            public int getCallSlotSubId() {
                return ((PlacePhoneCall) this.instance).getCallSlotSubId();
            }

            public Builder setCallLocalContact(String str) {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).setCallLocalContact(str);
                return this;
            }

            public Builder setCallLocalContactBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).setCallLocalContactBytes(byteString);
                return this;
            }

            public Builder setCallRemoteNumber(String str) {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).setCallRemoteNumber(str);
                return this;
            }

            public Builder setCallRemoteNumberBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).setCallRemoteNumberBytes(byteString);
                return this;
            }

            public Builder setCallSlotIccId(String str) {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).setCallSlotIccId(str);
                return this;
            }

            public Builder setCallSlotIccIdBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).setCallSlotIccIdBytes(byteString);
                return this;
            }

            public Builder setCallSlotId(int i) {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).setCallSlotId(i);
                return this;
            }

            public Builder setCallSlotImsi(String str) {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).setCallSlotImsi(str);
                return this;
            }

            public Builder setCallSlotImsiBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).setCallSlotImsiBytes(byteString);
                return this;
            }

            public Builder setCallSlotNumber(String str) {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).setCallSlotNumber(str);
                return this;
            }

            public Builder setCallSlotNumberBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).setCallSlotNumberBytes(byteString);
                return this;
            }

            public Builder setCallSlotSubId(int i) {
                copyOnWrite();
                ((PlacePhoneCall) this.instance).setCallSlotSubId(i);
                return this;
            }

            private Builder() {
                super(PlacePhoneCall.DEFAULT_INSTANCE);
            }
        }

        static {
            PlacePhoneCall placePhoneCall = new PlacePhoneCall();
            DEFAULT_INSTANCE = placePhoneCall;
            GeneratedMessageLite.registerDefaultInstance(PlacePhoneCall.class, placePhoneCall);
        }

        private PlacePhoneCall() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCallLocalContact() {
            this.callLocalContact_ = getDefaultInstance().getCallLocalContact();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCallRemoteNumber() {
            this.callRemoteNumber_ = getDefaultInstance().getCallRemoteNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCallSlotIccId() {
            this.callSlotIccId_ = getDefaultInstance().getCallSlotIccId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCallSlotId() {
            this.callSlotId_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCallSlotImsi() {
            this.callSlotImsi_ = getDefaultInstance().getCallSlotImsi();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCallSlotNumber() {
            this.callSlotNumber_ = getDefaultInstance().getCallSlotNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCallSlotSubId() {
            this.callSlotSubId_ = 0;
        }

        public static PlacePhoneCall getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static PlacePhoneCall parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PlacePhoneCall) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PlacePhoneCall parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PlacePhoneCall) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<PlacePhoneCall> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallLocalContact(String str) {
            str.getClass();
            this.callLocalContact_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallLocalContactBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.callLocalContact_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallRemoteNumber(String str) {
            str.getClass();
            this.callRemoteNumber_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallRemoteNumberBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.callRemoteNumber_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallSlotIccId(String str) {
            str.getClass();
            this.callSlotIccId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallSlotIccIdBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.callSlotIccId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallSlotId(int i) {
            this.callSlotId_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallSlotImsi(String str) {
            str.getClass();
            this.callSlotImsi_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallSlotImsiBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.callSlotImsi_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallSlotNumber(String str) {
            str.getClass();
            this.callSlotNumber_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallSlotNumberBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.callSlotNumber_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallSlotSubId(int i) {
            this.callSlotSubId_ = i;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new PlacePhoneCall();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\u0004\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ", new Object[]{"callRemoteNumber_", "callSlotId_", "callSlotSubId_", "callSlotIccId_", "callSlotImsi_", "callSlotNumber_", "callLocalContact_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PlacePhoneCall> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (PlacePhoneCall.class) {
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

        @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
        public String getCallLocalContact() {
            return this.callLocalContact_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
        public ByteString getCallLocalContactBytes() {
            return ByteString.copyFromUtf8(this.callLocalContact_);
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
        public String getCallRemoteNumber() {
            return this.callRemoteNumber_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
        public ByteString getCallRemoteNumberBytes() {
            return ByteString.copyFromUtf8(this.callRemoteNumber_);
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
        public String getCallSlotIccId() {
            return this.callSlotIccId_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
        public ByteString getCallSlotIccIdBytes() {
            return ByteString.copyFromUtf8(this.callSlotIccId_);
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
        public int getCallSlotId() {
            return this.callSlotId_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
        public String getCallSlotImsi() {
            return this.callSlotImsi_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
        public ByteString getCallSlotImsiBytes() {
            return ByteString.copyFromUtf8(this.callSlotImsi_);
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
        public String getCallSlotNumber() {
            return this.callSlotNumber_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
        public ByteString getCallSlotNumberBytes() {
            return ByteString.copyFromUtf8(this.callSlotNumber_);
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.PlacePhoneCallOrBuilder
        public int getCallSlotSubId() {
            return this.callSlotSubId_;
        }

        public static Builder newBuilder(PlacePhoneCall placePhoneCall) {
            return DEFAULT_INSTANCE.createBuilder(placePhoneCall);
        }

        public static PlacePhoneCall parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PlacePhoneCall) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PlacePhoneCall parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PlacePhoneCall) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PlacePhoneCall parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PlacePhoneCall) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PlacePhoneCall parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PlacePhoneCall) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PlacePhoneCall parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PlacePhoneCall) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PlacePhoneCall parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PlacePhoneCall) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PlacePhoneCall parseFrom(InputStream inputStream) throws IOException {
            return (PlacePhoneCall) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PlacePhoneCall parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PlacePhoneCall) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PlacePhoneCall parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PlacePhoneCall) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PlacePhoneCall parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PlacePhoneCall) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface PlacePhoneCallOrBuilder extends MessageLiteOrBuilder {
        String getCallLocalContact();

        ByteString getCallLocalContactBytes();

        String getCallRemoteNumber();

        ByteString getCallRemoteNumberBytes();

        String getCallSlotIccId();

        ByteString getCallSlotIccIdBytes();

        int getCallSlotId();

        String getCallSlotImsi();

        ByteString getCallSlotImsiBytes();

        String getCallSlotNumber();

        ByteString getCallSlotNumberBytes();

        int getCallSlotSubId();
    }

    public static final class WatchCallChange extends GeneratedMessageLite<WatchCallChange, Builder> implements WatchCallChangeOrBuilder {
        public static final int CALLREMOTENUMBER_FIELD_NUMBER = 2;
        public static final int CHANGESTATUS_FIELD_NUMBER = 1;
        private static final WatchCallChange DEFAULT_INSTANCE;
        public static final int MUTE_FIELD_NUMBER = 3;
        private static volatile Parser<WatchCallChange> PARSER;
        private String callRemoteNumber_ = "";
        private int changeStatus_;
        private boolean mute_;

        public static final class Builder extends GeneratedMessageLite.Builder<WatchCallChange, Builder> implements WatchCallChangeOrBuilder {
            public Builder clearCallRemoteNumber() {
                copyOnWrite();
                ((WatchCallChange) this.instance).clearCallRemoteNumber();
                return this;
            }

            public Builder clearChangeStatus() {
                copyOnWrite();
                ((WatchCallChange) this.instance).clearChangeStatus();
                return this;
            }

            public Builder clearMute() {
                copyOnWrite();
                ((WatchCallChange) this.instance).clearMute();
                return this;
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.WatchCallChangeOrBuilder
            public String getCallRemoteNumber() {
                return ((WatchCallChange) this.instance).getCallRemoteNumber();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.WatchCallChangeOrBuilder
            public ByteString getCallRemoteNumberBytes() {
                return ((WatchCallChange) this.instance).getCallRemoteNumberBytes();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.WatchCallChangeOrBuilder
            public int getChangeStatus() {
                return ((WatchCallChange) this.instance).getChangeStatus();
            }

            @Override // com.heytap.health.telecom.proto.TelecomProto.WatchCallChangeOrBuilder
            public boolean getMute() {
                return ((WatchCallChange) this.instance).getMute();
            }

            public Builder setCallRemoteNumber(String str) {
                copyOnWrite();
                ((WatchCallChange) this.instance).setCallRemoteNumber(str);
                return this;
            }

            public Builder setCallRemoteNumberBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((WatchCallChange) this.instance).setCallRemoteNumberBytes(byteString);
                return this;
            }

            public Builder setChangeStatus(int i) {
                copyOnWrite();
                ((WatchCallChange) this.instance).setChangeStatus(i);
                return this;
            }

            public Builder setMute(boolean z) {
                copyOnWrite();
                ((WatchCallChange) this.instance).setMute(z);
                return this;
            }

            private Builder() {
                super(WatchCallChange.DEFAULT_INSTANCE);
            }
        }

        static {
            WatchCallChange watchCallChange = new WatchCallChange();
            DEFAULT_INSTANCE = watchCallChange;
            GeneratedMessageLite.registerDefaultInstance(WatchCallChange.class, watchCallChange);
        }

        private WatchCallChange() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCallRemoteNumber() {
            this.callRemoteNumber_ = getDefaultInstance().getCallRemoteNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearChangeStatus() {
            this.changeStatus_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMute() {
            this.mute_ = false;
        }

        public static WatchCallChange getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static WatchCallChange parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WatchCallChange) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchCallChange parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WatchCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WatchCallChange> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallRemoteNumber(String str) {
            str.getClass();
            this.callRemoteNumber_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallRemoteNumberBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.callRemoteNumber_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChangeStatus(int i) {
            this.changeStatus_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMute(boolean z) {
            this.mute_ = z;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new WatchCallChange();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003\u0007", new Object[]{"changeStatus_", "callRemoteNumber_", "mute_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WatchCallChange> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (WatchCallChange.class) {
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

        @Override // com.heytap.health.telecom.proto.TelecomProto.WatchCallChangeOrBuilder
        public String getCallRemoteNumber() {
            return this.callRemoteNumber_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.WatchCallChangeOrBuilder
        public ByteString getCallRemoteNumberBytes() {
            return ByteString.copyFromUtf8(this.callRemoteNumber_);
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.WatchCallChangeOrBuilder
        public int getChangeStatus() {
            return this.changeStatus_;
        }

        @Override // com.heytap.health.telecom.proto.TelecomProto.WatchCallChangeOrBuilder
        public boolean getMute() {
            return this.mute_;
        }

        public static Builder newBuilder(WatchCallChange watchCallChange) {
            return DEFAULT_INSTANCE.createBuilder(watchCallChange);
        }

        public static WatchCallChange parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchCallChange) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchCallChange parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WatchCallChange parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (WatchCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static WatchCallChange parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WatchCallChange parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WatchCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WatchCallChange parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (WatchCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WatchCallChange parseFrom(InputStream inputStream) throws IOException {
            return (WatchCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WatchCallChange parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WatchCallChange parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (WatchCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WatchCallChange parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (WatchCallChange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface WatchCallChangeOrBuilder extends MessageLiteOrBuilder {
        String getCallRemoteNumber();

        ByteString getCallRemoteNumberBytes();

        int getChangeStatus();

        boolean getMute();
    }

    public enum WatchCallChangeStatus implements Internal.EnumLite {
        WCCS_UNDEFINE(0),
        WCCS_STATUS_01(1),
        WCCS_STATUS_02(2),
        WCCS_STATUS_03(3),
        WCCS_STATUS_04(4),
        WCCS_STATUS_05(5),
        WCCS_STATUS_06(6),
        UNRECOGNIZED(-1);

        public static final int WCCS_STATUS_01_VALUE = 1;
        public static final int WCCS_STATUS_02_VALUE = 2;
        public static final int WCCS_STATUS_03_VALUE = 3;
        public static final int WCCS_STATUS_04_VALUE = 4;
        public static final int WCCS_STATUS_05_VALUE = 5;
        public static final int WCCS_STATUS_06_VALUE = 6;
        public static final int WCCS_UNDEFINE_VALUE = 0;
        private static final Internal.EnumLiteMap<WatchCallChangeStatus> internalValueMap = new Internal.EnumLiteMap<WatchCallChangeStatus>() { // from class: com.heytap.health.telecom.proto.TelecomProto.WatchCallChangeStatus.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public WatchCallChangeStatus findValueByNumber(int i) {
                return WatchCallChangeStatus.forNumber(i);
            }
        };
        private final int value;

        public static final class WatchCallChangeStatusVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new WatchCallChangeStatusVerifier();

            private WatchCallChangeStatusVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return WatchCallChangeStatus.forNumber(i) != null;
            }
        }

        WatchCallChangeStatus(int i) {
            this.value = i;
        }

        public static WatchCallChangeStatus forNumber(int i) {
            switch (i) {
                case 0:
                    return WCCS_UNDEFINE;
                case 1:
                    return WCCS_STATUS_01;
                case 2:
                    return WCCS_STATUS_02;
                case 3:
                    return WCCS_STATUS_03;
                case 4:
                    return WCCS_STATUS_04;
                case 5:
                    return WCCS_STATUS_05;
                case 6:
                    return WCCS_STATUS_06;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<WatchCallChangeStatus> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return WatchCallChangeStatusVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static WatchCallChangeStatus valueOf(int i) {
            return forNumber(i);
        }
    }

    private TelecomProto() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
