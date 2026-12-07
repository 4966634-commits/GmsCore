package com.oplus.nearx.track.internal.utils;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.oplus.aiunit.vision.upn;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0003\u0016\u001f\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0011R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001d¨\u0006 "}, d2 = {"Lcom/oplus/nearx/track/internal/utils/NetworkUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "d", "(Landroid/content/Context;)Z", "e", "", "c", "(Landroid/content/Context;)Ljava/lang/String;", "Lcom/oplus/nearx/track/internal/utils/NetworkUtil$b;", "connectListener", "", "g", "(Landroid/content/Context;Lcom/oplus/nearx/track/internal/utils/NetworkUtil$b;)V", "", "networkType", "b", "(I)I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)I", "f", "Lcom/oplus/nearx/track/internal/utils/NetworkUtil$a;", "Lcom/oplus/nearx/track/internal/utils/NetworkUtil$a;", "networkCallbackImpl", "Lcom/oplus/nearx/track/internal/utils/NetworkUtil$NetworkStateReceiver;", "Lcom/oplus/nearx/track/internal/utils/NetworkUtil$NetworkStateReceiver;", "netWorkStateReceiver", "NetworkStateReceiver", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class NetworkUtil {

    /* renamed from: a, reason: from kotlin metadata */
    public static a networkCallbackImpl;

    /* renamed from: b, reason: from kotlin metadata */
    public static NetworkStateReceiver netWorkStateReceiver;
    public static final NetworkUtil c = new NetworkUtil();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/oplus/nearx/track/internal/utils/NetworkUtil$NetworkStateReceiver;", "Landroid/content/BroadcastReceiver;", "Lcom/oplus/nearx/track/internal/utils/NetworkUtil$b;", "connectListener", "<init>", "(Lcom/oplus/nearx/track/internal/utils/NetworkUtil$b;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/nearx/track/internal/utils/NetworkUtil$b;", "mConnectListener", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class NetworkStateReceiver extends BroadcastReceiver {

        /* renamed from: a, reason: from kotlin metadata */
        public b mConnectListener;

        public NetworkStateReceiver(@Nullable b bVar) {
            this.mConnectListener = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            if (context == null) {
                return;
            }
            if (Intrinsics.areEqual("android.net.conn.CONNECTIVITY_CHANGE", intent != null ? intent.getAction() : null)) {
                Logger.b(upn.b(), "TrackUpload", "The network status changes, upload data. NetworkConnectedStatus = " + NetworkUtil.c.d(context), null, null, 12, null);
                b bVar = this.mConnectListener;
                if (bVar != null) {
                    bVar.a();
                }
            }
        }
    }

    @RequiresApi(21)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\nR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/oplus/nearx/track/internal/utils/NetworkUtil$a;", "Landroid/net/ConnectivityManager$NetworkCallback;", "Lcom/oplus/nearx/track/internal/utils/NetworkUtil$b;", "connectListener", "<init>", "(Lcom/oplus/nearx/track/internal/utils/NetworkUtil$b;)V", "Landroid/net/Network;", "network", "", "onAvailable", "(Landroid/net/Network;)V", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onCapabilitiesChanged", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "onLost", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/nearx/track/internal/utils/NetworkUtil$b;", "mConnectListener", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class a extends ConnectivityManager.NetworkCallback {

        /* renamed from: a, reason: from kotlin metadata */
        public b mConnectListener;

        public a(@Nullable b bVar) {
            this.mConnectListener = bVar;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NotNull Network network) {
            Intrinsics.checkParameterIsNotNull(network, "network");
            super.onAvailable(network);
            Logger.b(upn.b(), "TrackUpload", "onAvailable is calling, The network status changes, upload data.", null, null, 12, null);
            b bVar = this.mConnectListener;
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(@NotNull Network network, @NotNull NetworkCapabilities networkCapabilities) {
            Intrinsics.checkParameterIsNotNull(network, "network");
            Intrinsics.checkParameterIsNotNull(networkCapabilities, "networkCapabilities");
            super.onCapabilitiesChanged(network, networkCapabilities);
            Logger.b(upn.b(), "TrackUpload", "onCapabilitiesChanged is calling.", null, null, 12, null);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NotNull Network network) {
            Intrinsics.checkParameterIsNotNull(network, "network");
            super.onLost(network);
            Logger.b(upn.b(), "TrackUpload", "onLost is calling.", null, null, 12, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/nearx/track/internal/utils/NetworkUtil$b;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public interface b {
        void a();
    }

    @SuppressLint({"MissingPermission"})
    public final int a(Context context) {
        if (context != null) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo != null) {
                String typeName = activeNetworkInfo.getTypeName();
                if (StringsKt.equals("WIFI", typeName, true)) {
                    return 2;
                }
                if (StringsKt.equals("MOBILE", typeName, true)) {
                    return 1;
                }
            }
        }
        return 0;
    }

    public final int b(int networkType) {
        if (networkType == -101) {
            return ErrorInfo.ENV_ERROR_NO_HOST;
        }
        if (networkType == 20) {
            return 4;
        }
        switch (networkType) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return 1;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return 2;
            case 13:
                return 3;
            default:
                return 0;
        }
    }

    @NotNull
    public final String c(@NotNull Context context) {
        Object systemService;
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (!d(context)) {
            return "UNKNOWN";
        }
        int iIntValue = 0;
        try {
            systemService = context.getSystemService("connectivity");
        } catch (Exception e) {
            Logger.d(upn.b(), "NetworkUtil", "getNetworkType error=[" + upn.c(e) + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        }
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        Integer numValueOf = activeNetworkInfo != null ? Integer.valueOf(activeNetworkInfo.getType()) : null;
        Logger loggerB = upn.b();
        StringBuilder sb = new StringBuilder();
        sb.append("getNetworkType type=[");
        sb.append(activeNetworkInfo != null ? Integer.valueOf(activeNetworkInfo.getType()) : null);
        sb.append("], subtype=[");
        sb.append(activeNetworkInfo != null ? Integer.valueOf(activeNetworkInfo.getSubtype()) : null);
        sb.append("], =[");
        sb.append(activeNetworkInfo != null ? activeNetworkInfo.getSubtypeName() : null);
        sb.append(AbstractJsonLexerKt.END_LIST);
        Logger.b(loggerB, "NetworkUtil", sb.toString(), null, null, 12, null);
        if (numValueOf != null && numValueOf.intValue() == 1) {
            iIntValue = -101;
        } else if (numValueOf != null && numValueOf.intValue() == 0) {
            iIntValue = (activeNetworkInfo != null ? Integer.valueOf(activeNetworkInfo.getSubtype()) : null).intValue();
        }
        int iB = b(iIntValue);
        return iB != -101 ? iB != 1 ? iB != 2 ? iB != 3 ? iB != 4 ? "UNKNOWN" : EventRuleEntity.ACCEPT_NET_5G : EventRuleEntity.ACCEPT_NET_4G : "3G" : "2G" : "WIFI";
    }

    @SuppressLint({"MissingPermission"})
    public final boolean d(@NotNull Context context) {
        NetworkInfo it;
        Intrinsics.checkParameterIsNotNull(context, "context");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (it = connectivityManager.getActiveNetworkInfo()) != null) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (it.isAvailable()) {
                    return true;
                }
                return it.isConnected();
            }
        } catch (Exception unused) {
            Logger.d(upn.b(), "NetworkUtil", "isNetworkConnected exception", null, null, 12, null);
        }
        return false;
    }

    public final boolean e(@Nullable Context context) {
        if (context != null) {
            return 2 == a(context);
        }
        Logger.d(upn.b(), "NetworkUtil", "isWifiNetwork, context is null, return it.", null, null, 12, null);
        return false;
    }

    public final void f(Context context, b connectListener) {
        if (netWorkStateReceiver == null) {
            netWorkStateReceiver = new NetworkStateReceiver(connectListener);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            context.registerReceiver(netWorkStateReceiver, intentFilter);
            Logger.b(upn.b(), "TrackUpload", "Register BroadcastReceiver", null, null, 12, null);
        }
    }

    public final void g(@NotNull Context context, @NotNull b connectListener) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(connectListener, "connectListener");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (networkCallbackImpl == null) {
                a aVar = new a(connectListener);
                networkCallbackImpl = aVar;
                if (connectivityManager != null) {
                    connectivityManager.registerDefaultNetworkCallback(aVar);
                }
                Logger.b(upn.b(), "TrackUpload", "Register ConnectivityManager", null, null, 12, null);
            }
        } catch (Exception e) {
            Logger.b(upn.b(), "TrackUpload", "registerNetworkListener exception: " + e.getMessage() + ", use registerReceiver way replace.", null, null, 12, null);
            f(context, connectListener);
        }
    }
}
