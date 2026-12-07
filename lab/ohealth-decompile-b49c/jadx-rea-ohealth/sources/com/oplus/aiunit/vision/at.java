package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Intent;
import android.support.v4.app.ActivityOptionsCompat;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/at;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class at {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/at$a;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "b", "(Landroid/app/Activity;)V", "Landroid/view/View;", "transitionView", "Landroid/support/v4/app/ActivityOptionsCompat;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/app/Activity;Landroid/view/View;)Landroid/support/v4/app/ActivityOptionsCompat;", "Landroid/content/Intent;", "intent", "c", "(Landroid/app/Activity;Landroid/content/Intent;Landroid/view/View;)V", "", "KEY_ACTIVITY_TRANSITION_TARGET_NAME", "Ljava/lang/String;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.at$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final ActivityOptionsCompat a(@NotNull Activity activity, @NotNull View transitionView) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(transitionView, "transitionView");
            Activity activityN = bt.j().n();
            if (!Intrinsics.areEqual(activityN, activity)) {
                f2b.c("ActivityTransitionUtil", "buildActivityTransitionOptions() error topAc=" + activityN + "; curAc=" + activity);
                return null;
            }
            f2b.c("ActivityTransitionUtil", "buildActivityTransitionOptions() activity=" + activity + "; tranViewName=" + transitionView);
            int id = transitionView.getId();
            StringBuilder sb = new StringBuilder();
            sb.append("CUS_TRANSITION_NAME");
            sb.append(id);
            String string = sb.toString();
            transitionView.setTransitionName(string);
            return ActivityOptionsCompat.makeSceneTransitionAnimation(activity, transitionView, string);
        }

        @JvmStatic
        public final void b(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            activity.getWindow().requestFeature(13);
            activity.setExitSharedElementCallback(new MaterialContainerTransformSharedElementCallback());
            activity.getWindow().setSharedElementsUseOverlay(false);
            activity.getWindow().setAllowEnterTransitionOverlap(true);
        }

        @JvmStatic
        public final void c(@NotNull Activity activity, @NotNull Intent intent, @NotNull View transitionView) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(transitionView, "transitionView");
            Activity activityN = bt.j().n();
            if (!Intrinsics.areEqual(activityN, activity)) {
                f2b.c("ActivityTransitionUtil", "startActivityWithTransition() error topAc=" + activityN + "; curAc=" + activity);
                return;
            }
            String str = "CUS_TRANSITION_NAME" + transitionView.getId();
            transitionView.setTransitionName(str);
            f2b.c("ActivityTransitionUtil", "startActivityWithTransition() activity=" + activity + "; tranViewName=" + str);
            intent.putExtra("CUS_TRANSITION_NAME", str);
            activity.startActivity(intent, ActivityOptions.makeSceneTransitionAnimation(activity, transitionView, str).toBundle());
        }

        public Companion() {
        }
    }

    @JvmStatic
    @Nullable
    public static final ActivityOptionsCompat a(@NotNull Activity activity, @NotNull View view) {
        return INSTANCE.a(activity, view);
    }

    @JvmStatic
    public static final void b(@NotNull Activity activity) {
        INSTANCE.b(activity);
    }

    @JvmStatic
    public static final void c(@NotNull Activity activity, @NotNull Intent intent, @NotNull View view) {
        INSTANCE.c(activity, intent, view);
    }
}
