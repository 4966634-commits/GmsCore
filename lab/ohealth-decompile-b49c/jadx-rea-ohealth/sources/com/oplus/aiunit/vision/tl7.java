package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.RemoteException;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.IHeytap;
import com.oplus.aiunit.vision.ml7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ=\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010!R\u0017\u0010'\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/tl7;", "Lcom/oplus/aiunit/vision/ml7;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "type", "", "serviceId", "filePath", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;", "Landroid/net/Uri;", "fileUri", "b", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Landroid/net/Uri;)Ljava/lang/String;", "taskId", "receivePath", "", "receiveFile", "(Ljava/lang/String;Ljava/lang/String;)Z", "", "rejectFile", "(Ljava/lang/String;)V", "cancelFile", "Lcom/oplus/aiunit/vision/ml7$a;", "listener", "d", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/ml7$a;)V", "e", "serverId", "c", "(ILcom/oplus/aiunit/vision/ml7$a;)V", "Ljava/lang/String;", "TAG", "Lcom/oplus/aiunit/vision/wma;", "Lcom/oplus/aiunit/vision/wma;", "getLCbManager", "()Lcom/oplus/aiunit/vision/wma;", "lCbManager", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class tl7 implements ml7 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "FileApiImpl";

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final wma lCbManager = wma.INSTANCE.a();

    public static final Unit k(String str, IHeytap iHeytap) throws RemoteException {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        iHeytap.cancelFile(str);
        return Unit.INSTANCE;
    }

    public static final boolean l(String str, String str2, IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        return iHeytap.receiveFile(str, str2);
    }

    public static final Unit m(String str, IHeytap iHeytap) throws RemoteException {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        iHeytap.rejectFile(str);
        return Unit.INSTANCE;
    }

    public static final String n(String str, String str2, int i, String str3, IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        return iHeytap.sendFile(str, str2, i, str3, null);
    }

    public static final String o(String str, String str2, int i, String str3, Uri uri, IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        return iHeytap.sendFile(str, str2, i, str3, uri);
    }

    @Override // com.oplus.aiunit.vision.ml7
    @Nullable
    public String a(@Nullable final String mac, @NotNull final String type, final int serviceId, @NotNull final String filePath) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (mac == null) {
            return null;
        }
        return (String) this.lCbManager.k("sendFile", null, new Function1() { // from class: com.oplus.aiunit.vision.pl7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return tl7.n(mac, type, serviceId, filePath, (IHeytap) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ml7
    @Nullable
    public String b(@Nullable final String mac, @NotNull final String type, final int serviceId, @NotNull final String filePath, @Nullable final Uri fileUri) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (mac == null) {
            return null;
        }
        return (String) this.lCbManager.k("sendFileAndroidUri", null, new Function1() { // from class: com.oplus.aiunit.vision.ql7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return tl7.o(mac, type, serviceId, filePath, fileUri, (IHeytap) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ml7
    public void c(int serverId, @NotNull ml7.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        wma.INSTANCE.a().T0(serverId, null, null, listener);
    }

    @Override // com.oplus.aiunit.vision.ml7
    public void cancelFile(@NotNull final String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.lCbManager.k("cancelFile", Boolean.FALSE, new Function1() { // from class: com.oplus.aiunit.vision.nl7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return tl7.k(taskId, (IHeytap) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ml7
    public void d(@NotNull String type, @NotNull ml7.a listener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        wma.INSTANCE.a().T0(-1, null, type, listener);
    }

    @Override // com.oplus.aiunit.vision.ml7
    public void e(@NotNull String type, @NotNull ml7.a listener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        wma.INSTANCE.a().X0(-1, null, type, listener);
    }

    @Override // com.oplus.aiunit.vision.ml7
    public boolean receiveFile(@NotNull final String taskId, @NotNull final String receivePath) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(receivePath, "receivePath");
        return ((Boolean) this.lCbManager.k("receiveFile", Boolean.FALSE, new Function1() { // from class: com.oplus.aiunit.vision.ol7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(tl7.l(taskId, receivePath, (IHeytap) obj));
            }
        })).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.ml7
    public void rejectFile(@NotNull final String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.lCbManager.k("rejectFile", Boolean.FALSE, new Function1() { // from class: com.oplus.aiunit.vision.rl7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return tl7.m(taskId, (IHeytap) obj);
            }
        });
    }
}
