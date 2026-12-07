package coconut;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ProtocolMessageEnum;
import com.oplus.aiunit.vision.u5q;

/* loaded from: classes9.dex */
public enum c implements ProtocolMessageEnum {
    SCAN_MODE_LOW_POWER(0),
    SCAN_MODE_BALANCED(1),
    SCAN_MODE_LOW_LATENCY(2),
    UNRECOGNIZED(-1);


    /* renamed from: coconut, reason: collision with root package name */
    public final int f44coconut;

    static {
        values();
    }

    c(int i) {
        this.f44coconut = i;
    }

    @Override // com.google.protobuf.ProtocolMessageEnum
    public final Descriptors.EnumDescriptor getDescriptorForType() {
        return u5q.m.getEnumTypes().get(0);
    }

    @Override // com.google.protobuf.ProtocolMessageEnum, com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f44coconut;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Override // com.google.protobuf.ProtocolMessageEnum
    public final Descriptors.EnumValueDescriptor getValueDescriptor() {
        if (this != UNRECOGNIZED) {
            return u5q.m.getEnumTypes().get(0).getValues().get(ordinal());
        }
        throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
    }
}
