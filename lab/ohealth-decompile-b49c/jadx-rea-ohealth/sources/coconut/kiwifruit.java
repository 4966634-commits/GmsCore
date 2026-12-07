package coconut;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ProtocolMessageEnum;
import com.oplus.aiunit.vision.u5q;

/* loaded from: classes9.dex */
public enum kiwifruit implements ProtocolMessageEnum {
    DISCOVERY_MODEL_ID(0),
    FAST_PAIR_MODEL_ID(1),
    FAST_PAIR_ACCOUNT(2),
    FAST_PAIR_DEVICE_ID(3),
    UNRECOGNIZED(-1);


    /* renamed from: coconut, reason: collision with root package name */
    public final int f58coconut;

    static {
        values();
    }

    kiwifruit(int i) {
        this.f58coconut = i;
    }

    @Override // com.google.protobuf.ProtocolMessageEnum
    public final Descriptors.EnumDescriptor getDescriptorForType() {
        return u5q.m.getEnumTypes().get(3);
    }

    @Override // com.google.protobuf.ProtocolMessageEnum, com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f58coconut;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Override // com.google.protobuf.ProtocolMessageEnum
    public final Descriptors.EnumValueDescriptor getValueDescriptor() {
        if (this != UNRECOGNIZED) {
            return u5q.m.getEnumTypes().get(3).getValues().get(ordinal());
        }
        throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
    }
}
