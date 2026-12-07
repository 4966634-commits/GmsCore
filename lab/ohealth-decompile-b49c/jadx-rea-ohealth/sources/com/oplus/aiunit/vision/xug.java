package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0003R\u001a\u0010\u0016\u001a\u00020\u00118\u0006X\u0086D¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/xug;", "", "<init>", "()V", "", "titleId", "contentId", "positiveStrId", "layoutId", "", "trackReport", "Lkotlin/Function1;", "", "resultCallback", "f", "(IIIIZLkotlin/jvm/functions/Function1;)Z", "j", "", "b", "Ljava/lang/String;", CmcdData.STREAM_TYPE_LIVE, "()Ljava/lang/String;", "TAG", "Landroidx/appcompat/app/AlertDialog;", "c", "Landroidx/appcompat/app/AlertDialog;", "mDialog", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class xug {

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static AlertDialog mDialog;

    @NotNull
    public static final xug a = new xug();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String TAG = "RemindPrepareDialog";
    public static final int d = 8;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/xug$a", "Lcom/oplus/aiunit/vision/ls;", "Landroid/app/Activity;", "activity", "", "onActivityDestroyed", "(Landroid/app/Activity;)V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements ls {
        public final /* synthetic */ Activity i;

        public a(Activity activity) {
            this.i = activity;
        }

        @Override // com.oplus.aiunit.vision.ls, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (Intrinsics.areEqual(activity, this.i)) {
                xug xugVar = xug.a;
                f2b.o(xugVar.l(), "activity destroyed, dismiss dialog: " + activity.getClass().getSimpleName());
                xugVar.j();
            }
            super.onActivityDestroyed(activity);
        }
    }

    public static final void g(Function1 function1, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        function1.invoke(Boolean.FALSE);
        dialog.dismiss();
    }

    public static final void h(Function1 function1, boolean z, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        function1.invoke(Boolean.TRUE);
        dialog.dismiss();
        if (z) {
            u03.a.z();
        }
    }

    public static final void i(Activity activity, a aVar, DialogInterface dialogInterface) {
        f2b.c(TAG, "dialog dismiss");
        activity.getApplication().unregisterActivityLifecycleCallbacks(aVar);
        mDialog = null;
    }

    public static final void k(AlertDialog alertDialog) {
        if (alertDialog.isShowing()) {
            alertDialog.dismiss();
        }
    }

    public final boolean f(int titleId, int contentId, int positiveStrId, int layoutId, final boolean trackReport, @NotNull final Function1<? super Boolean, Unit> resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        AlertDialog alertDialog = mDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            f2b.v(TAG, "dialog is showing");
            return true;
        }
        final Activity activityL = bt.j().l();
        if (activityL == null) {
            f2b.v(TAG, "topActivity is null, cannot show dialog");
            return false;
        }
        String simpleName = activityL.getClass().getSimpleName();
        if (activityL.isDestroyed() || activityL.isFinishing()) {
            f2b.v(TAG, "topActivity is finishing: " + simpleName);
            return false;
        }
        if (!TextUtils.equals(simpleName, "MainActivity")) {
            f2b.o(TAG, "topActivity is not mainActivity name=" + simpleName + ", return");
            return false;
        }
        final a aVar = new a(activityL);
        activityL.getApplication().registerActivityLifecycleCallbacks(aVar);
        AlertDismissDialog.Builder builder = new AlertDismissDialog.Builder(activityL);
        builder.setTitle(titleId);
        builder.setMessage(contentId);
        builder.setNegativeButton(activityL.getString(com.heytap.health.health_base.R$string.health_base_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.tug
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                xug.g(resultCallback, dialogInterface, i);
            }
        });
        builder.setPositiveButton(activityL.getString(positiveStrId), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.uug
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                xug.h(resultCallback, trackReport, dialogInterface, i);
            }
        });
        builder.setView(layoutId);
        builder.setCancelable(false);
        builder.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.vug
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                xug.i(activityL, aVar, dialogInterface);
            }
        });
        mDialog = builder.show();
        if (trackReport) {
            u03.a.V();
        }
        return true;
    }

    public final void j() {
        final AlertDialog alertDialog = mDialog;
        if (alertDialog != null) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.wug
                @Override // java.lang.Runnable
                public final void run() {
                    xug.k(alertDialog);
                }
            });
        }
    }

    @NotNull
    public final String l() {
        return TAG;
    }
}
