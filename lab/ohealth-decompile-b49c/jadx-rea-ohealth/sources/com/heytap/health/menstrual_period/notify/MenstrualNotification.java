package com.heytap.health.menstrual_period.notify;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.core.os.BuildCompat;
import androidx.core.os.BundleCompat;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.menstrual_period.R$plurals;
import com.heytap.health.menstrual_period.R$string;
import com.heytap.health.menstrual_period.data.SymptomType;
import com.heytap.health.menstrual_period.ui.MenstrualDetailActivity;
import com.heytap.health.menstrual_period.ui.MenstrualSymptomStatActivity;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.s0c;
import com.oplus.aiunit.vision.ttb;
import com.oplus.aiunit.vision.v2b;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.wz;
import com.oplus.aiunit.vision.xyl;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J3\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/heytap/health/menstrual_period/notify/MenstrualNotification;", "", "<init>", "()V", "", "notifyType", "Landroid/os/Bundle;", "bundle", "", "d", "(ILandroid/os/Bundle;)V", "predictDays", "k", "(I)V", "j", CmcdData.STREAM_TYPE_LIVE, "(Landroid/os/Bundle;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAMING_FORMAT_HLS, "g", "f", "e", "notifyId", "", DBHealthReviewPlan.TITLE, DataCollection.CONTENT, "Landroid/content/Intent;", CmcdData.OBJECT_TYPE_MANIFEST, "(ILjava/lang/String;Ljava/lang/String;Landroid/content/Intent;)V", "Landroid/content/Context;", "context", "c", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualNotification.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualNotification.kt\ncom/heytap/health/menstrual_period/notify/MenstrualNotification\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,293:1\n1#2:294\n*E\n"})
/* loaded from: classes10.dex */
public final class MenstrualNotification {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    public MenstrualNotification() {
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        this.context = contextA;
    }

    public static /* synthetic */ void n(MenstrualNotification menstrualNotification, int i, String str, String str2, Intent intent, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            intent = null;
        }
        menstrualNotification.m(i, str, str2, intent);
    }

    public final void c(Context context) {
        String string = context.getString(R$string.health_menstrual_period_notify_channel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        NotificationChannel notificationChannel = new NotificationChannel("new_record_channel_id", string, 3);
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    public final void d(int notifyType, @Nullable Bundle bundle) {
        switch (notifyType) {
            case 20010:
                j();
                v2b.e("MenstrualNotification", "dataLog: " + wz.j());
                break;
            case 20011:
                i();
                v2b.e("MenstrualNotification", "dataLog: " + wz.g());
                break;
            case 20012:
                g();
                v2b.e("MenstrualNotification", "dataLog: " + wz.d());
                break;
            case 20013:
                e();
                v2b.e("MenstrualNotification", "dataLog: " + wz.a());
                break;
            case 20014:
                l(bundle);
                break;
        }
    }

    public final void e() {
        String string = this.context.getString(R$string.health_menstrual_notify_delay_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.context.getString(R$string.health_menstrual_notify_delay_text);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        n(this, 20013, string, string2, null, 8, null);
    }

    public final void f() {
        String string = this.context.getString(R$string.health_menstrual_notify_end_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.context.getString(R$string.health_menstrual_notify_end_text);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        n(this, 20012, string, string2, null, 8, null);
    }

    public final void g() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.e()), null, null, new MenstrualNotification$notifyEndTimeWithCheck$1(this, null), 3, null);
    }

    public final void h() {
        String string = this.context.getString(R$string.health_menstrual_notify_first_day_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.context.getString(R$string.health_menstrual_notify_first_day_text);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        n(this, 20011, string, string2, null, 8, null);
    }

    public final void i() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.e()), null, null, new MenstrualNotification$notifyFirstDayTimeWithCheck$1(this, null), 3, null);
    }

    public final void j() {
        boolean zF3 = ttb.a(lo4.managerApi.getCurrActiveMac()).f3();
        f2b.o("MenstrualNotification", "isSupportMenstrualAlgor = " + zF3);
        if (zF3) {
            f2b.o("MenstrualNotification", "devices that support the algorithm do not display");
            return;
        }
        String string = this.context.getString(R$string.health_menstrual_period_notify_predict_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.context.getString(R$string.health_menstrual_period_notify_predict_text);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        n(this, 20010, string, string2, null, 8, null);
    }

    public final void k(int predictDays) {
        String string = this.context.getString(R$string.health_menstrual_period_notify_predict_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        n(this, 20010, string, w0h.h(R$plurals.health_menstrual_period_notify_predict, predictDays), null, 8, null);
    }

    public final void l(Bundle bundle) {
        SymptomType symptomType;
        String string = this.context.getString(R$string.health_menstrual_notify_symptom_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Object obj = null;
        if (bundle != null) {
            try {
                symptomType = (SymptomType) BundleCompat.getSerializable(bundle, "key_symptom_type", SymptomType.class);
            } catch (Exception e) {
                f2b.g("MenstrualNotification", "notifySymptom getSerializable error " + e.getMessage());
                return;
            }
        } else {
            symptomType = null;
        }
        SymptomType.SymptomValueBase symptomValueBase = bundle != null ? (SymptomType.SymptomValueBase) BundleCompat.getSerializable(bundle, "key_symptom_type_value_base", SymptomType.SymptomValueBase.class) : null;
        if (symptomType == null || symptomValueBase == null) {
            f2b.g("MenstrualNotification", "notifySymptom. symptomType=" + symptomType + ", valueBase=" + symptomValueBase);
            return;
        }
        Iterator it = SymptomType.transBitToSymptomValue$default(symptomType, 0, 1, null).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((SymptomType.SymptomValueBase) next).getBitPos() == symptomValueBase.getBitPos()) {
                obj = next;
                break;
            }
        }
        SymptomType.SymptomValueBase symptomValueBase2 = (SymptomType.SymptomValueBase) obj;
        if (symptomValueBase2 == null) {
            f2b.g("MenstrualNotification", "notifySymptom. newValueBase is null");
            return;
        }
        SymptomType symptomType2 = symptomType;
        SymptomType symptomTypeG = new xyl().g(symptomType2.getTypeValue().getType(), symptomType2.getValue(), symptomType2.getModifiedTime(), symptomType2.getCreateTime());
        Context context = this.context;
        String string2 = context.getString(R$string.health_menstrual_notify_symptom_text, context.getString(symptomTypeG.getTextId()));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        m(20014, string, string2, MenstrualSymptomStatActivity.INSTANCE.a(this.context, symptomTypeG, symptomValueBase2));
    }

    public final void m(int notifyId, String title, String content, Intent i) {
        int i2 = BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE;
        if (i == null) {
            i = new Intent(this.context, (Class<?>) MenstrualDetailActivity.class);
        }
        PendingIntent activity = PendingIntent.getActivity(this.context, 0, i, i2);
        c(this.context);
        NotificationCompat.Builder autoCancel = new NotificationCompat.Builder(this.context, "new_record_channel_id").setSmallIcon(R$mipmap.lib_base_ic_launcher).setContentTitle(title).setContentText(content).setContentIntent(activity).setPriority(0).setAutoCancel(true);
        Intrinsics.checkNotNullExpressionValue(autoCancel, "setAutoCancel(...)");
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(this.context);
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(...)");
        if (ContextCompat.checkSelfPermission(this.context, "android.permission.POST_NOTIFICATIONS") != 0) {
            return;
        }
        notificationManagerCompatFrom.notify(notifyId, autoCancel.build());
        s0c.a(System.currentTimeMillis());
        f2b.o("MenstrualNotification", "Notification show");
    }
}
