package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.callback.ICommonListener;
import com.heytap.databaseengine.callback.IDataOperateListener;
import com.heytap.databaseengine.model.DeviceInfo;
import com.heytap.databaseengine.model.UserBoundDevice;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0011\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0015\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/pv5;", "", "<init>", "()V", "", "", "list", "Lcom/heytap/databaseengine/callback/ICommonListener;", "listener", "Lcom/oplus/aiunit/vision/bw5;", "deviceInfoDao", "", "c", "(Ljava/util/List;Lcom/heytap/databaseengine/callback/ICommonListener;Lcom/oplus/aiunit/vision/bw5;)V", "ssoid", "Lcom/oplus/aiunit/vision/u5o;", "userBoundDeviceDao", "b", "(Ljava/lang/String;Lcom/heytap/databaseengine/callback/ICommonListener;Lcom/oplus/aiunit/vision/u5o;)V", "deviceUniqueId", "Lcom/heytap/databaseengine/callback/IDataOperateListener;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/databaseengine/callback/IDataOperateListener;Lcom/oplus/aiunit/vision/u5o;)V", "Ljava/util/List;", "mBlanketDataReturn", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class pv5 {

    @NotNull
    public static final pv5 a = new pv5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<Object> mBlanketDataReturn = new ArrayList();

    public final void a(@Nullable String ssoid, @NotNull String deviceUniqueId, @Nullable IDataOperateListener listener, @NotNull u5o userBoundDeviceDao) {
        Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
        Intrinsics.checkNotNullParameter(userBoundDeviceDao, "userBoundDeviceDao");
        wm4.c("DeviceHelper", "deleteUserBoundDevice: enter");
        if (ssoid != null) {
            try {
                if (ssoid.length() != 0 && deviceUniqueId.length() != 0) {
                    int iB = userBoundDeviceDao.b(ssoid, deviceUniqueId);
                    wm4.c("DeviceHelper", "deleteUserBoundDevice: result is " + iB);
                    wm4.a("DeviceHelper", "deleteUserBoundDevice: id is " + deviceUniqueId);
                    if (iB > 0) {
                        xwa.b(listener, 0, mBlanketDataReturn);
                        return;
                    } else {
                        xwa.b(listener, 101003, mBlanketDataReturn);
                        return;
                    }
                }
            } catch (Exception e) {
                wm4.b("DeviceHelper", "delete user bind device e = " + e.getMessage());
                xwa.b(listener, 101003, mBlanketDataReturn);
                return;
            }
        }
        wm4.d("DeviceHelper", "deleteUserBoundDevice() param is wrong!");
        xwa.b(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
    }

    public final void b(@Nullable String ssoid, @Nullable ICommonListener listener, @NotNull u5o userBoundDeviceDao) {
        Intrinsics.checkNotNullParameter(userBoundDeviceDao, "userBoundDeviceDao");
        wm4.c("DeviceHelper", "getUserBoundDevices: enter");
        try {
            if (ssoid == null) {
                wm4.d("DeviceHelper", "getUserBoundDevices() ssoid is null!");
                xwa.a(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
                return;
            }
            List<UserBoundDevice> listM = rw4.a.m(userBoundDeviceDao.query(ssoid));
            wm4.a("DeviceHelper", "userBoundDeviceList: " + listM);
            xwa.d(listener, 0, listM);
        } catch (Exception e) {
            wm4.b("DeviceHelper", "get user bind device e = " + e.getMessage());
            xwa.a(listener, 101002, mBlanketDataReturn);
        }
    }

    public final void c(@Nullable List<String> list, @NotNull ICommonListener listener, @NotNull bw5 deviceInfoDao) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(deviceInfoDao, "deviceInfoDao");
        try {
            List<String> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                List<DeviceInfo> listK = rw4.a.k(deviceInfoDao.c(list));
                List<DeviceInfo> list3 = listK;
                if (list3 != null && !list3.isEmpty()) {
                    xwa.d(listener, 0, listK);
                    return;
                }
                xwa.a(listener, 101002, listK);
                return;
            }
            wm4.d("DeviceHelper", "readDeviceInfo() param is null or empty!");
            xwa.a(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
        } catch (Exception e) {
            wm4.b("DeviceHelper", "readDeviceInfo e = " + e.getMessage());
            xwa.a(listener, 101002, mBlanketDataReturn);
        }
    }
}
