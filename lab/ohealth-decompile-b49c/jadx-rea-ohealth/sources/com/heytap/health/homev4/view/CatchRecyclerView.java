package com.heytap.health.homev4.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001:\u0005\u0019\u001a\u001b\u001c\u001dB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ7\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/homev4/view/CatchRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "changed", CmcdData.STREAM_TYPE_LIVE, "t", "r", "b", "", "onLayout", "(ZIIII)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "RecyclerViewException", "SettingRecyclerViewException", "InsightRecyclerViewException", "HomeRecyclerViewException", "OperationRecyclerViewException", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public class CatchRecyclerView extends RecyclerView {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/homev4/view/CatchRecyclerView$HomeRecyclerViewException;", "Lcom/heytap/health/homev4/view/CatchRecyclerView$RecyclerViewException;", "message", "", "page", "tag", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HomeRecyclerViewException extends RecyclerViewException {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HomeRecyclerViewException(@NotNull String message, @Nullable String str, @Nullable String str2, @Nullable Throwable th) {
            super(message, str, str2, th);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/homev4/view/CatchRecyclerView$InsightRecyclerViewException;", "Lcom/heytap/health/homev4/view/CatchRecyclerView$RecyclerViewException;", "message", "", "page", "tag", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InsightRecyclerViewException extends RecyclerViewException {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InsightRecyclerViewException(@NotNull String message, @Nullable String str, @Nullable String str2, @Nullable Throwable th) {
            super(message, str, str2, th);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/homev4/view/CatchRecyclerView$OperationRecyclerViewException;", "Lcom/heytap/health/homev4/view/CatchRecyclerView$RecyclerViewException;", "message", "", "page", "tag", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OperationRecyclerViewException extends RecyclerViewException {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OperationRecyclerViewException(@NotNull String message, @Nullable String str, @Nullable String str2, @Nullable Throwable th) {
            super(message, str, str2, th);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0017\u0018\u00002\u00060\u0001j\u0002`\u0002B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000e\u001a\u00020\u0004H\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/homev4/view/CatchRecyclerView$RecyclerViewException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "message", "", "page", "tag", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "getPage", "()Ljava/lang/String;", "getTag", "toString", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class RecyclerViewException extends RuntimeException {
        public static final int $stable = 8;

        @Nullable
        private final String page;

        @Nullable
        private final String tag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecyclerViewException(@NotNull String message, @Nullable String str, @Nullable String str2, @Nullable Throwable th) {
            super(message, th);
            Intrinsics.checkNotNullParameter(message, "message");
            this.page = str;
            this.tag = str2;
        }

        @Nullable
        public final String getPage() {
            return this.page;
        }

        @Nullable
        public final String getTag() {
            return this.tag;
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            String message = getMessage();
            String str = this.page;
            String str2 = this.tag;
            Throwable cause = getCause();
            return StringsKt.trimIndent("\n                RecyclerViewException: " + message + "\n                page: " + str + "\n                tag: " + str2 + "\n                Cause: " + (cause != null ? cause.toString() : null) + "\n            ");
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/homev4/view/CatchRecyclerView$SettingRecyclerViewException;", "Lcom/heytap/health/homev4/view/CatchRecyclerView$RecyclerViewException;", "message", "", "page", "tag", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SettingRecyclerViewException extends RecyclerViewException {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SettingRecyclerViewException(@NotNull String message, @Nullable String str, @Nullable String str2, @Nullable Throwable th) {
            super(message, str, str2, th);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CatchRecyclerView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "CatchRecyclerView";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) {
        try {
            super.onLayout(changed, l, t, r, b);
        } catch (Throwable th) {
            Context context = getContext();
            String simpleName = context != null ? context.getClass().getSimpleName() : null;
            Object tag = getTag();
            String string = tag != null ? tag.toString() : null;
            f2b.g(this.TAG, "onLayout error. page=" + simpleName + ", tag=" + string);
            if (string != null) {
                switch (string.hashCode()) {
                    case -2036753555:
                        if (string.equals("health_setting")) {
                            throw new SettingRecyclerViewException("setting", simpleName, string, th);
                        }
                        break;
                    case 419646825:
                        if (string.equals("card_insight")) {
                            throw new InsightRecyclerViewException("insight", simpleName, string, th);
                        }
                        break;
                    case 499845793:
                        if (string.equals("homev4_recycler")) {
                            throw new HomeRecyclerViewException("home", simpleName, string, th);
                        }
                        break;
                    case 1496823544:
                        if (string.equals("card_operation")) {
                            throw new OperationRecyclerViewException(zzfjs.zzaD, simpleName, string, th);
                        }
                        break;
                }
            }
            throw new RecyclerViewException("onLayout error", simpleName, string, th);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CatchRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "CatchRecyclerView";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CatchRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "CatchRecyclerView";
    }
}
