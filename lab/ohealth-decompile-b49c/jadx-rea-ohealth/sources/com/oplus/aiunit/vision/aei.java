package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.oplus.aiunit.vision.aei;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/aei;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class aei {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/aei$a;", "", "<init>", "()V", "Lkotlin/Function0;", "", "onClickPosBtn", "d", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/app/Activity;", "context", "", "c", "(Landroid/app/Activity;)Z", "", "TAG", "Ljava/lang/String;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.aei$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static final void e(Ref.ObjectRef objectRef, final Function0 function0) {
            View viewInflate = LayoutInflater.from((Context) objectRef.element).inflate(com.heytap.health.base.R$layout.lib_base_statement_dialog, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            TextView textView = (TextView) viewInflate.findViewById(com.heytap.health.base.R$id.statement_ua_content);
            ((TextView) viewInflate.findViewById(com.heytap.health.base.R$id.statement_ua_title)).setVisibility(8);
            textView.setText(com.heytap.health.base.R$string.lib_base_cross_login_intercept);
            f2b.o("ShareInterceptHelper", "showInterceptDialog finally show dialog");
            new AlertDismissDialog.Builder((Context) objectRef.element).setView(viewInflate).setMessage("").setPositiveButton(com.heytap.health.base.R$string.lib_base_dialog_ok, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.zdi
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    aei.Companion.f(function0, dialogInterface, i);
                }
            }).setCancelable(false).create().show();
        }

        public static final void f(Function0 function0, DialogInterface dialogInterface, int i) {
            f2b.o("ShareInterceptHelper", "showInterceptDialog click ok");
            if (function0 != null) {
                function0.invoke();
            }
            dialogInterface.dismiss();
        }

        public final boolean c(Activity context) {
            return context == null || context.isFinishing() || context.isDestroyed();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [T, android.app.Activity, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v10, types: [T, java.lang.Object] */
        @JvmStatic
        public final void d(@Nullable final Function0<Unit> onClickPosBtn) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? L = bt.j().l();
            objectRef.element = L;
            f2b.o("ShareInterceptHelper", "showInterceptDialog,context:" + ((Object) L) + "}");
            if (c((Activity) objectRef.element)) {
                f2b.g("ShareInterceptHelper", "showInterceptDialog context == null, try second times");
                ?? ElementAt = bt.j().m().elementAt(RangesKt.coerceAtLeast(r1.size() - 2, 0));
                objectRef.element = ElementAt;
                if (c((Activity) ElementAt)) {
                    f2b.g("ShareInterceptHelper", "showInterceptDialog context still null, do nothing");
                    return;
                }
            }
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ydi
                @Override // java.lang.Runnable
                public final void run() {
                    aei.Companion.e(objectRef, onClickPosBtn);
                }
            });
        }

        public Companion() {
        }
    }

    @JvmStatic
    public static final void a(@Nullable Function0<Unit> function0) {
        INSTANCE.d(function0);
    }
}
