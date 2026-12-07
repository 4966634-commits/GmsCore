package com.heytap.sports.cast.watch.ipc;

import android.app.PendingIntent;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.accessory.constant.Constants;
import com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.huc;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.o1k;
import com.oplus.aiunit.vision.whe;
import com.oplus.aiunit.vision.yc9;
import com.oplus.health.apiprovider.ClientManager;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\r\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013JK\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJe\u0010#\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\"\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$J%\u0010(\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u0014¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0007¢\u0006\u0004\b+\u0010,J!\u0010/\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010.¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u000201¢\u0006\u0004\b2\u00103J\u001d\u00105\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\u0006\u00104\u001a\u00020\u0014¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/heytap/sports/cast/watch/ipc/a;", "", "<init>", "()V", ExifInterface.GPS_DIRECTION_TRUE, "", "label", "", "autoCreate", "logUnavailableAsWarning", "Lkotlin/Function1;", "Lcom/heytap/sports/cast/watch/ipc/ISportCastTransportAidl;", "block", "j", "(Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "expectedDeviceId", "n", "(Ljava/lang/String;Z)Z", "", "endpoint", "sportMode", "goalType", "goalValue", "courseId", "Lcom/heytap/sports/cast/watch/ipc/ISportCastReverseCallback;", "callback", "Landroid/app/PendingIntent;", "courseReturnIntent", "D", "(IIIILjava/lang/String;Lcom/heytap/sports/cast/watch/ipc/ISportCastReverseCallback;Landroid/app/PendingIntent;)Z", "requestToken", "sportDurationSeconds", "isCourseFatBurn", ExifInterface.LONGITUDE_EAST, "(Ljava/lang/String;IIIILjava/lang/String;ILcom/heytap/sports/cast/watch/ipc/ISportCastReverseCallback;Landroid/app/PendingIntent;Z)Z", "", "sessionId", "mcuState", "y", "(JII)Z", DownloadService.KEY_FOREGROUND, "w", "(Z)Z", zzfjs.zzad, "Lcom/heytap/sports/cast/watch/ipc/ISportCastOperationCallback;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;Lcom/heytap/sports/cast/watch/ipc/ISportCastOperationCallback;)Z", "Lcom/heytap/sports/cast/watch/ipc/ICourseWatchOverlayCallback;", "q", "(Lcom/heytap/sports/cast/watch/ipc/ICourseWatchOverlayCallback;)Z", Constants.EXTRA_INTENT_ACTION, "u", "(JI)Z", CmcdData.STREAMING_FORMAT_SS, "(J)Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCastTransportApis.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastTransportApis.kt\ncom/heytap/sports/cast/watch/ipc/SportCastTransportApis\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,275:1\n1#2:276\n*E\n"})
/* loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = new a();

    public static /* synthetic */ boolean B(a aVar, String str, ISportCastOperationCallback iSportCastOperationCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            iSportCastOperationCallback = null;
        }
        return aVar.A(str, iSportCastOperationCallback);
    }

    public static final boolean C(String str, ISportCastOperationCallback iSportCastOperationCallback, ISportCastTransportAidl service) throws RemoteException {
        Intrinsics.checkNotNullParameter(service, "service");
        service.showCourseFloatWindow(str, iSportCastOperationCallback);
        return true;
    }

    public static /* synthetic */ boolean G(a aVar, String str, int i, int i2, int i3, int i4, String str2, int i5, ISportCastReverseCallback iSportCastReverseCallback, PendingIntent pendingIntent, boolean z, int i6, Object obj) {
        return aVar.E(str, i, i2, i3, i4, str2, i5, iSportCastReverseCallback, (i6 & 256) != 0 ? null : pendingIntent, (i6 & 512) != 0 ? false : z);
    }

    public static final boolean H(String str, String str2, int i, int i2, int i3, int i4, String str3, int i5, boolean z, PendingIntent pendingIntent, ISportCastReverseCallback iSportCastReverseCallback, ISportCastTransportAidl service) throws RemoteException {
        Intrinsics.checkNotNullParameter(service, "service");
        service.startReverse(str, str2, i, i2, i3, i4, str3, i5, z, pendingIntent, iSportCastReverseCallback);
        return true;
    }

    public static /* synthetic */ Object k(a aVar, String str, boolean z, boolean z2, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        return aVar.j(str, z, z2, function1);
    }

    public static final ISportCastTransportAidl l(IBinder iBinder) {
        return ISportCastTransportAidl.Stub.asInterface(iBinder);
    }

    public static /* synthetic */ boolean o(a aVar, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aVar.m();
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return aVar.n(str, z);
    }

    public static final boolean p(String str, ISportCastTransportAidl service) {
        Intrinsics.checkNotNullParameter(service, "service");
        return service.isSportCastSupported(str);
    }

    public static final boolean r(ICourseWatchOverlayCallback iCourseWatchOverlayCallback, ISportCastTransportAidl service) throws RemoteException {
        Intrinsics.checkNotNullParameter(service, "service");
        service.registerCourseWatchOverlayCallback(iCourseWatchOverlayCallback);
        return true;
    }

    public static final boolean t(long j, ISportCastTransportAidl service) throws RemoteException {
        Intrinsics.checkNotNullParameter(service, "service");
        service.reportForegroundConsentDialogUnavailable(j);
        return true;
    }

    public static final boolean v(long j, int i, ISportCastTransportAidl service) throws RemoteException {
        Intrinsics.checkNotNullParameter(service, "service");
        service.reportForegroundConsentResult(j, i);
        return true;
    }

    public static final boolean x(boolean z, ISportCastTransportAidl service) throws RemoteException {
        Intrinsics.checkNotNullParameter(service, "service");
        service.reportMainAppForeground(z);
        return true;
    }

    public static final boolean z(long j, int i, int i2, ISportCastTransportAidl service) throws RemoteException {
        Intrinsics.checkNotNullParameter(service, "service");
        service.reportPhoneSportStatus(j, i, i2);
        return true;
    }

    public final boolean A(@NotNull final String token, @Nullable final ISportCastOperationCallback callback) {
        Intrinsics.checkNotNullParameter(token, "token");
        Boolean bool = (Boolean) k(this, "showCourseFloatWindow", false, false, new Function1() { // from class: com.oplus.aiunit.vision.w4k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(com.heytap.sports.cast.watch.ipc.a.C(token, callback, (ISportCastTransportAidl) obj));
            }
        }, 6, null);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean D(int endpoint, int sportMode, int goalType, int goalValue, @Nullable String courseId, @NotNull ISportCastReverseCallback callback, @Nullable PendingIntent courseReturnIntent) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return G(this, string, endpoint, sportMode, goalType, goalValue, courseId, 0, callback, courseReturnIntent, false, 512, null);
    }

    public final boolean E(@NotNull final String requestToken, final int endpoint, final int sportMode, final int goalType, final int goalValue, @Nullable final String courseId, final int sportDurationSeconds, @NotNull final ISportCastReverseCallback callback, @Nullable final PendingIntent courseReturnIntent, final boolean isCourseFatBurn) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(requestToken, "requestToken");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String strM = m();
        if (strM == null || (bool = (Boolean) k(this, "startReverse", false, false, new Function1() { // from class: com.oplus.aiunit.vision.c5k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(com.heytap.sports.cast.watch.ipc.a.H(requestToken, strM, endpoint, sportMode, goalType, goalValue, courseId, sportDurationSeconds, isCourseFatBurn, courseReturnIntent, callback, (ISportCastTransportAidl) obj));
            }
        }, 6, null)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final <T> T j(String label, boolean autoCreate, boolean logUnavailableAsWarning, Function1<? super ISportCastTransportAidl, ? extends T> block) {
        try {
            ISportCastTransportAidl iSportCastTransportAidl = (ISportCastTransportAidl) ClientManager.getInstance().getBuildService("sport_cast_transport_aidl", autoCreate, new ClientManager.a() { // from class: com.oplus.aiunit.vision.x4k
                @Override // com.oplus.health.apiprovider.ClientManager.a
                public final Object a(IBinder iBinder) {
                    return com.heytap.sports.cast.watch.ipc.a.l(iBinder);
                }
            });
            if (iSportCastTransportAidl != null) {
                return block.invoke(iSportCastTransportAidl);
            }
            String str = label + " ignored: transport binder unavailable (autoCreate=" + autoCreate + ")";
            if (logUnavailableAsWarning) {
                f2b.v("SportCastTransportApis", str);
            } else {
                f2b.c("SportCastTransportApis", str);
            }
            return null;
        } catch (RemoteException e) {
            f2b.g("SportCastTransportApis", label + " remote failed: " + e.getMessage());
            return null;
        } catch (Exception e2) {
            f2b.g("SportCastTransportApis", label + " failed: " + e2.getMessage());
            return null;
        }
    }

    public final String m() {
        huc hucVar = yc9.NodeApi;
        String activeNodeId = hucVar.getActiveNodeId();
        if (activeNodeId != null) {
            if (activeNodeId.length() <= 0) {
                activeNodeId = null;
            }
            if (activeNodeId != null) {
                return activeNodeId;
            }
        }
        String currentConnectId = hucVar.getCurrentConnectId();
        if (currentConnectId == null || currentConnectId.length() <= 0) {
            return null;
        }
        return currentConnectId;
    }

    public final boolean n(@Nullable final String expectedDeviceId, boolean autoCreate) {
        Boolean bool;
        if (expectedDeviceId == null || (bool = (Boolean) a.j("isSportCastSupported", autoCreate, autoCreate, new Function1() { // from class: com.oplus.aiunit.vision.u4k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(com.heytap.sports.cast.watch.ipc.a.p(expectedDeviceId, (ISportCastTransportAidl) obj));
            }
        })) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean q(@NotNull final ICourseWatchOverlayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Boolean bool = (Boolean) k(this, "registerCourseWatchOverlayCallback", false, false, new Function1() { // from class: com.oplus.aiunit.vision.v4k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(com.heytap.sports.cast.watch.ipc.a.r(callback, (ISportCastTransportAidl) obj));
            }
        }, 6, null);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean s(final long sessionId) {
        Boolean bool = (Boolean) k(this, "reportForegroundConsentDialogUnavailable", false, false, new Function1() { // from class: com.oplus.aiunit.vision.y4k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(com.heytap.sports.cast.watch.ipc.a.t(sessionId, (ISportCastTransportAidl) obj));
            }
        }, 6, null);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean u(final long sessionId, final int action) {
        Boolean bool = (Boolean) k(this, "reportForegroundConsentResult", false, false, new Function1() { // from class: com.oplus.aiunit.vision.b5k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(com.heytap.sports.cast.watch.ipc.a.v(sessionId, action, (ISportCastTransportAidl) obj));
            }
        }, 6, null);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean w(final boolean foreground) {
        Context contextA = jf8.a();
        if (contextA == null) {
            return false;
        }
        if (!o1k.a.a(c0f.e(contextA, contextA.getPackageName() + ":transport"))) {
            f2b.c("SportCastTransportApis", "reportMainAppForeground ignored: transport process not running");
            return false;
        }
        Boolean bool = (Boolean) j("reportMainAppForeground", true, false, new Function1() { // from class: com.oplus.aiunit.vision.z4k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(com.heytap.sports.cast.watch.ipc.a.x(foreground, (ISportCastTransportAidl) obj));
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean y(final long sessionId, final int sportMode, final int mcuState) {
        if (whe.a.a(sessionId)) {
            Boolean bool = (Boolean) k(this, "reportPhoneSportStatus", false, false, new Function1() { // from class: com.oplus.aiunit.vision.a5k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(com.heytap.sports.cast.watch.ipc.a.z(sessionId, sportMode, mcuState, (ISportCastTransportAidl) obj));
                }
            }, 6, null);
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }
        f2b.v("SportCastTransportApis", "reportPhoneSportStatus ignored: invalid sessionId=" + sessionId);
        return false;
    }
}
