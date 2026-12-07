package com.heytap.health.settings.me.minev2.bugreport;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.FileProvider;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.bugreport.BugReportApi;
import com.google.android.libraries.wear.companion.init.CompanionSdk;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.me.minev2.bugreport.WearosScreenShotActivity;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.if8;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002&'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010$\u001a\u00060!R\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006("}, d2 = {"Lcom/heytap/health/settings/me/minev2/bugreport/WearosScreenShotActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "va", "ta", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "Landroidx/recyclerview/widget/RecyclerView;", "j", "Landroidx/recyclerview/widget/RecyclerView;", "rvScreenshot", "Landroid/widget/Button;", "k", "Landroid/widget/Button;", "btGet", "", "Ljava/io/File;", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/List;", "screenshotSet", "Lcom/google/android/libraries/wear/companion/watch/Watch;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/google/android/libraries/wear/companion/watch/Watch;", "watch", "Lcom/heytap/health/settings/me/minev2/bugreport/WearosScreenShotActivity$ScreenshotAdapter;", "n", "Lcom/heytap/health/settings/me/minev2/bugreport/WearosScreenShotActivity$ScreenshotAdapter;", "screenshotAdapter", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "ScreenshotAdapter", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWearosScreenShotActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearosScreenShotActivity.kt\ncom/heytap/health/settings/me/minev2/bugreport/WearosScreenShotActivity\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,193:1\n6482#2:194\n1869#3,2:195\n*S KotlinDebug\n*F\n+ 1 WearosScreenShotActivity.kt\ncom/heytap/health/settings/me/minev2/bugreport/WearosScreenShotActivity\n*L\n93#1:194\n94#1:195,2\n*E\n"})
/* loaded from: classes11.dex */
public final class WearosScreenShotActivity extends BaseActivity {
    public static final int p = 8;

    /* renamed from: j, reason: from kotlin metadata */
    public RecyclerView rvScreenshot;

    /* renamed from: k, reason: from kotlin metadata */
    public Button btGet;

    /* renamed from: m, reason: from kotlin metadata */
    public Watch watch;

    /* renamed from: n, reason: from kotlin metadata */
    public ScreenshotAdapter screenshotAdapter;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosBugreportActivity";

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<File> screenshotSet = new ArrayList();

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\r\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001f B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/heytap/health/settings/me/minev2/bugreport/WearosScreenShotActivity$ScreenshotAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/content/Context;", "context", "", "Ljava/io/File;", "data", "<init>", "(Lcom/heytap/health/settings/me/minev2/bugreport/WearosScreenShotActivity;Landroid/content/Context;Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "j", "Ljava/util/List;", "getData", "()Ljava/util/List;", "ScreenshotHolder", "BugreportHolder", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ScreenshotAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final Context context;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final List<File> data;
        public final /* synthetic */ WearosScreenShotActivity k;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/settings/me/minev2/bugreport/WearosScreenShotActivity$ScreenshotAdapter$BugreportHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "G", "()Landroid/widget/TextView;", "setTvContent", "(Landroid/widget/TextView;)V", "tvContent", "Landroid/widget/Button;", "j", "Landroid/widget/Button;", "H", "()Landroid/widget/Button;", "setTvShare", "(Landroid/widget/Button;)V", "tvShare", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public final class BugreportHolder extends RecyclerView.ViewHolder {

            /* renamed from: i, reason: from kotlin metadata */
            @NotNull
            public TextView tvContent;

            /* renamed from: j, reason: from kotlin metadata */
            @NotNull
            public Button tvShare;

            @NotNull
            /* renamed from: G, reason: from getter */
            public final TextView getTvContent() {
                return this.tvContent;
            }

            @NotNull
            /* renamed from: H, reason: from getter */
            public final Button getTvShare() {
                return this.tvShare;
            }
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/settings/me/minev2/bugreport/WearosScreenShotActivity$ScreenshotAdapter$ScreenshotHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "view", "<init>", "(Lcom/heytap/health/settings/me/minev2/bugreport/WearosScreenShotActivity$ScreenshotAdapter;Landroid/view/View;)V", "Landroid/widget/ImageView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/ImageView;", "G", "()Landroid/widget/ImageView;", "setIvImg", "(Landroid/widget/ImageView;)V", "ivImg", "Landroid/widget/Button;", "j", "Landroid/widget/Button;", "I", "()Landroid/widget/Button;", "setTvShare", "(Landroid/widget/Button;)V", "tvShare", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "H", "()Landroid/widget/TextView;", "setTvContent", "(Landroid/widget/TextView;)V", "tvContent", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public final class ScreenshotHolder extends RecyclerView.ViewHolder {

            /* renamed from: i, reason: from kotlin metadata */
            @NotNull
            public ImageView ivImg;

            /* renamed from: j, reason: from kotlin metadata */
            @NotNull
            public Button tvShare;

            /* renamed from: k, reason: from kotlin metadata */
            @NotNull
            public TextView tvContent;
            public final /* synthetic */ ScreenshotAdapter l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenshotHolder(@NotNull ScreenshotAdapter screenshotAdapter, View view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, "view");
                this.l = screenshotAdapter;
                View viewFindViewById = this.itemView.findViewById(R$id.iv_top_img);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.ivImg = (ImageView) viewFindViewById;
                View viewFindViewById2 = this.itemView.findViewById(R$id.bt_share);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.tvShare = (Button) viewFindViewById2;
                View viewFindViewById3 = this.itemView.findViewById(R$id.tv_content);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                this.tvContent = (TextView) viewFindViewById3;
            }

            @NotNull
            /* renamed from: G, reason: from getter */
            public final ImageView getIvImg() {
                return this.ivImg;
            }

            @NotNull
            /* renamed from: H, reason: from getter */
            public final TextView getTvContent() {
                return this.tvContent;
            }

            @NotNull
            /* renamed from: I, reason: from getter */
            public final Button getTvShare() {
                return this.tvShare;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ScreenshotAdapter(@NotNull WearosScreenShotActivity wearosScreenShotActivity, @NotNull Context context, List<? extends File> data) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            this.k = wearosScreenShotActivity;
            this.context = context;
            this.data = data;
        }

        public static final void u(ScreenshotAdapter screenshotAdapter, File file, View view) {
            Context context = screenshotAdapter.context;
            Uri uriForFile = FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".provider", file);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.STREAM", uriForFile);
            intent.setType("*/*");
            screenshotAdapter.context.startActivity(intent);
        }

        public static final void v(ScreenshotAdapter screenshotAdapter, File file, View view) {
            Context context = screenshotAdapter.context;
            Uri uriForFile = FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".provider", file);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.STREAM", uriForFile);
            intent.setType("image/*");
            screenshotAdapter.context.startActivity(intent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return this.data.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            final File file = this.data.get(position);
            if (holder instanceof BugreportHolder) {
                BugreportHolder bugreportHolder = (BugreportHolder) holder;
                bugreportHolder.getTvContent().setText(file.getName());
                bugreportHolder.getTvShare().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tap
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WearosScreenShotActivity.ScreenshotAdapter.u(this.i, file, view);
                    }
                });
            } else if (holder instanceof ScreenshotHolder) {
                ScreenshotHolder screenshotHolder = (ScreenshotHolder) holder;
                screenshotHolder.getTvContent().setText(file.getName());
                if8.c(this.context, file.getAbsolutePath(), screenshotHolder.getIvImg());
                screenshotHolder.getTvShare().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.uap
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WearosScreenShotActivity.ScreenshotAdapter.v(this.i, file, view);
                    }
                });
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = this.k.getLayoutInflater().inflate(R$layout.layout_item_bugreport_screenshot, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new ScreenshotHolder(this, viewInflate);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 WearosScreenShotActivity.kt\ncom/heytap/health/settings/me/minev2/bugreport/WearosScreenShotActivity\n*L\n1#1,328:1\n93#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    private final void initView() {
        RecyclerView recyclerView = this.rvScreenshot;
        ScreenshotAdapter screenshotAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvScreenshot");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
        this.screenshotAdapter = new ScreenshotAdapter(this, this, this.screenshotSet);
        RecyclerView recyclerView2 = this.rvScreenshot;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvScreenshot");
            recyclerView2 = null;
        }
        ScreenshotAdapter screenshotAdapter2 = this.screenshotAdapter;
        if (screenshotAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenshotAdapter");
        } else {
            screenshotAdapter = screenshotAdapter2;
        }
        recyclerView2.setAdapter(screenshotAdapter);
    }

    public static final void ua(WearosScreenShotActivity wearosScreenShotActivity) {
        ScreenshotAdapter screenshotAdapter = wearosScreenShotActivity.screenshotAdapter;
        if (screenshotAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenshotAdapter");
            screenshotAdapter = null;
        }
        screenshotAdapter.notifyDataSetChanged();
    }

    public static final Unit wa(WearosScreenShotActivity wearosScreenShotActivity, SuccessOrFailure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isSuccess()) {
            iin.e("Taking Screenshot");
        } else {
            iin.e("Take Screenshot Fail");
        }
        gp4.d(wearosScreenShotActivity.TAG, "Take Screenshot " + it.isSuccess());
        return Unit.INSTANCE;
    }

    public static final void xa(WearosScreenShotActivity wearosScreenShotActivity, View view) {
        wearosScreenShotActivity.va();
    }

    public static final Unit ya(final WearosScreenShotActivity wearosScreenShotActivity, File file) {
        gp4.d(wearosScreenShotActivity.TAG, "lastReceivedScreenshot:" + file);
        if (!wearosScreenShotActivity.screenshotSet.contains(file)) {
            List<File> list = wearosScreenShotActivity.screenshotSet;
            Intrinsics.checkNotNull(file);
            list.add(0, file);
            RecyclerView recyclerView = wearosScreenShotActivity.rvScreenshot;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvScreenshot");
                recyclerView = null;
            }
            recyclerView.post(new Runnable() { // from class: com.oplus.aiunit.vision.sap
                @Override // java.lang.Runnable
                public final void run() {
                    WearosScreenShotActivity.za(this.i);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final void za(WearosScreenShotActivity wearosScreenShotActivity) {
        ScreenshotAdapter screenshotAdapter = wearosScreenShotActivity.screenshotAdapter;
        if (screenshotAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenshotAdapter");
            screenshotAdapter = null;
        }
        screenshotAdapter.notifyDataSetChanged();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.settings_activity_wearos_bugreport);
        View viewFindViewById = findViewById(R$id.rv_screenshot);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvScreenshot = (RecyclerView) viewFindViewById;
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle("Watch Screenshot");
        initToolbar(this.mToolbar, true);
        Watch watchQ = WearOsHelper.a.q(lo4.managerApi.getCurrActiveMac());
        if (watchQ == null) {
            finish();
            return;
        }
        initView();
        this.watch = watchQ;
        View viewFindViewById2 = findViewById(R$id.bt_get);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        Button button = (Button) viewFindViewById2;
        this.btGet = button;
        Button button2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btGet");
            button = null;
        }
        button.setText("Take Screenshot");
        Button button3 = this.btGet;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btGet");
        } else {
            button2 = button3;
        }
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.oap
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WearosScreenShotActivity.xa(this.i, view);
            }
        });
        CompanionSdk.INSTANCE.getApiProvider().getBugReportApi().getLastReceivedScreenshot().toLiveData().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.pap
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosScreenShotActivity.ya(this.i, (File) obj);
            }
        }));
        ta();
    }

    public final void ta() {
        File[] fileArrListFiles;
        List<File> listSortedWith;
        File file = new File(getCacheDir(), "bugreports");
        if (!file.exists() || (fileArrListFiles = file.listFiles()) == null || (listSortedWith = ArraysKt.sortedWith(fileArrListFiles, new b())) == null) {
            return;
        }
        for (File file2 : listSortedWith) {
            if (!this.screenshotSet.contains(file2)) {
                List<File> list = this.screenshotSet;
                Intrinsics.checkNotNull(file2);
                list.add(0, file2);
            }
            RecyclerView recyclerView = this.rvScreenshot;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvScreenshot");
                recyclerView = null;
            }
            recyclerView.post(new Runnable() { // from class: com.oplus.aiunit.vision.rap
                @Override // java.lang.Runnable
                public final void run() {
                    WearosScreenShotActivity.ua(this.i);
                }
            });
        }
    }

    public final void va() {
        BugReportApi bugReportApi = CompanionSdk.INSTANCE.getApiProvider().getBugReportApi();
        Watch watch = this.watch;
        if (watch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watch");
            watch = null;
        }
        bugReportApi.requestScreenshot(watch.getPeerId()).subscribe(new Function1() { // from class: com.oplus.aiunit.vision.qap
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosScreenShotActivity.wa(this.i, (SuccessOrFailure) obj);
            }
        });
    }
}
