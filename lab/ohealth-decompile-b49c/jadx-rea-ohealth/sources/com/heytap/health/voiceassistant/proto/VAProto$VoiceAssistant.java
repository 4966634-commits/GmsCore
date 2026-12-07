package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.Internal;

/* loaded from: classes10.dex */
public enum VAProto$VoiceAssistant implements Internal.EnumLite {
    S_VA_DEFAULT(0),
    S_VA_ID(270),
    UNRECOGNIZED(-1);

    public static final int S_VA_DEFAULT_VALUE = 0;
    public static final int S_VA_ID_VALUE = 270;
    private static final Internal.EnumLiteMap<VAProto$VoiceAssistant> internalValueMap = new Internal.EnumLiteMap<VAProto$VoiceAssistant>() { // from class: com.heytap.health.voiceassistant.proto.VAProto$VoiceAssistant.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VAProto$VoiceAssistant findValueByNumber(int i) {
            return VAProto$VoiceAssistant.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return VAProto$VoiceAssistant.forNumber(i) != null;
        }
    }

    VAProto$VoiceAssistant(int i) {
        this.value = i;
    }

    public static VAProto$VoiceAssistant forNumber(int i) {
        if (i == 0) {
            return S_VA_DEFAULT;
        }
        if (i != 270) {
            return null;
        }
        return S_VA_ID;
    }

    public static Internal.EnumLiteMap<VAProto$VoiceAssistant> internalGetValueMap() {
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
    public static VAProto$VoiceAssistant valueOf(int i) {
        return forNumber(i);
    }
}
