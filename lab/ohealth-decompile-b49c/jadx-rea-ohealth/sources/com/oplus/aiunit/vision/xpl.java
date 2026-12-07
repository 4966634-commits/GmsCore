package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.platform.account.webview.constant.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0011J\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0011¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/xpl;", "", "<init>", "()V", "Ljava/util/Date;", "date", "", "patten", "c", "(Ljava/util/Date;Ljava/lang/String;)Ljava/lang/String;", "", "timeStamp", "b", "(J)Ljava/lang/String;", "d", "str", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "path", "e", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", Constants.KEY_WEB_URL, "g", "(Ljava/lang/String;)J", "relativePath", "j", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", IDeviceEvent.FLAG_MAC, "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Z", "f", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class xpl {

    @NotNull
    public static final xpl a = new xpl();

    @NotNull
    public final String a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (!i(str)) {
            return str;
        }
        String strG = o6b.g(str);
        Intrinsics.checkNotNullExpressionValue(strG, "strToMD5(...)");
        String strSubstring = strG.substring(0, 8);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    public final String b(long timeStamp) {
        return c(new Date(timeStamp * 1000), "HH:mm yyyy/MM/dd");
    }

    @NotNull
    public final String c(@NotNull Date date, @NotNull String patten) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(patten, "patten");
        String str = new SimpleDateFormat(patten).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final String d(long timeStamp) {
        return c(new Date(timeStamp * 1000), "yyyy/MM/dd HH:mm:ss");
    }

    @NotNull
    public final String e(@NotNull Context context, @NotNull String path) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        String string = context.getString(com.heytap.health.watch.records.R$string.record_manager_storage_tag_phone_local);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return StringsKt.replace$default(path, "/storage/emulated/0", string, false, 4, (Object) null);
    }

    public final String f(String mac) {
        String strReplace$default = StringsKt.replace$default(mac, ":", "", false, 4, (Object) null);
        if (strReplace$default.length() < 4) {
            return "";
        }
        String strSubstring = strReplace$default.substring(strReplace$default.length() - 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final long g(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            String queryParameter = Uri.parse(url).getQueryParameter("fileId");
            if (queryParameter != null) {
                return Long.parseLong(queryParameter);
            }
            return 0L;
        } catch (Exception e) {
            a4h.e("StringUtil", "getFiledValue e " + e);
            return 0L;
        }
    }

    @Nullable
    public final String h() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null) {
            a4h.e("StringUtil", "getCurrentDeviceMac failed， device not connect");
            return null;
        }
        a4h.d("StringUtil", "getDeviceName: " + userDeviceInfoH.getDeviceName());
        String deviceName = userDeviceInfoH.getDeviceName();
        String mac = userDeviceInfoH.getMac();
        Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
        return deviceName + " " + f(mac);
    }

    public final boolean i(String mac) {
        return BluetoothAdapter.checkBluetoothAddress(mac);
    }

    @NotNull
    public final String j(@NotNull String relativePath) {
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        return StringsKt.replace$default(relativePath, "/storage/emulated/0/", "", false, 4, (Object) null);
    }
}
