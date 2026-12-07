package com.oplus.pantaconnect.sdk.connectionservice.connection;

import coconut.a;
import coconut.jackFruit;
import coconut.mango;
import coconut.pitaya;
import com.google.protobuf.ByteString;
import com.google.protobuf.Internal;
import com.oplus.pantaconnect.sdk.DeviceType;
import com.oplus.pantaconnect.sdk.connection.ConnectionType;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryStrategy;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\u0005*\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u000bH\u0000¢\u0006\u0004\b\u0006\u0010\f\"\u0014\u0010\r\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"\u0014\u0010\u000f\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e\"\u0014\u0010\u0010\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000e\"\u0014\u0010\u0012\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000e\"\u0014\u0010\u0013\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000e\"\u0014\u0010\u0014\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000e\"\u0014\u0010\u0015\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000e\"\u0014\u0010\u0016\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000e\"\u0014\u0010\u0017\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000e\"\u0014\u0010\u0018\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000e\"\u0014\u0010\u0019\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000e\"\u0014\u0010\u001a\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u000e\"\u0014\u0010\u001b\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/oplus/pantaconnect/sdk/DeviceType;", "", "toMajor", "(Lcom/oplus/pantaconnect/sdk/DeviceType;)I", "", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;", "toDisplayDevice", "([B)Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;", "Lcom/google/protobuf/ByteString;", "toDisplayDeviceFromByteString", "(Lcom/google/protobuf/ByteString;)Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;", "Lcoconut/jackFruit;", "(Lcoconut/jackFruit;)Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;", "MAJOR_CLASS_UNKNOWN", "I", "MAJOR_CLASS_ALL", "MAJOR_CLASS_SMART_WATCH", "MAJOR_CLASS_TWS_HEADPHONES", "MAJOR_CLASS_NECK_MOUNTED_HEADPHONES", "MAJOR_CLASS_SMART_TV", "MAJOR_CLASS_COMPUTER", "MAJOR_CLASS_BRACELET", "MAJOR_CLASS_MOBILE_PHONE", "MAJOR_CLASS_PAD", "MAJOR_CLASS_MACBOOK", "MAJOR_CLASS_IMAC", "MAJOR_CLASS_IPHONE", "MAJOR_CLASS_APPLE_WATCH", "connectionservice_release"}, k = 2, mv = {1, 9, 0})
@JvmName(name = "DisplayDeviceExtension")
@SourceDebugExtension({"SMAP\nDisplayDeviceExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisplayDeviceExtension.kt\ncom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDeviceExtension\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1603#2,9:108\n1855#2:117\n1856#2:119\n1612#2:120\n1#3:118\n*S KotlinDebug\n*F\n+ 1 DisplayDeviceExtension.kt\ncom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDeviceExtension\n*L\n100#1:108,9\n100#1:117\n100#1:119\n100#1:120\n100#1:118\n*E\n"})
/* loaded from: classes12.dex */
public final class DisplayDeviceExtension {
    private static final int MAJOR_CLASS_ALL = 0;
    private static final int MAJOR_CLASS_APPLE_WATCH = 14;
    private static final int MAJOR_CLASS_BRACELET = 7;
    private static final int MAJOR_CLASS_COMPUTER = 6;
    private static final int MAJOR_CLASS_IMAC = 12;
    private static final int MAJOR_CLASS_IPHONE = 13;
    private static final int MAJOR_CLASS_MACBOOK = 11;
    private static final int MAJOR_CLASS_MOBILE_PHONE = 8;
    private static final int MAJOR_CLASS_NECK_MOUNTED_HEADPHONES = 4;
    private static final int MAJOR_CLASS_PAD = 10;
    private static final int MAJOR_CLASS_SMART_TV = 5;
    private static final int MAJOR_CLASS_SMART_WATCH = 1;
    private static final int MAJOR_CLASS_TWS_HEADPHONES = 3;
    private static final int MAJOR_CLASS_UNKNOWN = -82;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeviceType.values().length];
            try {
                iArr[DeviceType.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceType.SMART_WATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeviceType.TWS_HEADPHONES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeviceType.NECK_MOUNTED_HEADPHONES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DeviceType.TV.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DeviceType.PC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DeviceType.BRACELET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[DeviceType.PHONE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[DeviceType.PAD.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[DeviceType.MACBOOK.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[DeviceType.IMAC.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[DeviceType.IPHONE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[DeviceType.APPLE_WATCH.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[DeviceType.UNSPECIFIED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final DisplayDevice toDisplayDevice(@NotNull jackFruit jackfruit) {
        String stringUtf8;
        String stringUtf82;
        String stringUtf83;
        String stringUtf84;
        pitaya pitayaVar;
        mango mangoVar;
        String stringUtf85;
        Object obj = jackfruit.f54jackFruit;
        if (obj instanceof String) {
            stringUtf8 = (String) obj;
        } else {
            stringUtf8 = ((ByteString) obj).toStringUtf8();
            jackfruit.f54jackFruit = stringUtf8;
        }
        String str = stringUtf8;
        Object obj2 = jackfruit.blueberry;
        if (obj2 instanceof String) {
            stringUtf82 = (String) obj2;
        } else {
            stringUtf82 = ((ByteString) obj2).toStringUtf8();
            jackfruit.blueberry = stringUtf82;
        }
        String str2 = stringUtf82;
        DeviceType deviceType = ConnectionServiceClientsImplKt.toDeviceType(jackfruit.f53coconut);
        Object obj3 = jackfruit.b;
        if (obj3 instanceof String) {
            stringUtf83 = (String) obj3;
        } else {
            stringUtf83 = ((ByteString) obj3).toStringUtf8();
            jackfruit.b = stringUtf83;
        }
        String str3 = stringUtf83;
        Object obj4 = jackfruit.prunes;
        if (obj4 instanceof String) {
            stringUtf84 = (String) obj4;
        } else {
            stringUtf84 = ((ByteString) obj4).toStringUtf8();
            jackfruit.prunes = stringUtf84;
        }
        String str4 = stringUtf84;
        int i = jackfruit.cranberry;
        a aVar = null;
        if (i == 0) {
            pitayaVar = pitaya.DISCOVERED;
        } else if (i == 1) {
            pitayaVar = pitaya.CONNECTED;
        } else if (i == 2) {
            pitayaVar = pitaya.DISCONNECTED;
        } else if (i != 3) {
            pitaya pitayaVar2 = pitaya.DISCOVERED;
            pitayaVar = null;
        } else {
            pitayaVar = pitaya.LOST;
        }
        if (pitayaVar == null) {
            pitayaVar = pitaya.UNRECOGNIZED;
        }
        DeviceState externalType = DeviceStateKt.toExternalType(pitayaVar);
        int i2 = jackfruit.raspberry;
        if (i2 == 0) {
            mangoVar = mango.NO_ACCOUNT;
        } else if (i2 == 1) {
            mangoVar = mango.DIFFERENT_ACCOUNT;
        } else if (i2 != 2) {
            mango mangoVar2 = mango.NO_ACCOUNT;
            mangoVar = null;
        } else {
            mangoVar = mango.SAME_ACCOUNT;
        }
        if (mangoVar == null) {
            mangoVar = mango.UNRECOGNIZED;
        }
        AccountState externalType2 = AccountStateKt.toExternalType(mangoVar);
        boolean z = jackfruit.mango;
        int i3 = jackfruit.pitaya;
        Internal.IntList intList = jackfruit.pineapple;
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = intList.iterator();
        while (it.hasNext()) {
            ConnectionType connectionType = ConnectionType.values()[it.next().intValue()];
            if (connectionType != null) {
                arrayList.add(connectionType);
            }
        }
        int i4 = jackfruit.a;
        switch (jackfruit.c) {
            case 0:
                aVar = a.BLE;
                break;
            case 1:
                aVar = a.NSD;
                break;
            case 2:
                aVar = a.BASED_CONNECT;
                break;
            case 3:
                aVar = a.RTC;
                break;
            case 4:
                aVar = a.AUTO;
                break;
            case 5:
                aVar = a.LAN;
                break;
            case 6:
                aVar = a.NFC;
                break;
            case 7:
                aVar = a.USB;
                break;
            default:
                a aVar2 = a.BLE;
                break;
        }
        if (aVar == null) {
            aVar = a.UNRECOGNIZED;
        }
        DiscoveryStrategy discoveryStrategy = ConnectionServiceClientsImplKt.toDiscoveryStrategy(aVar);
        Object obj5 = jackfruit.d;
        if (obj5 instanceof String) {
            stringUtf85 = (String) obj5;
        } else {
            stringUtf85 = ((ByteString) obj5).toStringUtf8();
            jackfruit.d = stringUtf85;
        }
        return new DisplayDevice(str, str2, deviceType, str4, externalType, externalType2, z, i3, arrayList, i4, str3, discoveryStrategy, stringUtf85);
    }

    @NotNull
    public static final DisplayDevice toDisplayDeviceFromByteString(@NotNull ByteString byteString) {
        return toDisplayDevice((jackFruit) jackFruit.g.parseFrom(byteString));
    }

    public static final int toMajor(@NotNull DeviceType deviceType) {
        switch (WhenMappings.$EnumSwitchMapping$0[deviceType.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            case 13:
                return 14;
            case 14:
                return MAJOR_CLASS_UNKNOWN;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static final DisplayDevice toDisplayDevice(@NotNull byte[] bArr) {
        return toDisplayDevice((jackFruit) jackFruit.g.parseFrom(bArr));
    }
}
