package com.heytap.wearable.lpa.proto;

import com.google.protobuf.Internal;

/* loaded from: classes7.dex */
public enum LPASyncProto$ReportProfileSatus implements Internal.EnumLite {
    REPORT_UNDEFINE(0),
    DOWNLOADING(1),
    INSTALLING(2),
    ACTIVATING(3),
    ACTIVATION_SUCCESS(4),
    DOWNLOAD_FAILURE(5),
    ACTIVATION_FAILURE(6),
    LOW_BATTERY(7),
    NETWORK_DISCONNCTED(8),
    LPA_SHOW_QRCODE(9),
    ALREADY_EXISTS_CARD(10),
    UNRECOGNIZED(-1);

    public static final int ACTIVATING_VALUE = 3;
    public static final int ACTIVATION_FAILURE_VALUE = 6;
    public static final int ACTIVATION_SUCCESS_VALUE = 4;
    public static final int ALREADY_EXISTS_CARD_VALUE = 10;
    public static final int DOWNLOADING_VALUE = 1;
    public static final int DOWNLOAD_FAILURE_VALUE = 5;
    public static final int INSTALLING_VALUE = 2;
    public static final int LOW_BATTERY_VALUE = 7;
    public static final int LPA_SHOW_QRCODE_VALUE = 9;
    public static final int NETWORK_DISCONNCTED_VALUE = 8;
    public static final int REPORT_UNDEFINE_VALUE = 0;
    private static final Internal.EnumLiteMap<LPASyncProto$ReportProfileSatus> internalValueMap = new Internal.EnumLiteMap<LPASyncProto$ReportProfileSatus>() { // from class: com.heytap.wearable.lpa.proto.LPASyncProto$ReportProfileSatus.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LPASyncProto$ReportProfileSatus findValueByNumber(int i) {
            return LPASyncProto$ReportProfileSatus.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return LPASyncProto$ReportProfileSatus.forNumber(i) != null;
        }
    }

    LPASyncProto$ReportProfileSatus(int i) {
        this.value = i;
    }

    public static LPASyncProto$ReportProfileSatus forNumber(int i) {
        switch (i) {
            case 0:
                return REPORT_UNDEFINE;
            case 1:
                return DOWNLOADING;
            case 2:
                return INSTALLING;
            case 3:
                return ACTIVATING;
            case 4:
                return ACTIVATION_SUCCESS;
            case 5:
                return DOWNLOAD_FAILURE;
            case 6:
                return ACTIVATION_FAILURE;
            case 7:
                return LOW_BATTERY;
            case 8:
                return NETWORK_DISCONNCTED;
            case 9:
                return LPA_SHOW_QRCODE;
            case 10:
                return ALREADY_EXISTS_CARD;
            default:
                return null;
        }
    }

    public static Internal.EnumLiteMap<LPASyncProto$ReportProfileSatus> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static LPASyncProto$ReportProfileSatus valueOf(int i) {
        return forNumber(i);
    }
}
