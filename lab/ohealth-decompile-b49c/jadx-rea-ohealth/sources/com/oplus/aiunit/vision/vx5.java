package com.oplus.aiunit.vision;

import android.os.Build;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u000f\u0010\u0005\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0002\"'\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b8\u0006¢\u0006\f\n\u0004\b\u0001\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "c", "b", "d", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "getLimitList", "()Ljava/util/ArrayList;", "limitList", "sleep_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class vx5 {

    @NotNull
    public static final ArrayList<String> a = CollectionsKt.arrayListOf("PHN110", "PFEM10", "PGEM10", "PHY110", "PHZ110", "PJJ110");

    public static final boolean a() {
        boolean z = c() || b() || d();
        f2b.o("DeviceInfoUtils", "unprocessed:" + z);
        return z;
    }

    public static final boolean b() {
        if (!StringsKt.equals("PHB110", Build.MODEL, true)) {
            return false;
        }
        f2b.o("DeviceInfoUtils", "isOnePlus11");
        return true;
    }

    public static final boolean c() {
        if (!StringsKt.equals("LE2100", Build.MODEL, true)) {
            return false;
        }
        f2b.o("DeviceInfoUtils", "isOnePlus9R");
        return true;
    }

    public static final boolean d() {
        return a.contains(Build.MODEL);
    }
}
