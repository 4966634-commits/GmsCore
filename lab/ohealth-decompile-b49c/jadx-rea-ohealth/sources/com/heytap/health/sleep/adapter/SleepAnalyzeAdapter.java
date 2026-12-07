package com.heytap.health.sleep.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.lib_chart.R$color;
import com.heytap.health.sleep.R$drawable;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.adapter.SleepAnalyzeAdapter;
import com.heytap.health.sleep.view.DoubleProgressView;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.j55;
import com.oplus.aiunit.vision.j8j;
import com.oplus.aiunit.vision.nw9;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.r3j;
import com.oplus.aiunit.vision.vxi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003=>?B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00142\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010'\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J7\u0010,\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010)\u001a\u00020\"2\u0006\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020%H\u0002¢\u0006\u0004\b,\u0010(J7\u00100\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020\"2\u0006\u0010/\u001a\u00020%H\u0002¢\u0006\u0004\b0\u0010(J?\u00105\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u00101\u001a\u00020\"2\u0006\u00102\u001a\u00020\"2\u0006\u00103\u001a\u00020\"2\u0006\u00104\u001a\u00020%H\u0002¢\u0006\u0004\b5\u00106R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lcom/heytap/health/sleep/adapter/SleepAnalyzeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/content/Context;", "context", "", "Lcom/oplus/aiunit/vision/r3j;", "mData", "Lcom/oplus/aiunit/vision/nw9;", "analyzeClickListener", "<init>", "(Landroid/content/Context;Ljava/util/List;Lcom/oplus/aiunit/vision/nw9;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemViewType", "(I)I", "getItemCount", "()I", "", "data", "C", "(Ljava/util/List;)V", "sleepFrgBean", "Lcom/oplus/aiunit/vision/j8j;", "sleepProgressBean", "Landroid/widget/TextView;", "tvDeepSleepValue", "tvDeepSleepStatus", "Lcom/heytap/health/sleep/view/DoubleProgressView;", "deepSleepProgressView", "z", "(Lcom/oplus/aiunit/vision/r3j;Lcom/oplus/aiunit/vision/j8j;Landroid/widget/TextView;Landroid/widget/TextView;Lcom/heytap/health/sleep/view/DoubleProgressView;)V", "tvLightSleepValue", "tvLightSleepStatus", "lightSleepProgressView", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "tvRemSleepValue", "tvRemSleepStatus", "remSleepProgressView", "B", "tvWakeSleepValue", "tvWakeSleepStatus", "tvWakeSleepStatus2", "wakeSleepProgressView", "D", "(Lcom/oplus/aiunit/vision/r3j;Lcom/oplus/aiunit/vision/j8j;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Lcom/heytap/health/sleep/view/DoubleProgressView;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "j", "Ljava/util/List;", "k", "Lcom/oplus/aiunit/vision/nw9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "b", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepAnalyzeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public List<r3j> mData;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public final nw9 analyzeClickListener;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0092\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u00020\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\"\u0010\u001e\u001a\u00020\u00178\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\"\u001a\u00020\u00178\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\"\u0010&\u001a\u00020\u00178\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dR\"\u0010*\u001a\u00020\u00178\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0019\u001a\u0004\b(\u0010\u001b\"\u0004\b)\u0010\u001dR\"\u00102\u001a\u00020+8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00106\u001a\u00020+8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b3\u0010-\u001a\u0004\b4\u0010/\"\u0004\b5\u00101R\"\u0010:\u001a\u00020+8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b7\u0010-\u001a\u0004\b8\u0010/\"\u0004\b9\u00101R\"\u0010>\u001a\u00020+8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b;\u0010-\u001a\u0004\b<\u0010/\"\u0004\b=\u00101R\"\u0010B\u001a\u00020+8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b?\u0010-\u001a\u0004\b@\u0010/\"\u0004\bA\u00101R\"\u0010F\u001a\u00020+8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bC\u0010-\u001a\u0004\bD\u0010/\"\u0004\bE\u00101R\"\u0010J\u001a\u00020+8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bG\u0010-\u001a\u0004\bH\u0010/\"\u0004\bI\u00101R\"\u0010N\u001a\u00020+8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bK\u0010-\u001a\u0004\bL\u0010/\"\u0004\bM\u00101R\"\u0010R\u001a\u00020+8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bO\u0010-\u001a\u0004\bP\u0010/\"\u0004\bQ\u00101R\"\u0010V\u001a\u00020+8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bS\u0010-\u001a\u0004\bT\u0010/\"\u0004\bU\u00101R\"\u0010Z\u001a\u00020+8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bW\u0010-\u001a\u0004\bX\u0010/\"\u0004\bY\u00101R\"\u0010b\u001a\u00020[8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010f\u001a\u00020[8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bc\u0010]\u001a\u0004\bd\u0010_\"\u0004\be\u0010aR\"\u0010j\u001a\u00020[8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bg\u0010]\u001a\u0004\bh\u0010_\"\u0004\bi\u0010aR\"\u0010n\u001a\u00020[8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bk\u0010]\u001a\u0004\bl\u0010_\"\u0004\bm\u0010a¨\u0006o"}, d2 = {"Lcom/heytap/health/sleep/adapter/SleepAnalyzeAdapter$a;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/sleep/adapter/SleepAnalyzeAdapter;Landroid/view/View;)V", "", "position", "", "H", "(I)V", "Landroid/widget/RelativeLayout;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/RelativeLayout;", "getRvSleepFrg", "()Landroid/widget/RelativeLayout;", "setRvSleepFrg", "(Landroid/widget/RelativeLayout;)V", "rvSleepFrg", "j", "getRlNapSleepTime", "setRlNapSleepTime", "rlNapSleepTime", "Landroidx/constraintlayout/widget/ConstraintLayout;", "k", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getRlDeepSleepTime", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "setRlDeepSleepTime", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "rlDeepSleepTime", CmcdData.STREAM_TYPE_LIVE, "getRlLightSleepTime", "setRlLightSleepTime", "rlLightSleepTime", CmcdData.OBJECT_TYPE_MANIFEST, "getRlRemSleepTime", "setRlRemSleepTime", "rlRemSleepTime", "n", "getRlWakeSleepTime", "setRlWakeSleepTime", "rlWakeSleepTime", "Landroid/widget/TextView;", "o", "Landroid/widget/TextView;", "getTvDeepSleepStatus", "()Landroid/widget/TextView;", "setTvDeepSleepStatus", "(Landroid/widget/TextView;)V", "tvDeepSleepStatus", TtmlNode.TAG_P, "getTvLightSleepStatus", "setTvLightSleepStatus", "tvLightSleepStatus", "q", "getTvRemSleepStatus", "setTvRemSleepStatus", "tvRemSleepStatus", "r", "getTvWakeSleepStatus", "setTvWakeSleepStatus", "tvWakeSleepStatus", CmcdData.STREAMING_FORMAT_SS, "getTvWakeSleepStatus2", "setTvWakeSleepStatus2", "tvWakeSleepStatus2", "t", "J", "setTvSleepFrgTime", "tvSleepFrgTime", "u", "getTvNapSleepTimeValue", "setTvNapSleepTimeValue", "tvNapSleepTimeValue", "v", "getTvDeepSleepValue", "setTvDeepSleepValue", "tvDeepSleepValue", "w", "getTvLightSleepValue", "setTvLightSleepValue", "tvLightSleepValue", "x", "getTvRemSleepValue", "setTvRemSleepValue", "tvRemSleepValue", "y", "getTvWakeSleepValue", "setTvWakeSleepValue", "tvWakeSleepValue", "Lcom/heytap/health/sleep/view/DoubleProgressView;", "z", "Lcom/heytap/health/sleep/view/DoubleProgressView;", "getDeepSleepProgressView", "()Lcom/heytap/health/sleep/view/DoubleProgressView;", "setDeepSleepProgressView", "(Lcom/heytap/health/sleep/view/DoubleProgressView;)V", "deepSleepProgressView", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getLightSleepProgressView", "setLightSleepProgressView", "lightSleepProgressView", "B", "getRemSleepProgressView", "setRemSleepProgressView", "remSleepProgressView", "C", "getWakeSleepProgressView", "setWakeSleepProgressView", "wakeSleepProgressView", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public class a extends RecyclerView.ViewHolder {

        /* renamed from: A, reason: from kotlin metadata */
        @NotNull
        public DoubleProgressView lightSleepProgressView;

        /* renamed from: B, reason: from kotlin metadata */
        @NotNull
        public DoubleProgressView remSleepProgressView;

        /* renamed from: C, reason: from kotlin metadata */
        @NotNull
        public DoubleProgressView wakeSleepProgressView;
        public final /* synthetic */ SleepAnalyzeAdapter D;

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public RelativeLayout rvSleepFrg;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public RelativeLayout rlNapSleepTime;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public ConstraintLayout rlDeepSleepTime;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public ConstraintLayout rlLightSleepTime;

        /* renamed from: m, reason: from kotlin metadata */
        @NotNull
        public ConstraintLayout rlRemSleepTime;

        /* renamed from: n, reason: from kotlin metadata */
        @NotNull
        public ConstraintLayout rlWakeSleepTime;

        /* renamed from: o, reason: from kotlin metadata */
        @NotNull
        public TextView tvDeepSleepStatus;

        /* renamed from: p, reason: from kotlin metadata */
        @NotNull
        public TextView tvLightSleepStatus;

        /* renamed from: q, reason: from kotlin metadata */
        @NotNull
        public TextView tvRemSleepStatus;

        /* renamed from: r, reason: from kotlin metadata */
        @NotNull
        public TextView tvWakeSleepStatus;

        /* renamed from: s, reason: from kotlin metadata */
        @NotNull
        public TextView tvWakeSleepStatus2;

        /* renamed from: t, reason: from kotlin metadata */
        @NotNull
        public TextView tvSleepFrgTime;

        /* renamed from: u, reason: from kotlin metadata */
        @NotNull
        public TextView tvNapSleepTimeValue;

        /* renamed from: v, reason: from kotlin metadata */
        @NotNull
        public TextView tvDeepSleepValue;

        /* renamed from: w, reason: from kotlin metadata */
        @NotNull
        public TextView tvLightSleepValue;

        /* renamed from: x, reason: from kotlin metadata */
        @NotNull
        public TextView tvRemSleepValue;

        /* renamed from: y, reason: from kotlin metadata */
        @NotNull
        public TextView tvWakeSleepValue;

        /* renamed from: z, reason: from kotlin metadata */
        @NotNull
        public DoubleProgressView deepSleepProgressView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull SleepAnalyzeAdapter sleepAnalyzeAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.D = sleepAnalyzeAdapter;
            View viewFindViewById = itemView.findViewById(R$id.rv_sleep_frg);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.rvSleepFrg = (RelativeLayout) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.rl_nap_sleep_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.rlNapSleepTime = (RelativeLayout) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.rl_deep_sleep_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.rlDeepSleepTime = (ConstraintLayout) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.rl_light_sleep_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.rlLightSleepTime = (ConstraintLayout) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.rl_rem_sleep_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.rlRemSleepTime = (ConstraintLayout) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R$id.rl_wake_sleep_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.rlWakeSleepTime = (ConstraintLayout) viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(R$id.tv_deep_sleep_status);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.tvDeepSleepStatus = (TextView) viewFindViewById7;
            View viewFindViewById8 = itemView.findViewById(R$id.tv_light_sleep_status);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.tvLightSleepStatus = (TextView) viewFindViewById8;
            View viewFindViewById9 = itemView.findViewById(R$id.tv_rem_sleep_status);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.tvRemSleepStatus = (TextView) viewFindViewById9;
            View viewFindViewById10 = itemView.findViewById(R$id.tv_wake_sleep_status);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.tvWakeSleepStatus = (TextView) viewFindViewById10;
            View viewFindViewById11 = itemView.findViewById(R$id.tv_wake_sleep_status2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.tvWakeSleepStatus2 = (TextView) viewFindViewById11;
            View viewFindViewById12 = itemView.findViewById(R$id.tv_sleep_frg_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.tvSleepFrgTime = (TextView) viewFindViewById12;
            View viewFindViewById13 = itemView.findViewById(R$id.tv_nap_sleep_time_value);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
            this.tvNapSleepTimeValue = (TextView) viewFindViewById13;
            View viewFindViewById14 = itemView.findViewById(R$id.tv_deep_sleep_value);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
            this.tvDeepSleepValue = (TextView) viewFindViewById14;
            View viewFindViewById15 = itemView.findViewById(R$id.tv_light_sleep_value);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
            this.tvLightSleepValue = (TextView) viewFindViewById15;
            View viewFindViewById16 = itemView.findViewById(R$id.tv_rem_sleep_value);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
            this.tvRemSleepValue = (TextView) viewFindViewById16;
            View viewFindViewById17 = itemView.findViewById(R$id.tv_wake_sleep_value);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
            this.tvWakeSleepValue = (TextView) viewFindViewById17;
            View viewFindViewById18 = itemView.findViewById(R$id.deep_sleep_progress_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
            this.deepSleepProgressView = (DoubleProgressView) viewFindViewById18;
            View viewFindViewById19 = itemView.findViewById(R$id.light_sleep_progress_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
            this.lightSleepProgressView = (DoubleProgressView) viewFindViewById19;
            View viewFindViewById20 = itemView.findViewById(R$id.rem_sleep_progress_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
            this.remSleepProgressView = (DoubleProgressView) viewFindViewById20;
            View viewFindViewById21 = itemView.findViewById(R$id.wake_sleep_progress_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
            this.wakeSleepProgressView = (DoubleProgressView) viewFindViewById21;
        }

        public static final void I(SleepAnalyzeAdapter sleepAnalyzeAdapter, r3j r3jVar, int i, View view) {
            nw9 nw9Var = sleepAnalyzeAdapter.analyzeClickListener;
            if (nw9Var != null) {
                nw9Var.a(r3jVar);
            }
            pqc.a().a("moduleid", 5).a("position1", Integer.valueOf(i + 1)).b();
        }

        public void H(final int position) {
            final r3j r3jVar = (r3j) this.D.mData.get(position);
            j8j j8jVar = new j8j(r3jVar);
            String strC = j55.c(r3jVar.n(), false);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = this.D.context.getString(R$string.health_sleep_only_one_frg_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{op9.d(r3jVar.j(), "HH:mm"), op9.d(r3jVar.d() - 60000, "HH:mm"), strC}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            this.tvSleepFrgTime.setText(str);
            this.tvNapSleepTimeValue.setText(j55.c(r3jVar.n(), false));
            this.D.z(r3jVar, j8jVar, this.tvDeepSleepValue, this.tvDeepSleepStatus, this.deepSleepProgressView);
            this.D.A(r3jVar, j8jVar, this.tvLightSleepValue, this.tvLightSleepStatus, this.lightSleepProgressView);
            this.D.B(r3jVar, j8jVar, this.tvRemSleepValue, this.tvRemSleepStatus, this.remSleepProgressView);
            this.D.D(r3jVar, j8jVar, this.tvWakeSleepValue, this.tvWakeSleepStatus, this.tvWakeSleepStatus2, this.wakeSleepProgressView);
            if (r3jVar.r()) {
                this.rlNapSleepTime.setVisibility(0);
                this.rlDeepSleepTime.setVisibility(8);
                this.rlLightSleepTime.setVisibility(8);
                this.rlRemSleepTime.setVisibility(8);
                this.rlWakeSleepTime.setVisibility(8);
            } else {
                this.rlNapSleepTime.setVisibility(8);
                this.rlDeepSleepTime.setVisibility(0);
                this.rlLightSleepTime.setVisibility(0);
                this.rlRemSleepTime.setVisibility(0);
                this.rlWakeSleepTime.setVisibility(0);
                if (r3jVar.m() <= 0) {
                    this.rlRemSleepTime.setVisibility(8);
                }
            }
            RelativeLayout relativeLayout = this.rvSleepFrg;
            final SleepAnalyzeAdapter sleepAnalyzeAdapter = this.D;
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.vti
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SleepAnalyzeAdapter.a.I(sleepAnalyzeAdapter, r3jVar, position, view);
                }
            });
        }

        @NotNull
        /* renamed from: J, reason: from getter */
        public final TextView getTvSleepFrgTime() {
            return this.tvSleepFrgTime;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\rR\u0014\u0010\u0015\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u0014\u0010\u0017\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\rR\u0014\u0010\u0019\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/sleep/adapter/SleepAnalyzeAdapter$b;", "Lcom/heytap/health/sleep/adapter/SleepAnalyzeAdapter$a;", "Lcom/heytap/health/sleep/adapter/SleepAnalyzeAdapter;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/sleep/adapter/SleepAnalyzeAdapter;Landroid/view/View;)V", "", "position", "", "H", "(I)V", ExifInterface.LONGITUDE_EAST, "Landroid/view/View;", "topLine", UserInfo.SEX_FEMALE, "bottomLine", "G", "napLine", "deepLine", "I", "lightLine", "L", "remLine", "M", "wakeLine", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends a {

        /* renamed from: E, reason: from kotlin metadata */
        @NotNull
        public final View topLine;

        /* renamed from: F, reason: from kotlin metadata */
        @NotNull
        public final View bottomLine;

        /* renamed from: G, reason: from kotlin metadata */
        @NotNull
        public final View napLine;

        /* renamed from: H, reason: from kotlin metadata */
        @NotNull
        public final View deepLine;

        /* renamed from: I, reason: from kotlin metadata */
        @NotNull
        public final View lightLine;

        /* renamed from: L, reason: from kotlin metadata */
        @NotNull
        public final View remLine;

        /* renamed from: M, reason: from kotlin metadata */
        @NotNull
        public final View wakeLine;
        public final /* synthetic */ SleepAnalyzeAdapter Q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull SleepAnalyzeAdapter sleepAnalyzeAdapter, View itemView) {
            super(sleepAnalyzeAdapter, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.Q = sleepAnalyzeAdapter;
            View viewFindViewById = itemView.findViewById(R$id.top_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.topLine = viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.bottom_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.bottomLine = viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.nap_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.napLine = viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.deep_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.deepLine = viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.light_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.lightLine = viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R$id.rem_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.remLine = viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(R$id.wake_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.wakeLine = viewFindViewById7;
        }

        @Override // com.heytap.health.sleep.adapter.SleepAnalyzeAdapter.a
        public void H(int position) {
            super.H(position);
            r3j r3jVar = (r3j) this.Q.mData.get(position);
            String strC = j55.c(r3jVar.n(), false);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = this.Q.context.getString(R$string.health_sleep_frg_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(position + 1), op9.d(r3jVar.j(), "HH:mm"), op9.d(r3jVar.d() - 60000, "HH:mm"), strC}, 4));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            getTvSleepFrgTime().setText(str);
            this.topLine.setVisibility(position != 0 ? 0 : 4);
            if (position == this.Q.mData.size() - 1) {
                this.bottomLine.setVisibility(8);
                this.napLine.setVisibility(8);
                this.deepLine.setVisibility(8);
                this.lightLine.setVisibility(8);
                this.remLine.setVisibility(8);
                this.wakeLine.setVisibility(8);
                return;
            }
            this.bottomLine.setVisibility(0);
            this.napLine.setVisibility(0);
            this.deepLine.setVisibility(0);
            this.lightLine.setVisibility(0);
            this.remLine.setVisibility(0);
            this.wakeLine.setVisibility(0);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/sleep/adapter/SleepAnalyzeAdapter$c;", "Lcom/heytap/health/sleep/adapter/SleepAnalyzeAdapter$a;", "Lcom/heytap/health/sleep/adapter/SleepAnalyzeAdapter;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/sleep/adapter/SleepAnalyzeAdapter;Landroid/view/View;)V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class c extends a {
        public final /* synthetic */ SleepAnalyzeAdapter E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull SleepAnalyzeAdapter sleepAnalyzeAdapter, View itemView) {
            super(sleepAnalyzeAdapter, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.E = sleepAnalyzeAdapter;
        }
    }

    public SleepAnalyzeAdapter(@NotNull Context context, @NotNull List<r3j> mData, @Nullable nw9 nw9Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mData, "mData");
        this.context = context;
        this.mData = mData;
        this.analyzeClickListener = nw9Var;
    }

    public final void A(r3j sleepFrgBean, j8j sleepProgressBean, TextView tvLightSleepValue, TextView tvLightSleepStatus, DoubleProgressView lightSleepProgressView) {
        String strC = j55.c(sleepFrgBean.l(), false);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = this.context.getString(R$string.health_sleep_analyze_time_scale2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{strC, c3d.f(sleepFrgBean.e())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        tvLightSleepValue.setText(str);
        lightSleepProgressView.setOneProgressColor(ContextCompat.getColor(this.context, R$color.lib_core_charts_light_sleep_start));
        lightSleepProgressView.setTwoProgressColor(ContextCompat.getColor(this.context, R$color.lib_core_charts_light_sleep_80_alpha));
        lightSleepProgressView.setOneMinProgress(0.0f);
        lightSleepProgressView.setOneMaxProgress(sleepProgressBean.getDrawLightlySleepScale());
        lightSleepProgressView.setTwoMinProgress(sleepProgressBean.getLightlyRangeMin());
        lightSleepProgressView.setTwoMaxProgress(sleepProgressBean.getLightlyRangeMax());
        int iB = vxi.b(sleepFrgBean.m(), sleepFrgBean.e());
        if (iB == 0) {
            tvLightSleepStatus.setText(this.context.getString(R$string.health_sleep_normal));
            tvLightSleepStatus.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_normal);
        } else if (iB == 1) {
            tvLightSleepStatus.setText(this.context.getString(R$string.health_sleep_rather_more));
            tvLightSleepStatus.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
        } else {
            if (iB != 2) {
                return;
            }
            tvLightSleepStatus.setText(this.context.getString(R$string.health_sleep_over_more));
            tvLightSleepStatus.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
        }
    }

    public final void B(r3j sleepFrgBean, j8j sleepProgressBean, TextView tvRemSleepValue, TextView tvRemSleepStatus, DoubleProgressView remSleepProgressView) {
        String strC = j55.c(sleepFrgBean.m(), false);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = this.context.getString(R$string.health_sleep_analyze_time_scale2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{strC, c3d.f(sleepFrgBean.f())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        tvRemSleepValue.setText(str);
        remSleepProgressView.setOneProgressColor(ContextCompat.getColor(this.context, R$color.lib_core_charts_sleep_rem_start_green));
        remSleepProgressView.setTwoProgressColor(ContextCompat.getColor(this.context, R$color.lib_core_charts_sleep_rem_80_alpha));
        remSleepProgressView.setOneMinProgress(0.0f);
        remSleepProgressView.setOneMaxProgress(sleepProgressBean.getDrawRemSleepScale());
        remSleepProgressView.setTwoMinProgress(sleepProgressBean.getRemRangeMin());
        remSleepProgressView.setTwoMaxProgress(sleepProgressBean.getRemRangeMax());
        int iC = vxi.c(sleepFrgBean.f());
        if (iC == -1) {
            tvRemSleepStatus.setText(this.context.getString(R$string.health_sleep_rahter_less));
            tvRemSleepStatus.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
        } else if (iC == 0) {
            tvRemSleepStatus.setText(this.context.getString(R$string.health_sleep_normal));
            tvRemSleepStatus.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_normal);
        } else {
            if (iC != 1) {
                return;
            }
            tvRemSleepStatus.setText(this.context.getString(R$string.health_sleep_rather_more));
            tvRemSleepStatus.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void C(@Nullable List<? extends r3j> data) {
        ArrayList arrayList = new ArrayList();
        this.mData = arrayList;
        Intrinsics.checkNotNull(data);
        arrayList.addAll(data);
        notifyDataSetChanged();
    }

    public final void D(r3j sleepFrgBean, j8j sleepProgressBean, TextView tvWakeSleepValue, TextView tvWakeSleepStatus, TextView tvWakeSleepStatus2, DoubleProgressView wakeSleepProgressView) {
        String strC = j55.c(sleepFrgBean.o(), false);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = this.context.getString(R$string.health_sleep_count);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{c3d.h(sleepFrgBean.p())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String string2 = this.context.getString(R$string.health_sleep_analyze_time_scale2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{str, strC}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        tvWakeSleepValue.setText(str2);
        wakeSleepProgressView.setOneProgressColor(ContextCompat.getColor(this.context, R$color.lib_core_charts_sleep_awake_start));
        wakeSleepProgressView.setTwoProgressColor(ContextCompat.getColor(this.context, R$color.lib_core_charts_sleep_awake_80_alpha));
        wakeSleepProgressView.setOneMinProgress(0.0f);
        wakeSleepProgressView.setOneMaxProgress(sleepProgressBean.getDrawWakeSleepScale());
        wakeSleepProgressView.setTwoMinProgress(sleepProgressBean.getWakeRangeMin());
        wakeSleepProgressView.setTwoMaxProgress(sleepProgressBean.getWakeRangeMax());
        int iD = vxi.d(sleepFrgBean.o());
        if (iD == 0) {
            tvWakeSleepStatus.setText(this.context.getString(R$string.health_sleep_normal));
            tvWakeSleepStatus.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_normal);
        } else if (iD == 1) {
            tvWakeSleepStatus.setText(this.context.getString(R$string.health_sleep_rather_long));
            tvWakeSleepStatus.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
        } else if (iD == 2) {
            tvWakeSleepStatus.setText(this.context.getString(R$string.health_sleep_over_long));
            tvWakeSleepStatus.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
        }
        if (sleepFrgBean.p() > 0) {
            wakeSleepProgressView.setVisibility(0);
            tvWakeSleepStatus.setVisibility(0);
            tvWakeSleepStatus2.setVisibility(8);
        } else {
            wakeSleepProgressView.setVisibility(8);
            tvWakeSleepStatus.setVisibility(8);
            tvWakeSleepStatus2.setVisibility(0);
            tvWakeSleepStatus2.setText(this.context.getString(R$string.health_sleep_normal));
            tvWakeSleepStatus2.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_normal);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mData.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.mData.size() > 1 ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof c) {
            ((c) holder).H(position);
        } else {
            ((b) holder).H(position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.health_sleep_analyze_multiple_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new b(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.health_sleep_analyze_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return new c(this, viewInflate2);
    }

    public final void z(r3j sleepFrgBean, j8j sleepProgressBean, TextView tvDeepSleepValue, TextView tvDeepSleepStatus, DoubleProgressView deepSleepProgressView) {
        String strC = j55.c(sleepFrgBean.k(), false);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = this.context.getString(R$string.health_sleep_analyze_time_scale2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{strC, c3d.f(sleepFrgBean.b())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        tvDeepSleepValue.setText(str);
        deepSleepProgressView.setOneProgressColor(ContextCompat.getColor(this.context, R$color.lib_core_charts_deep_sleep_start));
        deepSleepProgressView.setTwoProgressColor(ContextCompat.getColor(this.context, R$color.lib_core_charts_deep_sleep_80_alpha));
        deepSleepProgressView.setOneMinProgress(0.0f);
        deepSleepProgressView.setOneMaxProgress(sleepProgressBean.getDrawDeepSleepScale());
        deepSleepProgressView.setTwoMinProgress(sleepProgressBean.getDeepRangeMin());
        deepSleepProgressView.setTwoMaxProgress(sleepProgressBean.getDeepRangeMax());
        int iA = vxi.a(sleepFrgBean.b());
        if (iA == -2) {
            tvDeepSleepStatus.setText(this.context.getString(R$string.health_sleep_over_less));
            tvDeepSleepStatus.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
        } else if (iA == -1) {
            tvDeepSleepStatus.setText(this.context.getString(R$string.health_sleep_rahter_less));
            tvDeepSleepStatus.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
        } else {
            if (iA != 0) {
                return;
            }
            tvDeepSleepStatus.setText(this.context.getString(R$string.health_sleep_normal));
            tvDeepSleepStatus.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_normal);
        }
    }
}
