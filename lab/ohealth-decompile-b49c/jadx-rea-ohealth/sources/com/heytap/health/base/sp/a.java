package com.heytap.health.base.sp;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.health.base.sp.MultiProgressDataStoreRepository;
import com.heytap.health.base.task.ThreadUtils;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.euj;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i1f;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.z6b;
import com.tencent.mmkv.MMKVLogLevel;
import com.tencent.mmkv.MMKVRecoverStrategic;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/base/sp/a;", "Lcom/oplus/aiunit/vision/z6b;", "<init>", "()V", "", "mmapID", "Lcom/tencent/mmkv/MMKVRecoverStrategic;", "b", "(Ljava/lang/String;)Lcom/tencent/mmkv/MMKVRecoverStrategic;", "c", "", "d", "()Z", "Lcom/tencent/mmkv/MMKVLogLevel;", DBPhysicalMentalAchievement.LEVEL, "file", "", "line", "function", "message", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/tencent/mmkv/MMKVLogLevel;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "errorStr", "f", "(Ljava/lang/String;)V", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class a implements z6b {
    public static final void g(String str, String str2, String str3) {
        MultiProgressDataStoreRepository.Companion aVar = MultiProgressDataStoreRepository.INSTANCE;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        MultiProgressDataStoreRepository multiProgressDataStoreRepositoryA = aVar.a(contextA, "MMKV_ERROR");
        long jM = multiProgressDataStoreRepositoryA.m(c0f.a() + "_report_timestamp", 0L);
        long jM2 = multiProgressDataStoreRepositoryA.m(c0f.a() + "_error_count", 0L);
        if (System.currentTimeMillis() - jM <= 86400000) {
            multiProgressDataStoreRepositoryA.s(c0f.a() + "_error_count", jM2 + 1);
            return;
        }
        pqc.c().a("type", "MMKV_ERROR").a("SpBackupPWEmpty", 0).a("processName", c0f.a()).a("MMKV", "MMKV_ERROR").a(DataCollection.COUNT, Long.valueOf(jM2 + 1)).a("spName", str).a("spKey", str2).a(NotificationCompat.CATEGORY_MESSAGE, str3).b();
        multiProgressDataStoreRepositoryA.s(c0f.a() + "_report_timestamp", System.currentTimeMillis());
        multiProgressDataStoreRepositoryA.s(c0f.a() + "_error_count", 0L);
    }

    @Override // com.oplus.aiunit.vision.z6b
    public void a(@NotNull MMKVLogLevel level, @NotNull String file, int line, @NotNull String function, @NotNull String message) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(message, "message");
        String strB = euj.b();
        String strA = euj.a();
        StringBuilder sb = new StringBuilder();
        sb.append("mmkv - ");
        sb.append("file : ");
        sb.append(file);
        sb.append("; line: ");
        sb.append(line);
        sb.append(", function: ");
        sb.append(function);
        sb.append(", level: ");
        sb.append(level);
        sb.append(", message: ");
        sb.append(message);
        sb.append(", name: ");
        sb.append(strB);
        sb.append(", key: ");
        sb.append(strA);
        if (level == MMKVLogLevel.LevelError) {
            f2b.o("MMKVLogHandler", sb.toString());
            if (i1f.c()) {
                return;
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            f(string);
        }
    }

    @Override // com.oplus.aiunit.vision.z6b
    @NotNull
    public MMKVRecoverStrategic b(@NotNull String mmapID) {
        Intrinsics.checkNotNullParameter(mmapID, "mmapID");
        f2b.o("MMKVLogHandler", "onMMKVCRCCheckFail:" + mmapID);
        return MMKVRecoverStrategic.OnErrorDiscard;
    }

    @Override // com.oplus.aiunit.vision.z6b
    @NotNull
    public MMKVRecoverStrategic c(@NotNull String mmapID) {
        Intrinsics.checkNotNullParameter(mmapID, "mmapID");
        f2b.o("MMKVLogHandler", "onMMKVFileLengthError:" + mmapID);
        return MMKVRecoverStrategic.OnErrorDiscard;
    }

    @Override // com.oplus.aiunit.vision.z6b
    public boolean d() {
        return true;
    }

    public final synchronized void f(final String errorStr) {
        final String strB = euj.b();
        final String strA = euj.a();
        ThreadUtils.doInBackground("MMKV_ERROR", new Runnable() { // from class: com.oplus.aiunit.vision.a7b
            @Override // java.lang.Runnable
            public final void run() {
                com.heytap.health.base.sp.a.g(strB, strA, errorStr);
            }
        });
    }
}
