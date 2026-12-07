package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.protobuf.ByteString;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.lock.LockDMHashMap;
import com.heytap.wearable.oaf.proto.WatchMode$WatchModeInfo;
import com.oplus.aiunit.vision.tq5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u0006*\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/mfe;", "Lcom/oplus/aiunit/vision/s41;", "<init>", "()V", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "w", "(Lcom/oplus/aiunit/vision/tq5$c;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/tq5;", "j", "()Lcom/oplus/aiunit/vision/tq5;", "", "B", "(B)Ljava/lang/String;", "Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "n", "Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "deviceBindPhoneMacs", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
@SourceDebugExtension({"SMAP\nPhoneMacBusiness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneMacBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/PhoneMacBusiness\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n*L\n1#1,68:1\n1878#2,3:69\n17#3,9:72\n28#3,9:81\n*S KotlinDebug\n*F\n+ 1 PhoneMacBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/PhoneMacBusiness\n*L\n37#1:69,3\n44#1:72,9\n55#1:81,9\n*E\n"})
/* loaded from: classes10.dex */
public final class mfe extends s41 {

    @NotNull
    public static final mfe m = new mfe();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final LockDMHashMap<String, String> deviceBindPhoneMacs = new LockDMHashMap<>();

    public mfe() {
        super("PhoneMac");
    }

    @NotNull
    public final String A(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        LockDMHashMap<String, String> lockDMHashMap = deviceBindPhoneMacs;
        try {
            lockDMHashMap.readLock();
            String str = lockDMHashMap.get(mac);
            if (str == null) {
                str = "";
            }
            return str;
        } finally {
            lockDMHashMap.readUnLock();
        }
    }

    public final String B(byte b) {
        int i = b & 255;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02X", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.oplus.aiunit.vision.s41
    @NotNull
    public tq5 j() {
        return tq5.a.c;
    }

    @Override // com.oplus.aiunit.vision.s41
    public void w(@NotNull tq5.c role, @NotNull String mac, @NotNull MessageEvent event) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        super.w(role, mac, event);
        if (f5c.a(event)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ByteString phoneMac = WatchMode$WatchModeInfo.parseFrom(event.getData()).getPhoneMac();
                StringBuilder sb = new StringBuilder();
                Intrinsics.checkNotNull(phoneMac);
                int i = 0;
                for (Byte b : phoneMac) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Byte b2 = b;
                    mfe mfeVar = m;
                    Intrinsics.checkNotNull(b2);
                    sb.append(mfeVar.B(b2.byteValue()));
                    if (i != phoneMac.size() - 1) {
                        sb.append(":");
                    }
                    i = i2;
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                LockDMHashMap<String, String> lockDMHashMap = deviceBindPhoneMacs;
                try {
                    lockDMHashMap.writeLock();
                    lockDMHashMap.put(mac, string);
                    Unit unit = Unit.INSTANCE;
                    lockDMHashMap.writeUnLock();
                    gp4.d(m.getTAG(), "1.35 phone:" + d7b.a(string) + " device:" + d7b.a(mac));
                    objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    lockDMHashMap.writeUnLock();
                    throw th;
                }
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                gp4.b(m.getTAG(), "1.35 faile " + thM4892exceptionOrNullimpl.getMessage());
            }
        }
    }
}
