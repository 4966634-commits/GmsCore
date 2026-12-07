package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/wg7;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "", "c", "(Ljava/lang/String;)V", "", "b", "(Ljava/lang/String;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/String;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class wg7 {

    @NotNull
    public static final wg7 a = new wg7();

    public final String a(String mac) {
        String ssoid = bm.a().getSsoid();
        if (ssoid == null) {
            ssoid = "";
        }
        String string = StringsKt.trim((CharSequence) mac).toString();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String upperCase = string.toUpperCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String strD = zpl.d(ssoid + upperCase + "FatMaxRecordReportSupport");
        return strD == null ? "" : strD;
    }

    public final boolean b(@Nullable String mac) {
        return (mac == null || mac.length() == 0 || hnh.m("fat_max_record_report_support").p(a(mac), 0) != 1) ? false : true;
    }

    public final void c(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        if (mac.length() == 0) {
            return;
        }
        hnh.m("fat_max_record_report_support").z(a(mac), 1);
        f2b.o("FatMaxRecordSupport", "mark FatMax record reported, mac=" + d7b.a(mac));
    }
}
