package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.base;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.base.LoadCallback;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.sxa;
import com.oplus.aiunit.vision.v51;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 \u0016*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004:\u0002$\"B3\b\u0012\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB\u001d\b\u0012\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r¢\u0006\u0004\b\u000b\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005H\u0002¢\u0006\u0004\b \u0010!R\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R$\u0010\b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R&\u0010,\u001a\u0012\u0012\u0004\u0012\u00028\u00000(j\b\u0012\u0004\u0012\u00028\u0000`)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0016\u00105\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00101R\u0016\u00106\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010.R\u0016\u00107\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010.¨\u00068"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/a;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "", "Lcom/oplus/aiunit/vision/v51;", "dataSource", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/BaseListDifferAdapter;", "adapter", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "<init>", "(Lcom/oplus/aiunit/vision/v51;Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/BaseListDifferAdapter;Landroidx/recyclerview/widget/RecyclerView;)V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/a$a;", "builder", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/a$a;)V", "", CmcdData.OBJECT_TYPE_MANIFEST, "()V", "j", "", "isPageEnd", "k", "(Z)V", "Lcom/oplus/aiunit/vision/sxa;", "loadParams", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/sxa;)V", "", "data", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;)V", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/v51;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/v51;", "b", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/BaseListDifferAdapter;", "c", "Landroidx/recyclerview/widget/RecyclerView;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "d", "Ljava/util/ArrayList;", "pageData", "e", "Z", "", "f", "I", "listSubmitedCount", "g", "preloadSize", "pageSize", "isInitLoadFinished", "isHasAfterWaited", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class a<T, VH extends RecyclerView.ViewHolder> {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int l = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public v51<T> dataSource;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public BaseListDifferAdapter<T, VH> adapter;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public RecyclerView recyclerView;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public ArrayList<T> pageData;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isPageEnd;

    /* renamed from: f, reason: from kotlin metadata */
    public int listSubmitedCount;

    /* renamed from: g, reason: from kotlin metadata */
    public int preloadSize;

    /* renamed from: h, reason: from kotlin metadata */
    public int pageSize;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isInitLoadFinished;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean isHasAfterWaited;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000*\u0004\b\u0002\u0010\u0001*\b\b\u0003\u0010\u0003*\u00020\u00022\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007¢\u0006\u0004\b\b\u0010\tR(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00020\n8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR.\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00188\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010(\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010!\u001a\u0004\b \u0010#\"\u0004\b'\u0010%¨\u0006)"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/a$a;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "", "<init>", "()V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/a;", "Lcom/oplus/aiunit/vision/v51;", "Lcom/oplus/aiunit/vision/v51;", "c", "()Lcom/oplus/aiunit/vision/v51;", "setDataSource", "(Lcom/oplus/aiunit/vision/v51;)V", "dataSource", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/BaseListDifferAdapter;", "b", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/BaseListDifferAdapter;", "()Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/BaseListDifferAdapter;", "setAdapter", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/BaseListDifferAdapter;)V", "adapter", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "f", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "recyclerView", "", "d", "I", "e", "()I", CmcdData.STREAMING_FORMAT_HLS, "(I)V", "preloadDistance", "g", "pageSize", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.base.a$a, reason: collision with other inner class name */
    public static final class C0428a<T, VH extends RecyclerView.ViewHolder> {

        /* renamed from: a, reason: from kotlin metadata */
        public v51<T> dataSource;

        /* renamed from: b, reason: from kotlin metadata */
        public BaseListDifferAdapter<T, VH> adapter;

        /* renamed from: c, reason: from kotlin metadata */
        public RecyclerView recyclerView;

        /* renamed from: d, reason: from kotlin metadata */
        public int preloadDistance = 3;

        /* renamed from: e, reason: from kotlin metadata */
        public int pageSize = 6;

        @NotNull
        public final a<T, VH> a() {
            return new a<>(this, null);
        }

        @NotNull
        public final BaseListDifferAdapter<T, VH> b() {
            BaseListDifferAdapter<T, VH> baseListDifferAdapter = this.adapter;
            if (baseListDifferAdapter != null) {
                return baseListDifferAdapter;
            }
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            return null;
        }

        @NotNull
        public final v51<T> c() {
            v51<T> v51Var = this.dataSource;
            if (v51Var != null) {
                return v51Var;
            }
            Intrinsics.throwUninitializedPropertyAccessException("dataSource");
            return null;
        }

        /* renamed from: d, reason: from getter */
        public final int getPageSize() {
            return this.pageSize;
        }

        /* renamed from: e, reason: from getter */
        public final int getPreloadDistance() {
            return this.preloadDistance;
        }

        @NotNull
        public final RecyclerView f() {
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null) {
                return recyclerView;
            }
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            return null;
        }

        public final void g(int i) {
            this.pageSize = i;
        }

        public final void h(int i) {
            this.preloadDistance = i;
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JT\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\f\"\u0004\b\u0002\u0010\u0004\"\b\b\u0003\u0010\u0006*\u00020\u00052#\u0010\u000b\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0086\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/a$b;", "", "<init>", "()V", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Lkotlin/Function1;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/a$a;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/jvm/functions/Function1;)Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/a;", "", "TAG", "Ljava/lang/String;", "", "DEFAULT_PAGE_SIZE", "I", "DEFAULT_PRELOAD_SIZE", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.base.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final <T, VH extends RecyclerView.ViewHolder> a<T, VH> a(@NotNull Function1<? super C0428a<T, VH>, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            C0428a c0428a = new C0428a();
            block.invoke(c0428a);
            return c0428a.a();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J-\u0010\t\u001a\u00020\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/a$c", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/LoadCallback;", "", "data", "", "adjacentPageKey", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/LoadCallback$DataType;", "sourceType", "", "c", "(Ljava/util/List;ILcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/LoadCallback$DataType;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends LoadCallback<T> {
        public final /* synthetic */ a<T, VH> b;

        public c(a<T, VH> aVar) {
            this.b = aVar;
        }

        @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.base.LoadCallback
        public void c(List<? extends T> data, int adjacentPageKey, LoadCallback.DataType sourceType) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(sourceType, "sourceType");
            hnp.a("DataSourceLoader", "load adjacentPageKey " + adjacentPageKey + " page sourceType:" + sourceType + " -> " + data);
            if (this.b.isPageEnd) {
                hnp.g("DataSourceLoader", "loadAfter had end and not refresh.");
                return;
            }
            this.b.isPageEnd = adjacentPageKey == -1;
            if (data.isEmpty()) {
                hnp.d("DataSourceLoader", "loadAfterData data is empty and not refresh.");
                return;
            }
            if (a(sourceType)) {
                this.b.pageData.addAll(data);
                a<T, VH> aVar = this.b;
                aVar.l(aVar.pageData);
                hnp.a("DataSourceLoader", "loadAfterData add -> " + data.size());
            }
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J-\u0010\t\u001a\u00020\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/a$d", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/LoadCallback;", "", "data", "", "adjacentPageKey", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/LoadCallback$DataType;", "sourceType", "", "c", "(Ljava/util/List;ILcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/LoadCallback$DataType;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends LoadCallback<T> {
        public final /* synthetic */ a<T, VH> b;

        public d(a<T, VH> aVar) {
            this.b = aVar;
        }

        @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.base.LoadCallback
        public void c(List<? extends T> data, int adjacentPageKey, LoadCallback.DataType sourceType) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(sourceType, "sourceType");
            hnp.a("DataSourceLoader", "loadInitData page adjacentPageKey " + adjacentPageKey + ", sourceType:" + sourceType + "-> " + data);
            this.b.isPageEnd = adjacentPageKey == -1;
            if (b(sourceType)) {
                this.b.l(data);
                return;
            }
            this.b.isInitLoadFinished = true;
            this.b.pageData.addAll(data);
            a<T, VH> aVar = this.b;
            aVar.l(aVar.pageData);
            a<T, VH> aVar2 = this.b;
            aVar2.k(aVar2.isPageEnd);
        }
    }

    public /* synthetic */ a(C0428a c0428a, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0428a);
    }

    public static final Unit n(a aVar) {
        if (!aVar.isPageEnd) {
            if (aVar.isInitLoadFinished) {
                aVar.i(new sxa(aVar.pageSize));
            } else {
                aVar.isHasAfterWaited = true;
            }
            return Unit.INSTANCE;
        }
        hnp.d("DataSourceLoader", "have to scroll end and hasItemCount " + aVar.listSubmitedCount + ".");
        return Unit.INSTANCE;
    }

    public final v51<T> h() {
        v51<T> v51Var = this.dataSource;
        if (v51Var != null) {
            return v51Var;
        }
        throw new RuntimeException("BaseDataSource instance is null.");
    }

    public final void i(sxa loadParams) {
        hnp.d("DataSourceLoader", "loadAfterData loadParams " + loadParams);
        v51<T> v51VarH = h();
        Intrinsics.checkNotNull(v51VarH);
        v51VarH.a(loadParams, new c(this));
    }

    public final void j() {
        v51<T> v51VarH = h();
        Intrinsics.checkNotNull(v51VarH);
        v51VarH.b(new sxa(this.pageSize), new d(this));
    }

    public final void k(boolean isPageEnd) {
        if (this.isHasAfterWaited) {
            if (isPageEnd) {
                hnp.d("DataSourceLoader", "loadWaitedAfterData data is end and ignore.");
            } else {
                i(new sxa(this.pageSize));
            }
            this.isHasAfterWaited = false;
        }
    }

    public final void l(List<? extends T> data) {
        hnp.a("DataSourceLoader", "notifyChanged data -> " + data.size());
        BaseListDifferAdapter<T, VH> baseListDifferAdapter = this.adapter;
        Intrinsics.checkNotNull(baseListDifferAdapter);
        if (Intrinsics.areEqual(baseListDifferAdapter.getCurrentList(), data)) {
            baseListDifferAdapter.v(this.listSubmitedCount, data.size() - this.listSubmitedCount);
        } else {
            baseListDifferAdapter.submitList(data);
        }
        this.listSubmitedCount = data.size();
    }

    public final void m() {
        hnp.a("DataSourceLoader", "start load page...");
        BaseListDifferAdapter<T, VH> baseListDifferAdapter = this.adapter;
        if (baseListDifferAdapter != null) {
            baseListDifferAdapter.y(this.preloadSize);
            BaseListDifferAdapter<T, VH> baseListDifferAdapter2 = this.adapter;
            Intrinsics.checkNotNull(baseListDifferAdapter2);
            baseListDifferAdapter2.x(new Function0() { // from class: com.oplus.aiunit.vision.d25
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.base.a.n(this.i);
                }
            });
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.adapter);
        }
        j();
    }

    public a(v51<T> v51Var, BaseListDifferAdapter<T, VH> baseListDifferAdapter, RecyclerView recyclerView) {
        this.pageData = new ArrayList<>();
        this.dataSource = v51Var;
        this.adapter = baseListDifferAdapter;
        this.recyclerView = recyclerView;
    }

    public a(C0428a<T, VH> c0428a) {
        this(c0428a.c(), c0428a.b(), c0428a.f());
        this.preloadSize = c0428a.getPreloadDistance();
        this.pageSize = c0428a.getPageSize();
    }
}
