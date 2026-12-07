package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.source;

import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.base.LoadCallback;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.source.HomeDataSource;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeInfoResp;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.pkp;
import com.oplus.aiunit.vision.ruo;
import com.oplus.aiunit.vision.sq9;
import com.oplus.aiunit.vision.sxa;
import com.oplus.aiunit.vision.tf9;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.v51;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u0000 I2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0012JB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J%\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J%\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0011J%\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0011J%\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0011J\u001d\u0010\u001d\u001a\u00020\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ*\u0010#\u001a\r\u0012\t\u0012\u00070\u0016¢\u0006\u0002\b\"0!2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b#\u0010$J%\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160!2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b%\u0010$J\u001b\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160&H\u0002¢\u0006\u0004\b'\u0010(R\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010)R\u0016\u0010,\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010+R\u0016\u0010.\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010+R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001e\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010=R\u0016\u0010B\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010=R\u0016\u0010D\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010=R\u0016\u0010F\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010=R\u0016\u0010H\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00105¨\u0006K"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/source/HomeDataSource;", "Lcom/oplus/aiunit/vision/v51;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/net/bean/WatchFaceHomeCard;", "Lcom/oplus/aiunit/vision/u51;", "baseDataManager", "<init>", "(Lcom/oplus/aiunit/vision/u51;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/source/HomeDataSource$PageStatus;", "u", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/oplus/aiunit/vision/sxa;", Constants.EXTRA_PARAMS, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/LoadCallback;", "callback", "", "b", "(Lcom/oplus/aiunit/vision/sxa;Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/LoadCallback;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "w", "x", "B", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/net/bean/WatchFaceHomeInfoResp;", "resp", "z", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/net/bean/WatchFaceHomeInfoResp;Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/LoadCallback;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "cards", "q", "(Ljava/util/List;)V", "", "pageIndex", "Lcom/oplus/aiunit/vision/ocd;", "Lkotlin/jvm/internal/EnhancedNullability;", "v", "(Lcom/oplus/aiunit/vision/sxa;I)Lcom/oplus/aiunit/vision/ocd;", "r", "Lcom/oplus/aiunit/vision/g98;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/oplus/aiunit/vision/g98;", "Landroidx/lifecycle/MutableLiveData;", "mPageStatusLiveData", "I", "mCurrentHomePage", "c", "mCurrentAllPage", "Lcom/oplus/aiunit/vision/sq9;", "d", "Lcom/oplus/aiunit/vision/sq9;", "mDataRepository", "", "e", "Ljava/lang/String;", "mDeviceMac", "", "f", "Ljava/util/List;", "mCacheAllWfList", "", "g", "Z", "mIsStartAll", CmcdData.STREAMING_FORMAT_HLS, "mIsEndAll", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "mIsSupportAllItem", "j", "mIsShowMore", "k", "mIsShowEnd", CmcdData.STREAM_TYPE_LIVE, "mLanguageTag", CmcdData.OBJECT_TYPE_MANIFEST, "PageStatus", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeDataSource.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/source/HomeDataSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,289:1\n1869#2:290\n1869#2,2:291\n1870#2:293\n*S KotlinDebug\n*F\n+ 1 HomeDataSource.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/source/HomeDataSource\n*L\n272#1:290\n273#1:291,2\n272#1:293\n*E\n"})
/* loaded from: classes2.dex */
public final class HomeDataSource extends v51<WatchFaceHomeCard> {
    public static final int n = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public MutableLiveData<PageStatus> mPageStatusLiveData;

    /* renamed from: b, reason: from kotlin metadata */
    public int mCurrentHomePage;

    /* renamed from: c, reason: from kotlin metadata */
    public int mCurrentAllPage;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public sq9 mDataRepository;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public String mDeviceMac;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public List<? extends WatchFaceHomeCard> mCacheAllWfList;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean mIsStartAll;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean mIsEndAll;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean mIsSupportAllItem;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean mIsShowMore;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean mIsShowEnd;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public String mLanguageTag;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/source/HomeDataSource$PageStatus;", "", "<init>", "(Ljava/lang/String;I)V", "INIT", "LOADING", "INIT_ERROR", "NET_ERROR", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PageStatus {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PageStatus[] $VALUES;
        public static final PageStatus INIT = new PageStatus("INIT", 0);
        public static final PageStatus LOADING = new PageStatus("LOADING", 1);
        public static final PageStatus INIT_ERROR = new PageStatus("INIT_ERROR", 2);
        public static final PageStatus NET_ERROR = new PageStatus("NET_ERROR", 3);

        private static final /* synthetic */ PageStatus[] $values() {
            return new PageStatus[]{INIT, LOADING, INIT_ERROR, NET_ERROR};
        }

        static {
            PageStatus[] pageStatusArr$values = $values();
            $VALUES = pageStatusArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(pageStatusArr$values);
        }

        private PageStatus(String str, int i) {
        }

        @NotNull
        public static EnumEntries<PageStatus> getEntries() {
            return $ENTRIES;
        }

        public static PageStatus valueOf(String str) {
            return (PageStatus) Enum.valueOf(PageStatus.class, str);
        }

        public static PageStatus[] values() {
            return (PageStatus[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public final /* synthetic */ int i;
        public final /* synthetic */ HomeDataSource j;

        public b(int i, HomeDataSource homeDataSource) {
            this.i = i;
            this.j = homeDataSource;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WatchFaceHomeInfoResp apply(WatchFaceHomeInfoResp it) {
            Intrinsics.checkNotNullParameter(it, "it");
            hnp.a("HomeDataSource", "homeWfsDataObservable ThreadName " + Thread.currentThread().getName());
            if (this.i == 0) {
                tf9.c(this.j.mDeviceMac, GsonUtil.e(it), this.j.mLanguageTag);
            }
            return it;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T1, T2, R> implements mk1 {
        public static final c<T1, T2, R> i = new c<>();

        @Override // com.oplus.aiunit.vision.mk1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Pair<WatchFaceHomeInfoResp, WatchFaceHomeInfoResp> apply(WatchFaceHomeInfoResp homeWfsResp, WatchFaceHomeInfoResp allWfsResp) {
            Intrinsics.checkNotNullParameter(homeWfsResp, "homeWfsResp");
            Intrinsics.checkNotNullParameter(allWfsResp, "allWfsResp");
            return new Pair<>(homeWfsResp, allWfsResp);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public final /* synthetic */ LoadCallback<WatchFaceHomeCard> j;

        public d(LoadCallback<WatchFaceHomeCard> loadCallback) {
            this.j = loadCallback;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Pair<? extends WatchFaceHomeInfoResp, ? extends WatchFaceHomeInfoResp> respPair) {
            Intrinsics.checkNotNullParameter(respPair, "respPair");
            HomeDataSource.this.mCacheAllWfList = respPair.getSecond().getCards();
            HomeDataSource.this.mIsEndAll = respPair.getSecond().getIsEnd();
            HomeDataSource homeDataSource = HomeDataSource.this;
            WatchFaceHomeInfoResp first = respPair.getFirst();
            Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
            homeDataSource.z(first, this.j);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            hnp.g("HomeDataSource", "loadInitial throwable " + throwable);
            HomeDataSource.this.mPageStatusLiveData.postValue(PageStatus.INIT_ERROR);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T> implements a04 {
        public final /* synthetic */ LoadCallback<WatchFaceHomeCard> j;

        public f(LoadCallback<WatchFaceHomeCard> loadCallback) {
            this.j = loadCallback;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(WatchFaceHomeInfoResp it) {
            Intrinsics.checkNotNullParameter(it, "it");
            HomeDataSource.this.z(it, this.j);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T> implements a04 {
        public g() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            hnp.g("HomeDataSource", "loadInitial throwable " + throwable);
            HomeDataSource.this.mPageStatusLiveData.postValue(PageStatus.INIT_ERROR);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h<T> implements a04 {
        public final /* synthetic */ LoadCallback<WatchFaceHomeCard> i;
        public final /* synthetic */ HomeDataSource j;

        public h(LoadCallback<WatchFaceHomeCard> loadCallback, HomeDataSource homeDataSource) {
            this.i = loadCallback;
            this.j = homeDataSource;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(WatchFaceHomeInfoResp watchFaceHomeInfoResp) {
            hnp.a("HomeDataSource", "loadInitial currentPage get cache data.");
            if (watchFaceHomeInfoResp != null) {
                LoadCallback<WatchFaceHomeCard> loadCallback = this.i;
                HomeDataSource homeDataSource = this.j;
                List<WatchFaceHomeCard> cards = watchFaceHomeInfoResp.getCards();
                if (cards != null) {
                    loadCallback.c(cards, homeDataSource.mCurrentHomePage, LoadCallback.DataType.CACHE);
                }
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i<T> implements a04 {
        public i() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            hnp.g("HomeDataSource", "loadInitial throwable " + throwable);
            tf9.a(HomeDataSource.this.mDeviceMac);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class j<T> implements a04 {
        public final /* synthetic */ LoadCallback<WatchFaceHomeCard> j;

        public j(LoadCallback<WatchFaceHomeCard> loadCallback) {
            this.j = loadCallback;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(WatchFaceHomeInfoResp watchFaceHomeInfoResp) {
            if (watchFaceHomeInfoResp == null) {
                hnp.g("HomeDataSource", "loadAfter queryAllWatchFace resp is null");
                return;
            }
            List<WatchFaceHomeCard> cards = watchFaceHomeInfoResp.getCards();
            if (cards != null) {
                HomeDataSource homeDataSource = HomeDataSource.this;
                LoadCallback<WatchFaceHomeCard> loadCallback = this.j;
                if (!watchFaceHomeInfoResp.getIsEnd()) {
                    homeDataSource.mPageStatusLiveData.postValue(PageStatus.LOADING);
                    loadCallback.c(cards, homeDataSource.mCurrentHomePage + (homeDataSource.mCurrentAllPage * 100), LoadCallback.DataType.ASYNC);
                    return;
                }
                homeDataSource.mIsStartAll = true;
                if (homeDataSource.mIsShowMore) {
                    if (homeDataSource.mIsShowEnd) {
                        homeDataSource.q(cards);
                    }
                    loadCallback.c(cards, -1, LoadCallback.DataType.ASYNC);
                }
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class k<T> implements a04 {
        public k() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            hnp.g("HomeDataSource", "loadInitial queryAllWatchFace throwable " + throwable);
            HomeDataSource.this.mPageStatusLiveData.postValue(PageStatus.INIT_ERROR);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class l<T> implements a04 {
        public final /* synthetic */ LoadCallback<WatchFaceHomeCard> j;

        public l(LoadCallback<WatchFaceHomeCard> loadCallback) {
            this.j = loadCallback;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(WatchFaceHomeInfoResp watchFaceHomeInfoResp) {
            if (watchFaceHomeInfoResp == null) {
                hnp.g("HomeDataSource", "loadAfter getNewHomeInfo resp is null");
            } else {
                HomeDataSource.this.z(watchFaceHomeInfoResp, this.j);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class m<T> implements a04 {
        public m() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            hnp.g("HomeDataSource", "loadAfter throwable " + throwable);
            HomeDataSource.this.mPageStatusLiveData.postValue(PageStatus.NET_ERROR);
        }
    }

    public HomeDataSource(@NotNull u51 baseDataManager) {
        Intrinsics.checkNotNullParameter(baseDataManager, "baseDataManager");
        this.mPageStatusLiveData = new MutableLiveData<>();
        this.mLanguageTag = "";
        this.mDataRepository = baseDataManager.g();
        String strI = baseDataManager.i();
        this.mDeviceMac = strI;
        pkp pkpVarA = tkp.a(strI);
        this.mIsSupportAllItem = pkpVarA.N();
        this.mIsShowMore = pkpVarA.D3();
        this.mIsShowEnd = pkpVarA.H4();
        String string = jf8.a().getString(R$string.watch_face_env_language);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.mLanguageTag = string;
        this.mIsEndAll = !this.mIsSupportAllItem;
    }

    public static final WatchFaceHomeInfoResp t(WatchFaceHomeInfoResp resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        ArrayList arrayList = new ArrayList();
        List<WatchFaceHomeCard> cards = resp.getCards();
        if (cards != null) {
            Iterator<T> it = cards.iterator();
            while (it.hasNext()) {
                List<WatchFaceHomeCard.Item> items = ((WatchFaceHomeCard) it.next()).getItems();
                Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
                for (WatchFaceHomeCard.Item item : items) {
                    WatchFaceHomeCard watchFaceHomeCard = new WatchFaceHomeCard();
                    watchFaceHomeCard.setCode(10002);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(item);
                    watchFaceHomeCard.setItems(arrayList2);
                    arrayList.add(watchFaceHomeCard);
                }
            }
        }
        WatchFaceHomeInfoResp watchFaceHomeInfoResp = new WatchFaceHomeInfoResp();
        watchFaceHomeInfoResp.setIsEnd(resp.getIsEnd());
        watchFaceHomeInfoResp.setTitle(resp.getTitle());
        watchFaceHomeInfoResp.setCards(arrayList);
        return watchFaceHomeInfoResp;
    }

    public static final void y(HomeDataSource homeDataSource, add emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        String strB = tf9.b(homeDataSource.mDeviceMac, homeDataSource.mLanguageTag, "");
        if (TextUtils.isEmpty(strB)) {
            emitter.onNext(new WatchFaceHomeInfoResp());
            hnp.d("HomeDataSource", "No cache data.");
        } else {
            emitter.onNext((WatchFaceHomeInfoResp) GsonUtil.a(strB, WatchFaceHomeInfoResp.class));
        }
        emitter.onComplete();
    }

    public final void A(sxa params, LoadCallback<WatchFaceHomeCard> callback) {
        int i2 = this.mCurrentAllPage + 1;
        this.mCurrentAllPage = i2;
        r(params, i2).b(new j(callback), new k());
    }

    public final void B(sxa params, LoadCallback<WatchFaceHomeCard> callback) {
        int i2 = this.mCurrentHomePage + 1;
        this.mCurrentHomePage = i2;
        ocd<WatchFaceHomeInfoResp> ocdVarV = v(params, i2);
        if (ocdVarV != null) {
            ocdVarV.b(new l(callback), new m());
        }
    }

    @Override // com.oplus.aiunit.vision.v51
    public void a(@NotNull sxa params, @NotNull LoadCallback<WatchFaceHomeCard> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mPageStatusLiveData.postValue(PageStatus.LOADING);
        if (this.mIsStartAll && this.mIsSupportAllItem) {
            A(params, callback);
        } else {
            B(params, callback);
        }
    }

    @Override // com.oplus.aiunit.vision.v51
    public void b(@NotNull sxa params, @NotNull LoadCallback<WatchFaceHomeCard> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mPageStatusLiveData.postValue(PageStatus.INIT);
        this.mIsStartAll = false;
        if (this.mIsShowMore) {
            x(params, callback);
        }
        w(params, callback);
    }

    public final void q(List<WatchFaceHomeCard> cards) {
        WatchFaceHomeCard watchFaceHomeCard = new WatchFaceHomeCard();
        watchFaceHomeCard.setCode(99999);
        cards.add(watchFaceHomeCard);
    }

    public final ocd<WatchFaceHomeInfoResp> r(sxa params, int pageIndex) {
        int requestedLoadSize = params.getRequestedLoadSize() / 2;
        sq9 sq9Var = this.mDataRepository;
        Intrinsics.checkNotNull(sq9Var);
        ocd<WatchFaceHomeInfoResp> ocdVarH0 = sq9Var.d(pageIndex * requestedLoadSize, requestedLoadSize).e0(s()).D0(mqh.d()).U0(mqh.d()).h0(oc0.b());
        Intrinsics.checkNotNullExpressionValue(ocdVarH0, "observeOn(...)");
        return ocdVarH0;
    }

    public final g98<WatchFaceHomeInfoResp, WatchFaceHomeInfoResp> s() {
        return new g98() { // from class: com.oplus.aiunit.vision.rf9
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return HomeDataSource.t((WatchFaceHomeInfoResp) obj);
            }
        };
    }

    @NotNull
    public final MutableLiveData<PageStatus> u() {
        return this.mPageStatusLiveData;
    }

    public final ocd<WatchFaceHomeInfoResp> v(sxa params, int pageIndex) {
        sq9 sq9Var = this.mDataRepository;
        Intrinsics.checkNotNull(sq9Var);
        ocd<WatchFaceHomeInfoResp> ocdVarH0 = sq9Var.e(params.getRequestedLoadSize() * pageIndex, params.getRequestedLoadSize()).e0(new b(pageIndex, this)).D0(mqh.d()).U0(mqh.d()).h0(oc0.b());
        Intrinsics.checkNotNullExpressionValue(ocdVarH0, "observeOn(...)");
        return ocdVarH0;
    }

    public final void w(sxa params, LoadCallback<WatchFaceHomeCard> callback) {
        if (this.mIsSupportAllItem) {
            ocd.W0(v(params, this.mCurrentHomePage), r(params, this.mCurrentAllPage), c.i).D0(mqh.d()).U0(mqh.d()).h0(oc0.b()).b(new d(callback), new e());
        } else {
            v(params, this.mCurrentHomePage).b(new f(callback), new g());
        }
    }

    public final void x(sxa params, LoadCallback<WatchFaceHomeCard> callback) {
        ruo ruoVar = new ruo();
        ruoVar.c(this.mCurrentHomePage * params.getRequestedLoadSize());
        ruoVar.a(params.getRequestedLoadSize());
        ruoVar.b(params.getRequestedLoadSize());
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.sf9
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                HomeDataSource.y(this.a, addVar);
            }
        }).D0(mqh.d()).U0(mqh.d()).h0(oc0.b()).b(new h(callback, this), new i());
    }

    public final void z(WatchFaceHomeInfoResp resp, LoadCallback<WatchFaceHomeCard> callback) {
        hnp.a("HomeDataSource", "onHomeWfsCallback resp " + resp);
        ArrayList arrayList = new ArrayList();
        List<WatchFaceHomeCard> cards = resp.getCards();
        if (cards != null) {
            arrayList.addAll(cards);
        }
        if (resp.getIsEnd()) {
            this.mIsStartAll = true;
            List<? extends WatchFaceHomeCard> list = this.mCacheAllWfList;
            if (list != null) {
                arrayList.addAll(list);
            }
            if (this.mIsEndAll && this.mIsShowMore && this.mIsShowEnd) {
                q(arrayList);
            }
        }
        callback.c(arrayList, this.mIsEndAll ? -1 : this.mCurrentHomePage, LoadCallback.DataType.ASYNC);
    }
}
