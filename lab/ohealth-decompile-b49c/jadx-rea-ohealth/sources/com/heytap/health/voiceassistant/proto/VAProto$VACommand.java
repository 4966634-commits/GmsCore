package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.Internal;

/* loaded from: classes10.dex */
public enum VAProto$VACommand implements Internal.EnumLite {
    START_NEW_SESSION(0),
    SESSION_DATA(1),
    SESSION_ASR_RESULT(2),
    SESSION_NLP_RESULT(3),
    ENTER_BREENO(4),
    OUT_BREENO(5),
    BREENO_GREETING(6),
    BREENO_RECOMMEND(7),
    BREENO_SKILLLIST(8),
    BREENO_SKILL_DETAIL(9),
    UNRECOGNIZED(-1);

    public static final int BREENO_GREETING_VALUE = 6;
    public static final int BREENO_RECOMMEND_VALUE = 7;
    public static final int BREENO_SKILLLIST_VALUE = 8;
    public static final int BREENO_SKILL_DETAIL_VALUE = 9;
    public static final int ENTER_BREENO_VALUE = 4;
    public static final int OUT_BREENO_VALUE = 5;
    public static final int SESSION_ASR_RESULT_VALUE = 2;
    public static final int SESSION_DATA_VALUE = 1;
    public static final int SESSION_NLP_RESULT_VALUE = 3;
    public static final int START_NEW_SESSION_VALUE = 0;
    private static final Internal.EnumLiteMap<VAProto$VACommand> internalValueMap = new Internal.EnumLiteMap<VAProto$VACommand>() { // from class: com.heytap.health.voiceassistant.proto.VAProto$VACommand.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VAProto$VACommand findValueByNumber(int i) {
            return VAProto$VACommand.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return VAProto$VACommand.forNumber(i) != null;
        }
    }

    VAProto$VACommand(int i) {
        this.value = i;
    }

    public static VAProto$VACommand forNumber(int i) {
        switch (i) {
            case 0:
                return START_NEW_SESSION;
            case 1:
                return SESSION_DATA;
            case 2:
                return SESSION_ASR_RESULT;
            case 3:
                return SESSION_NLP_RESULT;
            case 4:
                return ENTER_BREENO;
            case 5:
                return OUT_BREENO;
            case 6:
                return BREENO_GREETING;
            case 7:
                return BREENO_RECOMMEND;
            case 8:
                return BREENO_SKILLLIST;
            case 9:
                return BREENO_SKILL_DETAIL;
            default:
                return null;
        }
    }

    public static Internal.EnumLiteMap<VAProto$VACommand> internalGetValueMap() {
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
    public static VAProto$VACommand valueOf(int i) {
        return forNumber(i);
    }
}
