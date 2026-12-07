package com.heytap.health.devicemanager.bluetooth;

import android.bluetooth.le.ScanRecord;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.lock.LockDMHashMap;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.o1e;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.zw1;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0007J#\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0007J\u0013\u0010\u0014\u001a\u00020\u0010*\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0007R\u0014\u0010\u0018\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001e¨\u0006 "}, d2 = {"Lcom/heytap/health/devicemanager/bluetooth/b;", "Lcom/heytap/health/devicemanager/bluetooth/MixBluetoothScannerImpl$a;", "<init>", "()V", "Lcom/oplus/aiunit/vision/zw1;", "bluetoothDeviceWrapper", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/zw1;)Lcom/oplus/aiunit/vision/zw1;", "g", "f", "bleDevice", "", "byte", "", "c", "(Lcom/oplus/aiunit/vision/zw1;Ljava/lang/Byte;)[B", "", "e", "(Lcom/oplus/aiunit/vision/zw1;)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "j", "(B)Ljava/lang/String;", "d", "Ljava/lang/String;", "TAG", "b", "B", "macTag", "aaTag", "Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "maps", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanInterceptorHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanInterceptorHelper.kt\ncom/heytap/health/devicemanager/bluetooth/ScanInterceptorHelper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,185:1\n13547#2,3:186\n13547#2,3:189\n17#3,5:192\n23#3,3:204\n382#4,7:197\n*S KotlinDebug\n*F\n+ 1 ScanInterceptorHelper.kt\ncom/heytap/health/devicemanager/bluetooth/ScanInterceptorHelper\n*L\n112#1:186,3\n157#1:189,3\n179#1:192,5\n179#1:204,3\n180#1:197,7\n*E\n"})
/* loaded from: classes10.dex */
public final class b implements MixBluetoothScannerImpl.a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "ScanInterceptorHelper";

    /* renamed from: b, reason: from kotlin metadata */
    public final byte macTag = -81;

    /* renamed from: c, reason: from kotlin metadata */
    public final byte aaTag = -86;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final LockDMHashMap<String, zw1> maps = new LockDMHashMap<>();

    public static final zw1 i(b bVar, String str, zw1 zw1Var, DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        gp4.d(bVar.TAG, ">> " + applyMode.p7() + " " + str + " " + applyMode.f8() + " " + applyMode.y8());
        if (!applyMode.y8() && !applyMode.M8()) {
            return zw1Var;
        }
        if (zw1Var.d() == null) {
            return null;
        }
        if (applyMode.y8()) {
            return bVar.h(zw1Var);
        }
        if (applyMode.M8()) {
            return bVar.g(zw1Var);
        }
        return null;
    }

    @Override // com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl.a
    @Nullable
    public zw1 a(@NotNull final zw1 bluetoothDeviceWrapper) {
        Intrinsics.checkNotNullParameter(bluetoothDeviceWrapper, "bluetoothDeviceWrapper");
        final String strB = bluetoothDeviceWrapper.b();
        return (zw1) ur5.a(strB).a(new Function1() { // from class: com.oplus.aiunit.vision.aqh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.health.devicemanager.bluetooth.b.i(this.i, strB, bluetoothDeviceWrapper, (DeviceModel) obj);
            }
        });
    }

    public final byte[] c(zw1 bleDevice, Byte b) {
        ScanRecord scanRecordD = bleDevice.d();
        if (scanRecordD == null) {
            return null;
        }
        byte[] bArr = scanRecordD.getManufacturerSpecificData().get(1946);
        gp4.a(this.TAG, "BLE device=" + bleDevice.b() + " manufacturerSpecificData 9A07:" + o1e.b(bArr));
        if (b == null) {
            return bArr;
        }
        if (bArr.length <= 1 || bArr[0] != b.byteValue()) {
            return null;
        }
        return bArr;
    }

    public final zw1 d(zw1 bluetoothDeviceWrapper) {
        LockDMHashMap<String, zw1> lockDMHashMap = this.maps;
        try {
            lockDMHashMap.writeLock();
            LockDMHashMap<String, zw1> lockDMHashMap2 = this.maps;
            String strB = bluetoothDeviceWrapper.b();
            zw1 zw1Var = lockDMHashMap2.get(strB);
            if (zw1Var == null) {
                zw1Var = new zw1("", bluetoothDeviceWrapper.b());
                lockDMHashMap2.put(strB, zw1Var);
            }
            zw1 zw1Var2 = zw1Var;
            lockDMHashMap.writeUnLock();
            return zw1Var2;
        } catch (Throwable th) {
            lockDMHashMap.writeUnLock();
            throw th;
        }
    }

    public final String e(zw1 bleDevice) {
        byte[] bArrC = c(bleDevice, Byte.valueOf(this.macTag));
        if (bArrC == null || bArrC.length < 7) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        byte[] bArrSliceArray = ArraysKt.sliceArray(bArrC, RangesKt.until(bArrC.length - 7, bArrC.length - 1));
        int length = bArrSliceArray.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i2 + 1;
            sb.append(j(bArrSliceArray[i]));
            if (i2 != bArrSliceArray.length - 1) {
                sb.append(":");
            }
            i++;
            i2 = i3;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        gp4.d(this.TAG, "getMacData result:" + d7b.a(string) + " " + bleDevice.b());
        return string;
    }

    public final zw1 f(zw1 bluetoothDeviceWrapper) {
        zw1 zw1VarD = d(bluetoothDeviceWrapper);
        String strA = zw1VarD.a();
        if (strA == null || strA.length() == 0) {
            zw1VarD.f(e(bluetoothDeviceWrapper));
        }
        String strA2 = zw1VarD.a();
        if (strA2 == null || strA2.length() == 0) {
            return null;
        }
        return zw1VarD;
    }

    public final zw1 g(zw1 bluetoothDeviceWrapper) {
        byte[] bArrC = c(bluetoothDeviceWrapper, null);
        if (bArrC == null || bArrC.length < 7) {
            return null;
        }
        bluetoothDeviceWrapper.h((bArrC[7] & 2) == 2);
        gp4.d(this.TAG, "parseBleDeviceData done " + bluetoothDeviceWrapper);
        return bluetoothDeviceWrapper;
    }

    public final zw1 h(zw1 bleDevice) {
        zw1 zw1VarD = d(bleDevice);
        String strA = zw1VarD.a();
        if (strA != null && strA.length() != 0) {
            gp4.d(this.TAG, "BLE device=" + bleDevice.b() + " readWatchDataByAATag result: has device mac " + d7b.a(zw1VarD.a()));
            return zw1VarD;
        }
        byte[] bArrC = c(bleDevice, Byte.valueOf(this.aaTag));
        if (bArrC == null) {
            gp4.d(this.TAG, "BLE device=" + bleDevice.b() + " readWatchDataByAATag result error: advData no AA");
            return f(bleDevice);
        }
        if (bArrC.length < 11) {
            gp4.d(this.TAG, "BLE device=" + bleDevice.b() + " readWatchDataByAATag result error: advData size < 11 " + bArrC.length);
            return null;
        }
        if (bArrC[5] != 1) {
            gp4.d(this.TAG, "BLE device=" + bleDevice.b() + " readWatchDataByAATag result: not overseas " + o1e.a(bArrC[5]));
            return null;
        }
        if (bArrC[9] > 0) {
            gp4.d(this.TAG, "BLE device=" + bleDevice.b() + " readWatchDataByAATag result: not pair adv");
            return null;
        }
        gp4.d(this.TAG, "BLE device=" + bleDevice.b() + " readWatchDataByAATag role: " + o1e.a(bArrC[8]));
        zw1VarD.g(bArrC[8] > 0 ? 2 : 1);
        StringBuilder sb = new StringBuilder();
        byte[] bArrSliceArray = ArraysKt.sliceArray(bArrC, RangesKt.until(bArrC.length - 6, bArrC.length));
        gp4.a(this.TAG, "BLE device=" + bleDevice.b() + " readWatchDataByAATag byteList: " + o1e.b(bArrSliceArray));
        int length = bArrSliceArray.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i2 + 1;
            sb.append(j(bArrSliceArray[i]));
            if (i2 != bArrSliceArray.length - 1) {
                sb.append(":");
            }
            i++;
            i2 = i3;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        gp4.d(this.TAG, "BLE device=" + bleDevice.b() + " readWatchDataByAATag result:" + d7b.a(string));
        zw1VarD.f(string);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return zw1VarD;
    }

    public final String j(byte b) {
        int i = b & 255;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02X", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
