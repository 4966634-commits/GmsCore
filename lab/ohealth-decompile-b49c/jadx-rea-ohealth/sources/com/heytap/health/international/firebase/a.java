package com.heytap.health.international.firebase;

import android.os.Process;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.ola;
import com.oplus.aiunit.vision.tr7;
import com.oplus.aiunit.vision.wc7;
import com.oplus.aiunit.vision.xim;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\n\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\tJ#\u0010\u000b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\tJ+\u0010\r\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/international/firebase/a;", "Lcom/oplus/aiunit/vision/wc7;", "<init>", "()V", "", "tag", NotificationCompat.CATEGORY_MESSAGE, "", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, DBPhysicalMentalAchievement.LEVEL, "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "b", "I", "pid", "firebase_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class a extends wc7 {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b, reason: from kotlin metadata */
    public final int pid = Process.myPid();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/international/firebase/a$a;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "firebase_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.international.firebase.a$a, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            f2b.c("LogImpl", "init");
            tr7.a().e(xim.i());
            wc7.d(new a());
            ola olaVar = new ola();
            String strL = xim.l();
            Intrinsics.checkNotNullExpressionValue(strL, "getOtaVersion(...)");
            olaVar.a("ota_version", strL);
            olaVar.a("progress", c0f.a());
            String strH = ml0.h();
            Intrinsics.checkNotNullExpressionValue(strH, "getVersionName(...)");
            olaVar.a(DBTableConstants.ECGRecordTable.APPVERSION, strH);
        }

        public Companion() {
        }
    }

    @Override // com.oplus.aiunit.vision.wc7
    public void a(@Nullable String tag, @Nullable String msg) {
        if (msg != null) {
            f(tag, msg, ExifInterface.LONGITUDE_EAST);
        }
    }

    @Override // com.oplus.aiunit.vision.wc7
    public void c(@Nullable String tag, @Nullable String msg) {
        if (msg != null) {
            f(tag, msg, "I");
        }
    }

    @Override // com.oplus.aiunit.vision.wc7
    public void e(@Nullable String tag, @Nullable String msg) {
        if (msg != null) {
            f(tag, msg, ExifInterface.LONGITUDE_WEST);
        }
    }

    public final void f(String tag, String msg, String level) {
        if (tag == null) {
            tag = "N";
        }
        String name = Thread.currentThread().getName();
        long id = Thread.currentThread().getId();
        tr7.a().c(level + " " + this.pid + " " + id + "[" + name + "] " + tag + ": " + msg);
    }
}
