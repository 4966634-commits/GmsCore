package com.oplus.pantaconnect.sdk.impl;

import com.oplus.pantaconnect.agents.InternalPayloadType;
import com.oplus.pantaconnect.agents.StrategyType;
import com.oplus.pantaconnect.sdk.connection.Payload;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryStrategy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0007\u001a\n\u0010\b\u001a\u00020\u0007*\u00020\u0006\u001a\n\u0010\t\u001a\u00020\n*\u00020\u000b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"KEY_RESPONSE_PARCEL_FILE_DESCRIPTOR", "", "KEY_SEND_PARCEL_FILE_DESCRIPTOR", "createConnectionClients", "Lcom/oplus/pantaconnect/sdk/impl/ConnectionClients;", "toInternalType", "Lcom/oplus/pantaconnect/agents/InternalPayloadType;", "Lcom/oplus/pantaconnect/sdk/connection/Payload$Type;", "toPayloadType", "toStrategyType", "Lcom/oplus/pantaconnect/agents/StrategyType;", "Lcom/oplus/pantaconnect/sdk/discovery/DiscoveryStrategy;", "core_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class ConnectionClientsImplKt {

    @NotNull
    private static final String KEY_RESPONSE_PARCEL_FILE_DESCRIPTOR = "parcel_file_descriptor";

    @NotNull
    private static final String KEY_SEND_PARCEL_FILE_DESCRIPTOR = "parcel_file_descriptor";

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[Payload.Type.values().length];
            try {
                iArr[Payload.Type.FILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Payload.Type.STREAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Payload.Type.BYTES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InternalPayloadType.values().length];
            try {
                iArr2[InternalPayloadType.FILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[InternalPayloadType.STREAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[InternalPayloadType.BYTES.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[DiscoveryStrategy.values().length];
            try {
                iArr3[DiscoveryStrategy.BLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[DiscoveryStrategy.NSD.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[DiscoveryStrategy.BASED_CONNECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[DiscoveryStrategy.RTC.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[DiscoveryStrategy.AUTO.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[DiscoveryStrategy.LAN.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[DiscoveryStrategy.NFC.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[DiscoveryStrategy.USB.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @NotNull
    public static final ConnectionClients createConnectionClients() {
        return new ConnectionClientsImpl(null, 0L, 3, null);
    }

    @NotNull
    public static final InternalPayloadType toInternalType(@NotNull Payload.Type type) {
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            return InternalPayloadType.FILE;
        }
        if (i == 2) {
            return InternalPayloadType.STREAM;
        }
        if (i == 3) {
            return InternalPayloadType.BYTES;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final Payload.Type toPayloadType(@NotNull InternalPayloadType internalPayloadType) {
        int i = WhenMappings.$EnumSwitchMapping$1[internalPayloadType.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? Payload.Type.BYTES : Payload.Type.BYTES : Payload.Type.STREAM : Payload.Type.FILE;
    }

    @NotNull
    public static final StrategyType toStrategyType(@NotNull DiscoveryStrategy discoveryStrategy) {
        switch (WhenMappings.$EnumSwitchMapping$2[discoveryStrategy.ordinal()]) {
            case 1:
                return StrategyType.BLE;
            case 2:
                return StrategyType.NSD;
            case 3:
                return StrategyType.BASED_CONNECT;
            case 4:
                return StrategyType.RTC;
            case 5:
                return StrategyType.AUTO;
            case 6:
                return StrategyType.LAN;
            case 7:
                return StrategyType.NFC;
            case 8:
                return StrategyType.USB_CONNECT;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
