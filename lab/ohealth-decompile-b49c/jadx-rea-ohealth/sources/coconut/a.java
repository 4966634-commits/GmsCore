package coconut;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ProtocolMessageEnum;
import com.oplus.aiunit.vision.u5q;

/* loaded from: classes9.dex */
public enum a implements ProtocolMessageEnum {
    BLE(0),
    NSD(1),
    BASED_CONNECT(2),
    RTC(3),
    AUTO(4),
    LAN(5),
    NFC(6),
    USB(7),
    UNRECOGNIZED(-1);


    /* renamed from: coconut, reason: collision with root package name */
    public final int f36coconut;

    static {
        values();
    }

    a(int i) {
        this.f36coconut = i;
    }

    @Override // com.google.protobuf.ProtocolMessageEnum
    public final Descriptors.EnumDescriptor getDescriptorForType() {
        return u5q.m.getEnumTypes().get(2);
    }

    @Override // com.google.protobuf.ProtocolMessageEnum, com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f36coconut;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Override // com.google.protobuf.ProtocolMessageEnum
    public final Descriptors.EnumValueDescriptor getValueDescriptor() {
        if (this != UNRECOGNIZED) {
            return u5q.m.getEnumTypes().get(2).getValues().get(ordinal());
        }
        throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
    }
}
